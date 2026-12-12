# Stranded 2 — resource & level-data format

Everything below was recovered from the game's own loader bytecode
(`n.java`, `w.java`, `v.java`) and then validated against the bytes in the jar.
The map grammar is proven by **133/133 files parsing to their exact length**.

All integers are big-endian (`DataInputStream`). All coordinate fields are
signed 16-bit fixed point.

---

## 1. Resource container

Resources are addressed by a 32-bit *handle*:

```
handle = (channel << 16) | index
```

`w.a(int)` decodes it as:

| constant | channel | meaning |
|---|---|---|
| `0x2000000` | `0x200` | plain resource, file name = `Integer.toHexString(index)` |
| `0x3000000` | `0x300` | same file, opened as a length-prefixed stream |
| `0x21000000` | `0x21FF` | indirection through the container table (`w.b`) |

`w.b(int)` parses the container header:

```
u16 flags        bit15: ids are consecutive -> one u16 base id follows
                 bit14: offsets are 32-bit (else 16-bit)
u16 count
count * { u16 id, u16|u32 offset }        # interleaved: id then offset
u32 end                                   # == file length
```

Entry *i* occupies `offset[i] .. offset[i+1]`; `offset[0]` is the end of the
header. This layout was checked for consistency across every container in the
jar (`offs[0] == header_end` and `end == file_len`).

### Blob families

| ids | content |
|---|---|
| `1`, `2` | intro text + image |
| `3`–`8` | 776-entry string bundles (locale-parallel; `4` = English, `3` = Italian) |
| `9`–`2f` | sprite PNG atlases, ids implicit |
| `4aa` | global sprite page table (below) |
| `4ab`–`52f` | 133 per-map level files |
| `43d` | animation/sprite definition table |
| `138` | MIDI (`MThd`) |
| `1xx` band | 16 raw PNGs + the 9 still-unresolved blobs |

---

## 2. Global sprite page table — resource `4aa`

Loaded by `n.a()` as handle `0x30004AA` (= `50332842 & 0x7FFF`).

```
s16[24]                     page sizes, in sprites per atlas page
1488 * { s16 spriteId, u8 paletteIndex }
```

Measured: 4512 bytes total = 48-byte header + 1488 × 3 bytes, exact.
Page sizes are

```
37 30 117 22 98 78 49 58 64 7 37 9 1 70 69 25 87 15 12 12 4 13 11 7
```

which sum to **932**, so sprite ids run `0..931` and the 24 atlases are
contiguous. The 1488 entries are `(spriteId, paletteIndex)` pairs — 932
sprites, several palette variants each.

---

## 3. Per-map level format — resources `4ab` … `52f`

Loaded by `n.a(int map)` as handle `(map + 50332843) & 0x7FFF`, i.e. file
`4ab + map`. Map ids run **1195 … 1327**.

### Grammar

```
u16 nGroups1
repeat nGroups1:
    u8  nElems
    nElems * { s16, s16, s16 }          # 6-byte records
u16 nGroups2
repeat nGroups2:
    u8  nElems
    nElems * { s16, s16 }               # 4-byte records
u8  nTilesets
repeat nTilesets:
    u16 bitCount
    u8  hdr[2]                          # unconfirmed, constant per file
    u8  bits[ceil(bitCount / 8)]
```

Every map ends exactly at the end of this sequence — no padding, no trailer.
Alternative hypotheses for the tileset block (`ceil(n/8)`, `4+ceil(n/8)`,
`2+n`, `n`) each fail on **all 133** files, which is what pins the header to
2 bytes.

### Record semantics

* **Layer 1** (`nGroups1`, 6-byte records) — placed objects/entities. The three
  signed 16-bit fields are x, y and a type/parameter word; the value is
  dereferenced by `n.b(int)` as `571016496 + (tileset << 16) + tile`, i.e.
  `(0x2209 << 16) | tile`, so the third field selects a sprite definition.
* **Layer 2** (`nGroups2`, 4-byte records) — a second, coarser object list
  (x, y pairs; no type word).
* **Tileset block** — one bitmap per tileset, used as the collision/walkability
  or tile-presence mask (`d.java`, the `BitSet` helper).

### Measured totals (all 133 maps)

| quantity | value |
|---|---|
| files | 133 (`4ab` … `52f`) |
| total bytes | 113,096 |
| smallest / largest | 201 / 11,308 bytes |
| layer-1 groups / records | 1,939 / 12,474 |
| layer-2 groups / records | 918 / 2,365 |
| tileset bitmaps | 133 (exactly one per map) |

Per-map figures are in `maps_report.json`.

### Verifying

```
cd /home/nived/stranded2 && python3 tools/levelmap.py
```

Expected output: `parsed exactly: 133 / 133`.

---

## 4. Non-level blobs

Nine small blobs (`119 145 180 184 19d 19e 1aa 1ab 12b`) are **not** level
data. They have zero literal handle references in code, fit no flat or nested
grammar, are not PackBits or pair-RLE, carry no zlib wrapper, and are mostly
prime-length. They are referenced *from inside other blobs* (e.g. `3aa` holds
`0x2000119`, `43d` holds `0x3000119`), so they are payload chunks of the
animation system rather than top-level resources.

`43d` is characterised: 8,636 bytes = 16-byte header + 431 × 20-byte records,
with `0x3000xxx` / `0x21FFxxxx` handles embedded in the records — an
animation/sprite definition table.
