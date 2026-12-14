#!/usr/bin/env python3
"""Decode every Stranded 2 resource blob into typed sub-assets.

Three blob families were identified:

1. CONTAINER  -- Metaflow/Glu bundle (files 1-2, 9-1f, 2xx):
     u16 flags (bit15 implicit ids, bit14 wide offsets)
     u16 count
     [u16 first_id]            only if bit15
     count * (u16 id, u16|u32 offset)
     u32 end_offset
   entries: offset[i] .. offset[i+1]

2. TILEMAP    -- raw raster (files 119, 145, 180, 184, 19d ...):
     optional u16 width, u16 height (immediately after a 2- or 4-byte header),
     remainder = width*height index bytes.

3. TEXT       -- untagged strings that begin with a length byte.
"""
import struct, os, sys, glob, hashlib, json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
# Game data is generated locally from the reader's own JAR (see
# tools/extract_resources.py) and is never tracked by Git.
RES = str(ROOT / 'decompiled' / 'extracted' / 'resources')
OUT = str(ROOT / 'decompiled' / 'extracted')


def parse_container(d):
    if len(d) < 8:
        return None
    flags, count = struct.unpack('>HH', d[:4])
    w = 4 if flags & 0x4000 else 2
    p = 4
    base = None
    if flags & 0x8000:
        base = struct.unpack('>H', d[p:p + 2])[0]
        p += 2
    ids, offs = [], []
    for i in range(count):
        if p + 2 + w > len(d):
            return None
        if base is None:
            ids.append(struct.unpack('>H', d[p:p + 2])[0])
            p += 2
        else:
            ids.append(base + i)
        offs.append(struct.unpack('>I' if w == 4 else '>H', d[p:p + w])[0])
        p += w
    if p + 4 > len(d):
        return None
    end = struct.unpack('>I', d[p:p + 4])[0]
    p += 4
    if not offs or offs[0] != p or end != len(d):
        return None
    offs.append(end)
    if any(b < a for a, b in zip(offs, offs[1:])):
        return None
    ents = [d[offs[i]:offs[i + 1]] for i in range(count)]
    return {'flags': flags, 'ids': ids, 'entries': ents}


def parse_tilemap(d):
    for hdr in (2, 4):
        if len(d) < hdr + 4:
            continue
        w = struct.unpack('>H', d[hdr - 2:hdr])[0] if hdr >= 2 else 0
        # dims are the two u16 right before the raster
        off = hdr - 4 if hdr == 4 else 0
        if hdr == 4:
            w = struct.unpack('>H', d[0:2])[0]
            h = struct.unpack('>H', d[2:4])[0]
        else:
            w = struct.unpack('>H', d[0:2])[0]
            h = struct.unpack('>H', d[2:4])[0]
            hdr = 0
        rest = len(d) - hdr
        if w and h and w * h == rest:
            return {'w': w, 'h': h, 'hdr': hdr,
                    'pixels': d[hdr:]}
        break
    # try 2-byte header: u16 hdr, then w,h
    if len(d) >= 6:
        w = struct.unpack('>H', d[2:4])[0]
        h = struct.unpack('>H', d[4:6])[0]
        if w and h and w * h == len(d) - 4:
            return {'w': w, 'h': h, 'hdr': 4, 'pixels': d[4:]}
    return None


def sniff(b):
    if b[:8] == b'\x89PNG\r\n\x1a\n':
        return 'png'
    if b[:4] == b'MThd':
        return 'midi'
    return None


def main():
    if not os.path.isdir(RES):
        print('No extracted resources at %s; run tools/extract_resources.py first' % RES)
        return 1
    os.makedirs(OUT, exist_ok=True)
    report = []
    for path in sorted(glob.glob(RES + '/*')):
        name = os.path.basename(path)
        if name in ('META-INF',) or name.endswith(('.png', '.mid')):
            continue
        d = open(path, 'rb').read()
        rec = {'file': name, 'size': len(d), 'entries': []}

        cont = parse_container(d)
        if cont:
            rec['type'] = 'container'
            rec['id_base'] = cont['ids'][0]
            for eid, e in zip(cont['ids'], cont['entries']):
                kind = sniff(e) or ('text' if _looks_text(e) else 'binary')
                out = os.path.join(OUT, 'container_%s' % name)
                os.makedirs(out, exist_ok=True)
                ext = {'png': 'png', 'midi': 'mid', 'text': 'txt'}.get(kind, 'bin')
                fn = os.path.join(out, '%05d.%s' % (eid, ext))
                open(fn, 'wb').write(e)
                rec['entries'].append({'id': eid, 'len': len(e), 'kind': kind})
        else:
            tm = parse_tilemap(d)
            if tm:
                rec['type'] = 'tilemap'
                rec['w'], rec['h'] = tm['w'], tm['h']
                rec['hdr'] = tm['hdr']
                out = os.path.join(OUT, 'tilemap_%s.bin' % name)
                open(out, 'wb').write(tm['pixels'])
                rec['min'], rec['max'] = min(tm['pixels']), max(tm['pixels'])
            else:
                rec['type'] = 'raw'
        report.append(rec)

    with open(ROOT / 'decompiled' / 'decode_report.json', 'w') as f:
        json.dump(report, f, indent=1)

    for r in report:
        if r['type'] == 'container':
            kinds = {}
            for e in r['entries']:
                kinds[e['kind']] = kinds.get(e['kind'], 0) + 1
            print('%-8s container  %6d B  %4d entries  %s' %
                  (r['file'], r['size'], len(r['entries']), kinds))
        elif r['type'] == 'tilemap':
            print('%-8s tilemap %4dx%-4d hdr=%d  idx %d..%d' %
                  (r['file'], r['w'], r['h'], r['hdr'], r['min'], r['max']))
        else:
            print('%-8s raw      %6d B' % (r['file'], r['size']))


def _looks_text(b):
    if not b:
        return False
    try:
        s = b.decode('utf-8')
    except Exception:
        return False
    return bool(s.strip()) and all(ord(c) >= 32 or c in '\r\n\t' for c in s)


if __name__ == '__main__':
    sys.exit(main() or 0)
