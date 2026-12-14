#!/usr/bin/env python3
"""Parse Stranded 2 composite sprite frames and animation sequences.

The historical parse_map/layer1/layer2 names are preserved for existing callers.
Resource 4ab + bundle_id contains frames of (sprite_reference, x, y), sequences
of (frame_index, duration / 10), and sprite dependency bitsets. Resource 4aa
maps 1488 sprite references to 932 PNG images and J2ME transform codes.

All fields are big-endian. See docs/map-analysis.md and worldmap.py for the
separate world area grids, names, scenery placements, and previews.
"""

import struct
import os
import sys
import json

# Generated locally from the reader's own JAR by tools/extract_resources.py.
RES = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))),
                   'decompiled', 'extracted', 'resources')

# Channel / index constants recovered from bytecode.
SPRITE_PAGE_TABLE = 0x4AA          # 0x30004AA
MAP_BASE          = 0x4AB          # 0x30004AB + mapId
MAP_COUNT         = 133


class Reader:
    def __init__(self, data):
        self.d = data
        self.p = 0

    def u8(self):
        if self.p + 1 > len(self.d):
            raise EOFError('u8 past end')
        v = self.d[self.p]
        self.p += 1
        return v

    def u16(self):
        if self.p + 2 > len(self.d):
            raise EOFError('u16 past end')
        v = struct.unpack_from('>H', self.d, self.p)[0]
        self.p += 2
        return v

    def s16(self):
        v = self.u16()
        return v - 0x10000 if v & 0x8000 else v

    def bytes(self, n):
        if self.p + n > len(self.d):
            raise EOFError('bytes past end')
        v = self.d[self.p:self.p + n]
        self.p += n
        return v

    def done(self):
        return self.p == len(self.d)


def parse_map(data):
    """Parse one animation bundle, rejecting incomplete or trailing data."""
    r = Reader(data)

    layer1 = []
    for _ in range(r.u16()):
        n = r.u8()
        layer1.append([(r.s16(), r.s16(), r.s16()) for _ in range(n)])

    layer2 = []
    for _ in range(r.u16()):
        n = r.u8()
        layer2.append([(r.s16(), r.s16()) for _ in range(n)])

    bitsets = []
    for _ in range(r.u8()):
        bit_count = r.u16()
        hdr = r.bytes(2)
        payload = r.bytes((bit_count + 7) // 8)
        bitsets.append({'bit_count': bit_count, 'hdr': list(hdr),
                        'bits': payload})

    if not r.done():
        raise ValueError('map did not consume exactly: %d bytes left'
                         % (len(data) - r.p))
    return {'layer1': layer1, 'layer2': layer2, 'bitsets': bitsets}


def parse_sprite_page_table(data):
    """0x4AA: u16[24] page sizes (sprite ids per atlas page), then
    1488 * (u16 spriteId, u8 transform).  Sum of pages == 932."""
    if len(data) < 48 or (len(data) - 48) % 3:
        raise ValueError('Malformed sprite page table')
    pages = list(struct.unpack_from('>24H', data, 0))
    entries = []
    off = 48
    while off + 3 <= len(data):
        sid = struct.unpack_from('>H', data, off)[0]
        flags = data[off + 2]
        entries.append((sid, flags))
        off += 3
    return {'pages': pages, 'sprite_count': sum(pages), 'entries': entries}


def map_files():
    out = []
    for name in os.listdir(RES):
        try:
            v = int(name, 16)
        except ValueError:
            continue
        if MAP_BASE <= v < MAP_BASE + MAP_COUNT:
            out.append((v, name))
    out.sort()
    return out


def main():
    if not os.path.isdir(RES):
        print('No extracted resources at %s; run tools/extract_resources.py first' % RES)
        return 1
    files = map_files()
    print('animation bundles found: %d (expected %d)' % (len(files), MAP_COUNT))
    ok = 0
    stats = []
    for mid, name in files:
        data = open(os.path.join(RES, name), 'rb').read()
        try:
            m = parse_map(data)
        except Exception as e:
            print('  FAIL %-5s %s' % (name, e))
            continue
        ok += 1
        recs = sum(len(g) for g in m['layer1'])
        stats.append({
            'map_id': mid,
            'bundle_id': mid - MAP_BASE,
            'file': name,
            'size': len(data),
            'groups1': len(m['layer1']),
            'records1': recs,
            'groups2': len(m['layer2']),
            'records2': sum(len(g) for g in m['layer2']),
            'bitsets': len(m['bitsets']),
        })
    print('parsed exactly: %d / %d' % (ok, len(files)))

    pt = os.path.join(RES, '4aa')
    if os.path.exists(pt):
        t = parse_sprite_page_table(open(pt, 'rb').read())
        print('sprite page table: %d pages, %d sprite ids'
              % (len(t['pages']), t['sprite_count']))

    with open(os.path.join(os.path.dirname(os.path.abspath(__file__)),
                           '..', 'decompiled', 'maps_report.json'), 'w') as f:
        json.dump(stats, f, indent=1)

    if stats:
        print('\n  map  groups1  records1  groups2  records2  bitsets')
        for s in stats[:8]:
            print('  %3d  %7d  %8d  %7d  %8d  %7d'
                  % (s['map_id'], s['groups1'], s['records1'],
                     s['groups2'], s['records2'], s['bitsets']))
        print('  ...')
    return 0 if ok == MAP_COUNT and len(files) == MAP_COUNT else 1


if __name__ == '__main__':
    sys.exit(main())
