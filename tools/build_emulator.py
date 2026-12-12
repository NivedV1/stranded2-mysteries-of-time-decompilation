#!/usr/bin/env python3
"""Build the recovered MIDlet for FreeJ2ME-Plus using its actual API classes."""

import argparse
from pathlib import Path
import subprocess
import tempfile
import zipfile


ROOT = Path(__file__).resolve().parents[1]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--emulator-jar', type=Path, required=True)
    parser.add_argument('--output', type=Path, default=ROOT / 'build' / 'stranded2-recovered.jar')
    args = parser.parse_args()
    sources = sorted((ROOT / 'decompiled' / 'final').glob('*.java'))
    original = next((ROOT / 'original').glob('*.jar'))
    args.output.parent.mkdir(parents=True, exist_ok=True)
    with tempfile.TemporaryDirectory(prefix='.stranded2-emulator-build-', dir=args.output.parent) as temporary:
        classes = Path(temporary) / 'classes'
        classes.mkdir()
        subprocess.run([
            'javac', '--release', '8', '-nowarn', '-cp', str(args.emulator_jar.resolve()),
            '-d', str(classes), *map(str, sources),
        ], check=True)
        staged = Path(temporary) / 'recovered.jar'
        with zipfile.ZipFile(original) as supplied, zipfile.ZipFile(staged, 'w', zipfile.ZIP_DEFLATED) as built:
            manifest = supplied.read('META-INF/MANIFEST.MF').decode('utf-8')
            manifest = manifest.replace('GameMIDletSTRANDED2', 'Stranded2MIDlet')
            manifest = manifest.replace('Created-By: Metaflow', 'Created-By: Stranded2 source recovery')
            built.writestr('META-INF/MANIFEST.MF', manifest)
            for entry in supplied.infolist():
                if entry.is_dir() or entry.filename.endswith('.class') or entry.filename == 'META-INF/MANIFEST.MF':
                    continue
                built.writestr(entry.filename, supplied.read(entry))
            for compiled in sorted(classes.rglob('*.class')):
                built.write(compiled, compiled.relative_to(classes).as_posix())
        staged.replace(args.output)
    print(args.output.resolve())
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
