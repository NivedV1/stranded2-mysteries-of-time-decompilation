# World areas and sprite animation format

The supplied JAR contains 46 world area entries and 133 composite sprite animation bundles. Earlier workspace notes described the 133 bundles as maps. Tracing the records through `ad` and `v` establishes their frame and animation roles. The world loader is `u.q(int)`.

## Reproduce the export

```sh
python3 -m pip install -r requirements-analysis.txt
python3 tools/worldmap.py
```

Open `decompiled/extracted/maps/index.html` in a local browser (regenerate it with `tools/worldmap.py` first; the output directory above is Git-ignored because the previews are drawn from the game's sprites). The viewer works directly from disk. It supports name and resource searches, time-period filtering, terrain and scenery views, a tile grid, tile inspection, raw flag-bit overlays, exit overlays, and links to connected areas.

`decompiled/extracted/maps/world.json` contains every decoded area, its full grid, tile properties, scenery placements, connection records, and uninterpreted trailer bytes. The export reads the original JAR directly. Extracted PNG directories are optional.

## World metadata in resource 43d

`i.a(1085)` skips one format byte and reads 22 length-prefixed arrays. `tools/worldmap.py` preserves that order in `TABLE_SCHEMA`. Array lengths and integers use Java DataInputStream big-endian encoding. Nested arrays carry a length for each row. The parser consumes all 8,636 bytes.

The array named `i.var_int_arr_f` in the duplicate-member-renamed output contains 230 integers, arranged into 46 records of five integers.

| Field | Meaning and evidence |
| --- | --- |
| 0 | Area resource handle, opened by `u.q(int)` |
| 1 | Environment flag, used in several outdoor and time-travel conditions |
| 2 | Preserved as `unknown_table_field`, exact role remains unresolved |
| 3 | English area-name handle, used by `u.u()` for the area title, or -1 |
| 4 | Time-period index, assigned to `u.var_byte_a` by `u.q(int)` |

Period 0 uses the label “65 Million B.C.E”, period 1 uses “2009 C.E.”, and period 2 uses “2011 C.E.”. The time-machine menu in `u.d(b)` selects the corresponding English string handles with low IDs 571, 335, and 1071. The table contains 13, 24, and 9 area entries in those periods respectively. Eight entries carry a -1 name handle and are labelled by their numeric area ID in the viewer.

Resource handles with bit `0x20000000` set select a container using bits 16–23 and an entry using `handle & 0x7fff`. Locale channel `0xff` resolves through the language table. This exporter selects container `4`, which contains the English strings. Plain resources use the hexadecimal filename of `handle & 0x7fff`. `w.a(int)` opens the raw stream without removing a length prefix.

## World grid format

Each area resource begins with the following fields, read by `u.q(int)`.

```text
u8 theme
u8 rows
u8 columns
u8 tiles[rows * columns]
u8 scenery_count
repeat scenery_count
    u8 definition_id
    s16 x_pixels
    s16 y_pixels
remaining bytes preserved as an uninterpreted trailer
```

Grids are stored in row order with 24-pixel cells. Tile ID 255 represents an empty cell. Theme-specific tile records contain three signed bytes, accessed by `u.byte_a(int)`, `u.byte_b(int)`, and `u.byte_c(int)`.

| Byte | Recovered role |
| --- | --- |
| 0 | Flags. Bit 2 controls terrain drawing in `v.a(Graphics)`. Bit 0 participates in movement checks. |
| 1 | Terrain category used by interaction and movement conditions. Exact category names remain unresolved. |
| 2 | Height value used in sprite elevation and world behavior. |

The red overlay exposes flag bit 0 directly. Complete walkability also depends on category, elevation, entities, movement mode, and story state. The loader can replace tile IDs at or above 100 with empty cells when the theme has fewer than 100 tile definitions. No exported area currently uses an out-of-range tile ID.

Scenery definition rows come from `i.a(1111)`, resource `457`. Their first byte identifies a sprite animation bundle. All 1,173 stored scenery placements are exported. The runtime can randomize initial animation frames and conditionally hide or modify objects. The previews consistently use sequence 0, frame 0 for stored placements.

The trailer has 5 or 7 bytes in this variant. The observed `u.q(int)` code closes the area stream after loading the grid and scenery and leaves these bytes unread. The exporter preserves them verbatim for later analysis.

## Area connections

`i.var_byte_arr_arr_f` contains 86 rows of ten signed bytes. Their uses are visible in `b`'s exit detection and in `u.i()`.

```text
source_area, x1, y1, x2, y2,
target_area, target_x, target_y, direction, flag
```

The source coordinates are inclusive rectangle endpoints. Some trigger rectangles lie just outside the tile grid, with a coordinate of -1 or the area's width or height. The viewer draws those triggers on the adjacent boundary cells so they remain visible. Original endpoints are retained in JSON.

These are stored transition records. Runtime gates can disable them. Six additional rows in `i.var_short_arr_arr_c` describe conditional links used to create special transition objects. Their raw values are exported separately. Additional scripted travel requires tracing the story system.

## Composite sprite and animation bundles

`n.a()` loads resource `4aa`, which has 24 page sizes followed by 1,488 `(sprite_id, transform)` entries. Page sizes sum to 932 distinct PNG images. The transform is a J2ME drawRegion transform code from 0 through 7. Earlier notes called this field a palette index. Its use by `ad.c(int)` and `p.a(Graphics, ...)` establishes its drawing-transform role.

`n.b(int)` maps a PNG image ID to a container handle using `0x22090530 + (page << 16) + sprite_id`. The 24 containers are resources `9` through `20`. The low PNG entry IDs begin at `0x530`.

Each animation bundle at resource `4ab + bundle_id`, for bundle IDs 0–132, contains the following data.

```text
u16 frame_count
repeat frame_count
    u8 piece_count
    repeat piece_count
        s16 sprite_reference
        s16 x_pixels
        s16 y_pixels
u16 sequence_count
repeat sequence_count
    u8 step_count
    repeat step_count
        s16 frame_index
        s16 duration_in_tens_of_time_units
u8 dependency_set_count
repeat dependency_set_count
    u16 bit_capacity
    u16 set_bit_count
    u8 bits[ceil(bit_capacity / 8)]
```

`ad` selects frames from the second section and accumulates durations that `n` has multiplied by 10. It draws the selected frame's sprite pieces in reverse storage order at their signed pixel offsets. The dependency bitsets mark sprite references for resource loading. `d.a(byte[])` reads their set-bit count. Their capacity is 1,488 in this variant, and every stored count matches the payload's population count.

The terrain renderer maps themes to bundle IDs using the static array in `v`.

```text
theme       0   1   2    3    4    5    6    7    8    9
bundle    126  -1  -1  123  124  125  127  129  130  132
```

Each tile ID selects an animation sequence. The exporter uses its first step and draws the corresponding composite frame at `(column * 24 + 12, row * 24 + 24)`. It interleaves scenery with terrain rows following `v.a(Graphics)` and clips output to the nominal grid rectangle. Graphics outside that rectangle are clipped. The runtime's full camera and viewport behavior remains to be compared.

## Evidence and verification

| Finding | Evidence and scope | Result |
| --- | --- | --- |
| Original artifact identity | JAR SHA-256 `643346a663f22d2563d4383aea9f1be32c5eafd702ed7a1e104cafcd47f3c212` | Matches input provenance |
| Archive inventory | REA inventory `ev_4f0bb7495790e2e306c7a8e2ef09eb97057fa8d07c3114fe4d079dcf7f18f37e` | Complete ZIP entry inventory, no runtime observation |
| World fields and names | `i.a(1085)`, `u.q(int)`, `u.u()`, English container 4, exact array parsing | 46 area entries, 38 name handles resolved |
| Animation semantics | `n.a`, `ad.c`, `ad.a(int)`, `v.a`, and javap output from the original JAR | Frames, timings, draw order, offsets and terrain anchors traced |
| Bundle boundaries | All resources 4ab–52f parsed to end | 133 bundles |
| Sprite references | Every piece, sequence step, and global sprite reference checked | 12,474 pieces, 2,365 steps, 932 PNG assets resolved |
| Dependency headers | Stored count compared to population count for every payload | All 133 sets matched |
| World rendering | Exporter rendered every area, with terrain and stored scenery versions | 46 complete exports |
| Viewer controls | Headless Chrome loaded the local HTML and exercised filters, scenery toggle, overlays, connection links and PNG loading | All checks passed |
| Preview appearance | Visual inspection of Northwest Island and Living Quarters PNGs | Original scenery and terrain compose coherently |

The source trees are in `decompiled/classes/` and `decompiled/renamed/`. The investigation also used `javap -c -p` against the original JAR for classes `n`, `ad`, and `v`, without executing the game.

Record meanings and location names are recovered for this variant. Static previews and stored connections are exported. Exact live game presentation, story-dependent connections, the remaining area-table field, terrain category names, and trailer semantics remain partially recovered.

## Recovered area catalogue

| Area ID | Stored name | Period | Resource | Grid columns × rows |
| --- | --- | --- | --- | --- |
| 0 | Living Quarters | 2009 C.E. | `374` | 22 × 18 |
| 1 | Laboratories | 2009 C.E. | `1e4` | 21 × 19 |
| 2 | East Laboratory | 2009 C.E. | `261` | 21 × 19 |
| 3 | Northwest Facility | 2009 C.E. | `389` | 18 × 24 |
| 4 | North Facility | 2009 C.E. | `45f` | 27 × 19 |
| 5 | West Facility | 2009 C.E. | `3b1` | 20 × 27 |
| 6 | Unnamed | 65 Million B.C.E | `3aa` | 10 × 127 |
| 7 | West Laboratory | 2009 C.E. | `3ca` | 27 × 19 |
| 8 | Unnamed | 2009 C.E. | `1eb` | 19 × 17 |
| 9 | Central Facility | 2009 C.E. | `443` | 32 × 29 |
| 10 | Northeast Facility | 2009 C.E. | `2d4` | 26 × 22 |
| 11 | Unnamed | 2009 C.E. | `465` | 20 × 17 |
| 12 | Facility Garden | 2009 C.E. | `4a2` | 18 × 17 |
| 13 | Northwest Island | 65 Million B.C.E | `34a` | 28 × 24 |
| 14 | West Island | 65 Million B.C.E | `145` | 20 × 25 |
| 15 | Central Island | 65 Million B.C.E | `439` | 31 × 23 |
| 16 | West Docks | 2009 C.E. | `3ad` | 26 × 19 |
| 17 | Warehouse | 2009 C.E. | `2f7` | 24 × 23 |
| 18 | North Island | 65 Million B.C.E | `47b` | 27 × 25 |
| 19 | Northeast Island | 65 Million B.C.E | `35d` | 35 × 20 |
| 20 | Unnamed | 2009 C.E. | `19d` | 21 × 17 |
| 21 | Southwest Island | 65 Million B.C.E | `458` | 17 × 32 |
| 22 | South Island | 65 Million B.C.E | `3cb` | 27 × 35 |
| 23 | East Facility | 2009 C.E. | `2ae` | 19 × 19 |
| 24 | East Island | 65 Million B.C.E | `119` | 34 × 18 |
| 25 | Aquarium | 2009 C.E. | `289` | 28 × 18 |
| 26 | East Docks | 2009 C.E. | `20a` | 26 × 27 |
| 27 | Southeast Island | 65 Million B.C.E | `35a` | 20 × 21 |
| 28 | Thorn's Office | 2009 C.E. | `1ab` | 17 × 16 |
| 29 | North Facility | 2011 C.E. | `21f` | 27 × 19 |
| 30 | Northeast Facility | 2011 C.E. | `19e` | 26 × 22 |
| 31 | Central Facility | 2011 C.E. | `406` | 32 × 27 |
| 32 | East Facility | 2011 C.E. | `467` | 19 × 19 |
| 33 | West Facility | 2011 C.E. | `27b` | 20 × 27 |
| 34 | Enclosures | 2009 C.E. | `307` | 22 × 20 |
| 35 | Warehouse | 2011 C.E. | `3af` | 24 × 23 |
| 36 | Laboratories | 2011 C.E. | `383` | 21 × 19 |
| 37 | Enclosures | 2011 C.E. | `12b` | 22 × 20 |
| 38 | Raptor's Roost | 65 Million B.C.E | `184` | 29 × 44 |
| 39 | The Beast's Lair | 65 Million B.C.E | `260` | 37 × 30 |
| 40 | Facility Garden | 2011 C.E. | `208` | 18 × 17 |
| 41 | Aquarium Docks | 2009 C.E. | `434` | 22 × 19 |
| 42 | Unnamed | 2009 C.E. | `206` | 20 × 29 |
| 43 | Unnamed | 65 Million B.C.E | `440` | 10 × 127 |
| 44 | Unnamed | 2009 C.E. | `42c` | 20 × 14 |
| 45 | Unnamed | 2009 C.E. | `1aa` | 14 × 14 |
