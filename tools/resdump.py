#!/usr/bin/env python3
"""Extractor for the Metaflow/Glu resource container format in Stranded 2 (J2ME).

Reverse-engineered from w.b(int) in the decompiled code.

Layout (big-endian):
    u16 flags        bit15 = ids are implicit/consecutive (one u16 base id follows)
                     bit14 = offsets are 32-bit (otherwise 16-bit)
    u16 count
    if bit15:  u16 first_id
    then `count` interleaved records:
        u16 id, u16|u32 offset
    u32 end          (== file length)
Entry i spans offset[i] .. offset[i+1]; the last spans to `end`.
"""
import struct, sys, os, glob

def parse(d):
    if len(d) < 8:
        raise ValueError('too short')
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
            raise ValueError('truncated header')
        if base is None:
            ids.append(struct.unpack('>H', d[p:p + 2])[0]); p += 2
        else:
            ids.append(base + i)
        offs.append(struct.unpack('>I' if w == 4 else '>H', d[p:p + w])[0]); p += w
    end = struct.unpack('>I', d[p:p + 4])[0]; p += 4
    if offs and offs[0] != p:
        raise ValueError('header/data mismatch: first offset %d, header end %d' % (offs[0], p))
    offs.append(end)
    if end != len(d):
        raise ValueError('end marker %d != file length %d' % (end, len(d)))
    ents = []
    for i in range(count):
        a, b = offs[i], offs[i + 1]
        if b < a or b > len(d):
            raise ValueError('bad entry %d: %d..%d' % (i, a, b))
        ents.append(d[a:b])
    return {'flags': flags, 'count': count, 'wide': w == 4,
            'implicit': base is not None, 'ids': ids, 'entries': ents}

def sniff(b):
    if b[:8] == b'\x89PNG\r\n\x1a\n':
        return 'PNG'
    if b[:4] == b'MThd':
        return 'MIDI'
    if b[:2] == b'\x00\x00' and len(b) >= 8:
        try:
            parse(b)
            return 'SUBCONTAINER'
        except Exception:
            pass
    try:
        s = b.decode('utf-8')
        if s.strip() and all(31 < ord(c) or c in '\r\n\t' for c in s):
            return 'TEXT'
    except Exception:
        pass
    return 'binary'

def main(paths):
    for f in sorted(paths):
        d = open(f, 'rb').read()
        name = os.path.basename(f)
        if re_is_png(d) or d[:4] == b'MThd':
            print('%-6s %8d  raw PNG/MIDI' % (name, len(d))); continue
        try:
            r = parse(d)
        except Exception as e:
            print('%-6s %8d  not a container: %s' % (name, len(d), e)); continue
        kinds = {}
        for e in r['entries']:
            kinds[sniff(e)] = kinds.get(sniff(e), 0) + 1
        print('=== %-6s %8d bytes  entries=%-5d ids=%s  kinds=%s'
              % (name, len(d), r['count'],
                 'implicit@%d' % r['ids'][0] if r['implicit'] else 'explicit',
                 kinds))

def re_is_png(d):
    return d[:8] == b'\x89PNG\r\n\x1a\n'

if __name__ == '__main__':
    args = sys.argv[1:] or glob.glob('decompiled/extracted/resources/*')
    main([a for a in args if os.path.isfile(a)])
