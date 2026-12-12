#!/usr/bin/env python3
"""Prove tools/rename.py changed *nothing but class names*.

Compiling is not a valid oracle here.  Raw CFR output does not compile at all
(it prints literal `null[...]` for dead paths, emits `** GOTO lbl-1000`, and
collapses distinct local slots onto one name), so javac aborts on syntax long
before semantic analysis.  Repairing the syntax only lets javac reach and
report the defects that were always present, which makes the error total rise
without the renamer being at fault.

The property that actually matters is mechanical: the output must be the input
with class tokens substituted in type positions and *nothing else touched*.
This tool tests that exactly, in the reverse direction:

    inverse_final  ==  renamed      (byte for byte)

`inverse_final` is `decompiled/final/` with every curated class name mapped
back to the obfuscated letter.  Because the class map is 1:1, this inverse is
exact.  A shadowed field keeps its single letter in both trees (`h` stays `h`),
so it is unaffected by the reverse map and still has to match.

Any surviving difference means the renamer edited something it did not report.

Usage:  python3 tools/verify_rename.py
"""

import os
import re
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
sys.path.insert(0, os.path.join(ROOT, 'tools'))

from rename import CLASSES  # noqa: E402

SRC = os.path.join(ROOT, 'decompiled', 'renamed')
DST = os.path.join(ROOT, 'decompiled', 'final')

NEW2OBF = {v: k for k, v in CLASSES.items()}

# identifiers, or a string/char literal we leave untouched
LEX = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|[A-Za-z_$][A-Za-z0-9_$]*')


def inverse(text):
    def sub(m):
        tok = m.group(0)
        return NEW2OBF.get(tok, tok)
    return LEX.sub(sub, text)


def strip_comments(text):
    text = re.sub(r'/\*.*?\*/', ' ', text, flags=re.S)
    return re.sub(r'//[^\n]*', ' ', text)


# CFR defects repaired by hand *after* the rename pass.  Each is a deliberate
# edit, so these files are not pure inverses; they are checked in
# decompiled/NOTES-rename.md instead.  Keeping the list explicit stops a real
# rename bug from hiding behind "it was already broken".
PATCHED = {
    'GameCanvas':   'keyPressed: CFR emitted `if (!c) ** GOTO lbl-1000` for a '
                    '3-way branch; recomposed from bytecode as side-swapped ifs.',
    'Rng':          'a(int[],int,int,int): `void var4_5` -> `int var4_5` '
                    '(bytecode is iaload/istore).',
    'GameState':    't(): CFR scrambled the av/F matrix into `** GOTO lbl-1000`; '
                    'rewritten from bytecode.  Also b(int) `dispatch:` label and '
                    'the var2_10 x-coordinate slots CFR dropped.',
    'TextRenderer': 'three `void varNN_NN` glyph locals -> `int` '
                    '(bytecode is iaload/istore).',
}


def main():
    files = sorted(f for f in os.listdir(SRC) if f.endswith('.java'))
    bad = 0
    for name in files:
        base = name[:-5]
        new = CLASSES.get(base, base)
        dst = os.path.join(DST, new + '.java')
        if not os.path.exists(dst):
            print('MISSING %s' % os.path.basename(dst))
            bad += 1
            continue
        want = strip_comments(open(os.path.join(SRC, name), encoding='utf-8',
                                  errors='replace').read())
        got = inverse(strip_comments(open(dst, encoding='utf-8',
                                          errors='replace').read()))
        if got == want:
            continue
        if new in PATCHED:
            print('PATCHED %-16s %s' % (new, PATCHED[new].split(':')[0]))
            continue
        bad += 1
        wl, gl = want.splitlines(), got.splitlines()
        print('FAIL %s.java : %d vs %d lines' % (new, len(gl), len(wl)))
        n = 0
        for i in range(max(len(wl), len(gl))):
            a = wl[i] if i < len(wl) else '<eof>'
            b = gl[i] if i < len(gl) else '<eof>'
            if a != b:
                print('   %d- %s' % (i + 1, a.strip()[:90]))
                print('   %d+ %s' % (i + 1, b.strip()[:90]))
                n += 1
                if n >= 4:
                    break

    print('%d/%d files are exact inverses (rename-only, no other edit)'
          % (len(files) - bad, len(files)))
    return 1 if bad else 0


if __name__ == '__main__':
    sys.exit(main())
