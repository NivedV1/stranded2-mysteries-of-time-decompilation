#!/usr/bin/env python3
"""Brute-force the container header layout for every resource blob.

For each candidate layout, require hard validity:
  * every offset within file bounds
  * offsets non-decreasing
  * final trailing offset == file length
"""
import struct, sys, os, glob
from pathlib import Path

def candidates(d):
    out = []
    flags, count = struct.unpack('>HH', d[:4])
    for has_ids in (True, False):
        for ow in (2, 4):
            for ew in (2, 4):
                p = 4
                if has_ids:
                    need = count * 2
                    if p + need > len(d):
                        continue
                    ids = list(struct.unpack('>%dH' % count, d[p:p + need]))
                    p += need
                else:
                    ids = None
                need = count * ow
                if p + need + ew > len(d):
                    continue
                offs = list(struct.unpack('>%d%s' % (count, 'I' if ow == 4 else 'H'),
                                          d[p:p + need]))
                p += need
                end = struct.unpack('>I' if ew == 4 else '>H', d[p:p + ew])[0]
                p += ew
                all_offs = offs + [end]
                if any(o > len(d) for o in all_offs):
                    continue
                if any(b < a for a, b in zip(all_offs, all_offs[1:])):
                    continue
                if all_offs[-1] != len(d):
                    continue
                if all_offs[0] < p:
                    continue
                out.append({'has_ids': has_ids, 'ow': ow, 'ew': ew, 'ids': ids,
                            'ends': all_offs, 'hdrlen': p})
    return flags, count, out

def main(paths):
    for f in sorted(paths):
        d = open(f, 'rb').read()
        if len(d) < 8:
            continue
        flags, count, cands = candidates(d)
        b = os.path.basename(f)
        if not cands:
            # maybe not a container at all
            print('%-6s %7d  NOT-A-CONTAINER (flags=%04x count=%d)' % (b, len(d), flags, count))
            continue
        c = cands[0]
        print('%-6s %7d  flags=%04x count=%-5d ids=%-5s ow=%d ew=%d hdr=%d  matches=%d'
              % (b, len(d), flags, count, c['has_ids'], c['ow'], c['ew'],
                 c['hdrlen'], len(cands)))

if __name__ == '__main__':
    main(sys.argv[1:] or glob.glob(str(Path(__file__).resolve().parents[1] / 'decompiled' / 'extracted' / 'resources' / '*')))
