# Stranded 2 resource and world formats

The world table contains **46 area entries**, of which 38 have stored names. The 133 files at `4ab` through `52f` hold composite sprite frames and animation sequences. Earlier notes assigned those files world-map semantics. The drawing code in `ad` and `v` establishes their animation roles.

Full field definitions, source-method references, verification results, and unresolved fields are recorded in [the map analysis](../docs/map-analysis.md). [The local viewer](../analysis/maps/index.html) renders the 46 world areas with original terrain and placed scenery. [The decoded world export](../analysis/maps/world.json) includes tile grids, names, connections, and scenery coordinates.

## Resource containers

`w.b(int)` reads the following big-endian header.

```text
u16 flags
u16 count
if flags & 0x8000
    u16 first_id
repeat count
    if IDs are explicit
        u16 id
    u16 offset, or u32 offset when flags & 0x4000
u32 end_offset
```

IDs are consecutive when flag `0x8000` is set. An entry spans its offset through the next offset, with the last entry ending at `end_offset`. The current parser checks header boundaries and offsets against file lengths.

## Sprite and animation resources

- `4aa` contains 24 page sizes, followed by 1,488 sprite references with J2ME transform codes. These resolve to 932 PNG assets in containers `9` through `20`.
- `4ab` through `52f` contain 133 animation bundles. Their first section contains frames of `(sprite_reference, x_pixels, y_pixels)` pieces. The next section contains animation steps of `(frame_index, duration / 10)`.
- Their final bitsets mark sprite dependencies. The two-byte field after capacity holds the number of set bits. Every stored population count matches its payload.
- The historical `maps_report.json` filename is retained. `bundle_id` gives the actual 0–132 animation bundle index. The legacy `map_id` field holds the numeric resource filename.

## World area resources

`i.a(1085)` reads metadata from `43d`, including 46 area records and 86 connection records. Each area record supplies a resource handle, environment flag, an unresolved field, a name handle, and a time-period index.

`u.q(int)` opens the selected area resource and reads a theme, row count, column count, a row-major tile grid, and a list of scenery placements. Tiles are 24 pixels wide and high. The files retain small trailers whose semantics require further recovery.

Resources previously labelled unresolved animation chunks, including `119`, `145`, `184`, `19d`, `19e`, `1aa`, `1ab`, and `12b`, are referenced directly by the recovered world table. Resource `43d` is a structured collection of length-prefixed arrays.

## Reproduce

```sh
python3 tools/levelmap.py
python3 tools/worldmap.py
```

The first command validates all 133 animation bundles. The second exports the 46 world areas and generates the viewer using Pillow. It reads the supplied JAR and leaves the decompiled Java source intact.
