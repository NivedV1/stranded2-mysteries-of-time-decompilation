# Stranded 2 — Mysteries of Time

Private research repository for the decompilation and resource analysis of the J2ME game **Stranded 2 Mysteries of Time 2D** by Glu Mobile Ltd. The project starts from the supplied HTC Rhodium / Touch Pro 2 and SE-X1i JAR variant.

The supplied JAR's manifest identifies the game as *Mysteries of Time*. This repository uses that title for the game referred to as “Stranded 2 Journey of Time” in the project request.

## Current status

The initial import includes 33 Java classes decompiled with CFR 0.152, a second decompiler output with renamed duplicate members, and Python resource inspection tools. The JAR's 280 non-class resource files and its English and Italian text are game data, so they are not tracked here: `tools/extract_resources.py` regenerates them from each reader's own JAR into the Git-ignored `decompiled/extracted/`.

Class names have since been recovered and applied. The curated output contains 32 named classes and one retained obfuscated class. All 33 Java source files now compile with the bundled MIDP declarations.

Resource analysis now covers sprite animation bundles and world area grids.

* All 133 animation bundles (`4ab`–`52f`) parse to their exact length.
* The global sprite page table (`4aa`) is decoded: 24 pages, 932 sprites.
* The world table identifies 46 area grids, with original-artwork previews generated locally (see below).

See [`decompiled/LEVEL_FORMAT.md`](decompiled/LEVEL_FORMAT.md) for the format and
[`decompiled/NOTES-rename.md`](decompiled/NOTES-rename.md) for per-name evidence.

**Compilation passes with zero errors.** A clean Java 8 target check compiles all game sources and the MIDP stubs, then runs 481 focused comparisons against the original JAR. Repairs and verification scope are recorded in [the compilation recovery notes](docs/TODO-compile-errors.md).

[Easter eggs and hidden developer features](docs/easter-eggs.md) documents the
inventory and episode-skip cheats, invisible touch shortcuts, and likely
references to *Back to the Future* and paleontologist Victor Van Straelen.
The findings distinguish original-bytecode evidence from inferred references.

## Repository layout

```text
original/                  Supplied game JAR (not tracked; supply your own)
decompiled/
  classes/                 Initial CFR output and its summary
  renamed/                 CFR output with duplicate members renamed
  resource_manifest.txt    Existing resource inspection output
  decode_report.json       Decoder classifications and entry metadata
  final/                   Curated output with semantic class names
  maps_report.json         Parse statistics for all 133 animation bundles
  LEVEL_FORMAT.md          Documented container, sprite table and level format
  NOTES-rename.md          Evidence for every class rename
  extracted/               Generated assets, ignored by Git:
                             resources/ (from the JAR), strings_en.txt,
                             strings_it.txt, container_*/ typed assets,
                             maps/ (rendered world previews and data),
                             emulator/ (local emulator screenshots)
tools/
  extract_resources.py     Extract resources and text dumps from your JAR into decompiled/extracted/
  decode.py                Decode resource containers and write a report
  resdump.py               Inspect resource container entries
  hdr_probe.py             Explore candidate resource header layouts
  levelmap.py              Parse composite sprite and animation bundles
  worldmap.py              Export world grids, names, connections and previews
  map-viewer.html          Template for the generated local map viewer
  rename.py                Regenerate curated names and recorded source repairs
  source-repairs.patch     Reviewed fixes applied after mechanical renaming
  verify_rename.py         Verify complete source regeneration
  verify_compile.py        Compile sources and run original-JAR comparisons
  build_emulator.py        Package the recovered game for FreeJ2ME-Plus
  EmulatorProbe.java       Send emulator input and capture its LCD
  CompilationChecks.java   Focused comparisons of recovered methods
  midp-stubs/              Minimal MIDP 2.0 / CLDC 1.1 surface for javac
docs/
  provenance.md            Input identity, manifest, and import details
  workflow.md              Analysis commands and recovery priorities
  TODO-compile-errors.md   Completed compilation repairs and verification
  map-analysis.md          World area format, rendering and evidence
  easter-eggs.md           Hidden cheats, touch shortcuts, and likely references
analysis/emulator/         Emulator check result records (screenshots generated locally, not tracked)
```

## Getting started

Use Python 3 to inspect and decode resources. These scripts use the standard library.

