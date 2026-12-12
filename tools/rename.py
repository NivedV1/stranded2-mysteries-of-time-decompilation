#!/usr/bin/env python3
"""Apply curated class names and recorded repairs to the CFR-decompiled sources.

A blind text substitution is wrong: single-letter class names (`b`, `u`, `p`,
`f`, `d`, ...) also occur as locals and fields, so replacing every occurrence
produces garbage such as `public static int Entity;`.

The initial pass renames tokens in type positions and conservatively handles
the ambiguous construct `X.member`:

  * a token that is declared as a field or local anywhere in the same file is
    treated as a variable, so `h.foo` in `u.java` stays `h.foo`, because
    `u.java` declares `private static p h;`
  * otherwise `X.member` is a static access and the class half is renamed.

Renamed positions: class/interface/extends/implements/throws declarations,
declared types, `new X(`, `new X[`, casts `(X)`, `instanceof X`, `catch (X`,
and the class' own constructor name.

The tracked source-repairs.patch then resolves remaining qualifiers and
records the bytecode-guided compilation repairs. Generation uses temporary
staging so a failed patch leaves the destination files intact.

Usage: python3 tools/rename.py -> decompiled/final/
"""

import os
import re
import sys
import argparse
from pathlib import Path
import shutil
import subprocess
import tempfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC = os.path.join(ROOT, 'decompiled', 'renamed')
DST = os.path.join(ROOT, 'decompiled', 'final')

# Obfuscated simple name -> curated name (evidence in NOTES-rename.md).
CLASSES = {
    'GameMIDletSTRANDED2': 'Stranded2MIDlet',
    'k':   'DisplayManager',
    'x':   'Engine',
    'u':   'GameState',
    'b':   'Entity',
    'h':   'HudRenderer',
    'i':   'AssetTable',
    'w':   'ResourceManager',
    'ab':  'StreamIO',
    'z':   'SaveStore',
    'r':   'SoundPlayer',
    'p':   'SpriteImage',
    'c':   'GameCanvas',
    'n':   'MapData',
    'v':   'SpriteCatalog',
    'y':   'EntityList',
    'ae':  'TextRenderer',
    'q':   'ScreenUtil',
    'g':   'Rng',
    'j':   'BitMasks',
    's':   'AssetConstants',
    'l':   'AssetUser',
    't':   'StringBufferUtil',
    'o':   'HashUtil',
    'm':   'EntityFactory',
    'e':   'Rect',
    'f':   'SoundBank',
    'd':   'BitSetUtil',
    'ad':  'PathNode',
    'af':  'TimerBank',
    'ac':  'TextFormat',
    'aa':  'ResourceOverlay',
}

JAVA_KEYWORDS = {
    'abstract', 'assert', 'boolean', 'break', 'byte', 'case', 'catch', 'char',
    'class', 'const', 'continue', 'default', 'do', 'double', 'else', 'enum',
    'extends', 'final', 'finally', 'float', 'for', 'goto', 'if', 'implements',
    'import', 'instanceof', 'int', 'interface', 'long', 'native', 'new',
    'package', 'private', 'protected', 'public', 'return', 'short', 'static',
    'strictfp', 'super', 'switch', 'synchronized', 'this', 'throw', 'throws',
    'transient', 'try', 'void', 'volatile', 'while', 'true', 'false', 'null',
}

PRIMS = {'boolean', 'byte', 'char', 'short', 'int', 'long', 'float', 'double',
         'void'}

NOT_TYPES = JAVA_KEYWORDS | PRIMS

MODS = (r'(?:public|private|protected|static|final|abstract|synchronized|'
        r'native|transient|volatile)')


def alt_of(names):
    return '|'.join(re.escape(n) for n in sorted(names, key=lambda s: -len(s)))


def declared_members(text):
    """Every field/local name declared in this file.

    These shadow class names, so `X.y` with X in this set is a field access.
    """
    names = set()
    # `Type name ;` / `Type name =` / `Type[] name` at any nesting depth.
    decl = re.compile(
        r'(?:^|[;{(]\s*|' + MODS + r'\s+)'
        r'[\w$][\w$.]*(?:\s*\[\s*\])*\s+([A-Za-z_$][\w$]*)\s*(?=[;=,)\]])',
        re.M)
    for m in decl.finditer(text):
        names.add(m.group(1))
    # for-loop declarations: for (Type name = ...)
    for m in re.finditer(r'\bfor\s*\(\s*[\w$][\w$.]*(?:\s*\[\s*\])*\s+'
                         r'([A-Za-z_$][\w$]*)\s*[:=]', text):
        names.add(m.group(1))
    # catch (Type name)
    for m in re.finditer(r'\bcatch\s*\(\s*[\w$][\w$.]*\s+([A-Za-z_$][\w$]*)',
                         text):
        names.add(m.group(1))
    return names


