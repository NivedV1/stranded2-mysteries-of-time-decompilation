#!/usr/bin/env python3
"""Verify that renamed sources plus the tracked repair patch reproduce final/.

This verifies reproducibility. Behavioral checks against the supplied bytecode
are run separately by verify_compile.py.
"""

from pathlib import Path
import tempfile

from rename import DST, generate


def main():
    final = Path(DST)
    with tempfile.TemporaryDirectory(prefix='stranded2-source-check-') as temporary:
        generated = Path(temporary)
        generate(generated)
        expected_names = {p.name for p in generated.glob('*.java')}
        actual_names = {p.name for p in final.glob('*.java')}
        if expected_names != actual_names:
            print('Java source inventory differs from regenerated output')
            return 1
        differences = [name for name in sorted(expected_names)
                       if (generated / name).read_bytes() != (final / name).read_bytes()]
        for name in differences:
            print('Source differs from tracked repairs: ' + name)
        if differences:
            return 1
        if (generated / 'RENAME_MAP.txt').read_bytes() != (final / 'RENAME_MAP.txt').read_bytes():
            print('Rename map differs from regenerated output')
            return 1
        print('Reproduced all %d Java sources and the rename map exactly' % len(expected_names))
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