Run the following commands from the repository root.

```sh
python3 tools/extract_resources.py
python3 tools/resdump.py decompiled/extracted/resources/e
python3 tools/hdr_probe.py decompiled/extracted/resources/e
python3 tools/decode.py
```

`extract_resources.py` unpacks the JAR you place in `original/` (or pass with `--jar`) into `decompiled/extracted/resources/` and writes the English and Italian text dumps to `decompiled/extracted/strings_en.txt` and `strings_it.txt`. The decoder writes typed assets into `decompiled/extracted/` and refreshes `decompiled/decode_report.json`. Review report changes before committing them. File classifications and text detection are working analysis heuristics that require confirmation against the game code.

## World map analysis

The recovered world table contains **46 areas**, including **38 named entries**, across three time periods. The exporter resolves their tile grids, 1,173 scenery placements, and 86 stored connection records to the original sprite images.

After regenerating the previews (below), open `decompiled/extracted/maps/index.html` in a local browser to browse rendered areas, switch time periods, inspect tile properties, and show exit regions. The generated viewer, decoded world data (`decompiled/extracted/maps/world.json`), and previews are drawn from the game's sprites, so they live in the Git-ignored `decompiled/extracted/` directory alongside the resources they are rendered from. See [the format and evidence notes](docs/map-analysis.md).

Regenerate the previews from your own JAR with Python 3 and Pillow. By default they are written to `decompiled/extracted/maps/`; pass `--output` to choose another (ignored) location.

```sh
python3 -m pip install -r requirements-analysis.txt
python3 tools/worldmap.py
```

The 133 resources at `4ab` through `52f` contain composite sprite frames and animation sequences. The separate area table in `43d` identifies the world grids. Previews use the first animation frame and stored scenery placements. Live characters, story-dependent changes, and lighting require further recovery.

Read [the analysis workflow](docs/workflow.md) for decompiler reproduction and the next recovery tasks. [Input provenance](docs/provenance.md) records the supplied JAR's checksum and manifest.

## Build and execution

The manifest targets **MIDP 2.0 / CLDC 1.1** and names `GameMIDletSTRANDED2` as the original entry point. The recovered entry class is `Stranded2MIDlet`. Run the following checks with Python 3, Git, and a JDK supporting `--release 8`.

### Supplying the game JAR

The game JAR is **not distributed with this repository**. All results here were produced from one specific build, so use exactly this artifact:

| Field | Value |
| --- | --- |
| Filename | `stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar` |
| Variant | HTC Rhodium (Touch Pro 2) / SE-X1i, `efigs_pt` |
| MIDlet version | 1.0.4 |
| Vendor | Glu Mobile Ltd |
| Size | 611,951 bytes |
| SHA-256 | `643346a663f22d2563d4383aea9f1be32c5eafd702ed7a1e104cafcd47f3c212` |

Place the file at `original/` (the tools expect exactly one JAR there), or point `tools/worldmap.py` at it with `--jar`. Confirm you have the right build before trusting any output:

```sh
sha256sum original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar
# 643346a663f22d2563d4383aea9f1be32c5eafd702ed7a1e104cafcd47f3c212
```

Class names, resource IDs, offsets and the `4ab`–`52f` grammar were all recovered from this build. A different variant (another device port, language set or game version) may reorder resources or change bytecode, so the rename map and the byte-exact parse counts would no longer be expected to hold. See [input provenance](docs/provenance.md) for the full manifest.

```sh
python3 tools/verify_rename.py
python3 tools/verify_compile.py
```

The compile check uses placeholder MIDP implementations and removes its temporary output. A separate build compiles against FreeJ2ME-Plus and packages the game for that emulator. Startup, title screens, introductory gameplay, inventory navigation, movement, and camera scrolling have been checked. [The emulator report](docs/emulator-check.md) includes screenshots, reproduction commands, and remaining coverage. Physical-device packaging and preverification remain to be established.

## Contributing

Keep analysis changes focused and record evidence for renamed symbols or resource formats. Include the original class and member names when documenting a finding. Compare recovered behavior with the supplied bytecode or observations from the game, and record the tool version and command used to regenerate decompiler output.

Use issues to track unresolved methods, resource formats, and reproducible build work. Record concrete findings in `docs/` with the affected class, resource ID, and verification method.