def rename_source(text, current_class_obf):
    alt = alt_of(CLASSES)
    shadow = declared_members(text)

    # 1. class / interface / extends / implements / throws
    text = re.sub(
        r'\b(class|interface|extends|implements|throws)\s+(%s)(?![A-Za-z0-9_$])'
        % alt,
        lambda m: m.group(1) + ' ' + CLASSES[m.group(2)], text)

    # 2. new X( / new X[
    text = re.sub(r'\bnew\s+(%s)(?=\s*[\(\[])' % alt,
                  lambda m: 'new ' + CLASSES[m.group(1)], text)

    # 3. casts (X)  -- only when X is not shadowed as a variable
    def cast_sub(m):
        t = m.group(1)
        if t in shadow:
            return m.group(0)
        return '(' + CLASSES[t] + ')'
    text = re.sub(r'\(\s*(%s)\s*\)' % alt, cast_sub, text)

    # 4. instanceof
    text = re.sub(r'\binstanceof\s+(%s)(?![A-Za-z0-9_$])' % alt,
                  lambda m: 'instanceof ' + CLASSES[m.group(1)], text)

    # 5. catch (X ...
    text = re.sub(r'\bcatch\s*\(\s*(%s)(?![A-Za-z0-9_$])' % alt,
                  lambda m: 'catch (' + CLASSES[m.group(1)], text)

    # 6. declared types: `X name`
    decl = re.compile(
        r'(?P<pre>(?:^|[;{(,]\s*|(?:%s)\s+))'
        r'(?P<t>%s)(?P<dims>(?:\s*\[\s*\])*)\s+(?P<var>[A-Za-z_$][\w$]*)'
        % (MODS, alt), re.M)

    def decl_sub(m):
        # `X name` is unambiguously a type, even if `X` is also a field name
        # elsewhere in the file (e.g. `public d a;` inside class `d`).
        pre, t, dims, var = (m.group('pre'), m.group('t'),
                             m.group('dims'), m.group('var'))
        if var in NOT_TYPES:
            return m.group(0)
        return pre + CLASSES[t] + dims + ' ' + var

    text = decl.sub(decl_sub, text)

    # 7. static access X.member -- skip when X is a declared variable here.
    def static_sub(m):
        t = m.group(1)
        if t in shadow:
            return m.group(0)
        return CLASSES[t] + '.'

    text = re.sub(r'(?<![A-Za-z0-9_$.])(%s)\s*\.(?=[A-Za-z_$])' % alt,
                  static_sub, text)

    # 8. the class' own constructor declarations.  A constructor name is the
    #    class name even when that same token is also a field of this class
    #    (`class d { public int d; ... public d() {} }`), so the shadow test
    #    must NOT apply here.  Anchor on the declaration form to avoid
    #    touching call sites.
    if current_class_obf in CLASSES:
        new = CLASSES[current_class_obf]
        text = re.sub(
            r'(?m)^([ \t]*(?:(?:public|private|protected|static|final|'
            r'abstract|synchronized)\s+)*)%s(\s*\()'
            % re.escape(current_class_obf),
            lambda m: m.group(1) + new + m.group(2), text)

    return text


def generate(destination):
    """Generate renamed sources and apply the reviewed bytecode repair patch."""
    destination = Path(destination)
    destination.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory(prefix='stranded2-recovered-') as staging:
        write_renamed_sources(staging)
        patch = Path(__file__).with_name('source-repairs.patch').resolve()
        subprocess.run(['git', 'apply', str(patch)], cwd=staging, check=True)
        for source in sorted(Path(staging).iterdir()):
            shutil.copy2(source, destination / source.name)


def write_renamed_sources(destination):
    """Write the mechanical class-name transformation before source repairs."""
    if not os.path.isdir(SRC):
        raise FileNotFoundError(SRC)
    os.makedirs(destination, exist_ok=True)

    written = []
    for name in sorted(os.listdir(SRC)):
        if not name.endswith('.java'):
            continue
        base = name[:-5]
        src = open(os.path.join(SRC, name), encoding='utf-8',
                   errors='replace').read()
        out = rename_source(src, base)
        newbase = CLASSES.get(base, base)
        open(os.path.join(destination, newbase + '.java'), 'w',
             encoding='utf-8').write(out)
        written.append((base, newbase))

    with open(os.path.join(destination, 'RENAME_MAP.txt'), 'w') as f:
        for k in sorted(CLASSES):
            f.write('%-22s -> %s\n' % (k, CLASSES[k]))
        f.write('\n%d files written\n' % len(written))


def main():
    parser = argparse.ArgumentParser(description='Regenerate renamed and repaired Java source.')
    parser.add_argument('--output', type=Path, default=Path(DST))
    args = parser.parse_args()
    generate(args.output)
    print('wrote recovered Java sources to %s' % args.output)
    return 0


if __name__ == '__main__':
    sys.exit(main())
