#!/usr/bin/env python3
"""Compile recovered sources and compare focused behavior with the original JAR."""

import argparse
from pathlib import Path
import subprocess
import tempfile


ROOT = Path(__file__).resolve().parents[1]


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--javac', default='javac')
    parser.add_argument('--java', default='java')
    args = parser.parse_args()
    jars = sorted((ROOT / 'original').glob('*.jar'))
    if len(jars) != 1:
        parser.error('Expected one original game JAR in original/')
    sources = sorted((ROOT / 'decompiled' / 'final').glob('*.java'))
    stubs = sorted((ROOT / 'tools' / 'midp-stubs').rglob('*.java'))
    with tempfile.TemporaryDirectory(prefix='stranded2-compile-check-') as temporary:
        classes = Path(temporary) / 'classes'
        classes.mkdir()
        subprocess.run([
            args.javac, '--release', '8', '-nowarn', '-Xmaxerrs', '100000',
            '-d', str(classes),
            *map(str, stubs), *map(str, sources),
            str(ROOT / 'tools' / 'CompilationChecks.java'),
        ], check=True)
        print('Compiled %d game sources and %d MIDP stub sources with zero errors'
              % (len(sources), len(stubs)), flush=True)
        subprocess.run([
            args.java, '-cp', str(classes), 'CompilationChecks',
            str(jars[0]), str(classes),
        ], check=True)
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
