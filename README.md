# Stranded 2 — Mysteries of Time

Private research repository for the decompilation and resource analysis of the J2ME game **Stranded 2 Mysteries of Time 2D** by Glu Mobile Ltd. The project starts from the supplied HTC Rhodium / Touch Pro 2 and SE-X1i JAR variant.

The supplied JAR's manifest identifies the game as *Mysteries of Time*. This repository uses that title for the game referred to as “Stranded 2 Journey of Time” in the project request.

## Current status

The initial import includes 33 Java classes decompiled with CFR 0.152, a second decompiler output with renamed duplicate members, 280 resource files, English and Italian text dumps, and Python resource inspection tools.

Class names have since been recovered and applied: 32 classes now carry semantic
names, proven faithful by a structural check rather than by compilation.

The resource container and the level-data format are fully mapped:

* All 133 per-map files (`4ab`–`52f`) parse byte-for-byte to their exact length.
* The global sprite page table (`4aa`) is decoded: 24 pages, 932 sprites.

See [`decompiled/LEVEL_FORMAT.md`](decompiled/LEVEL_FORMAT.md) for the format and
[`decompiled/NOTES-rename.md`](decompiled/NOTES-rename.md) for per-name evidence.

**The sources do not yet fully compile.** 730 errors remain in project sources,
all inherited from CFR (not from the rename pass). They are catalogued with
locations and counts in [`docs/TODO-compile-errors.md`](docs/TODO-compile-errors.md).

## Repository layout

```text
original/                  Supplied game JAR
decompiled/
  classes/                 Initial CFR output and its summary
  renamed/                 CFR output with duplicate members renamed
  resources/               Resource files extracted from the JAR
  strings_en.txt           Existing English text dump
  strings_it.txt           Existing Italian text dump
  resource_manifest.txt    Existing resource inspection output
  decode_report.json       Decoder classifications and entry metadata
  final/                   Curated output with semantic class names
  maps_report.json         Per-map parse statistics for all 133 maps
  LEVEL_FORMAT.md          Documented container, sprite table and level format
  NOTES-rename.md          Evidence for every class rename
  extracted/               Generated assets, ignored by Git
tools/
  decode.py                Decode resource containers and write a report
  resdump.py               Inspect resource container entries
  hdr_probe.py             Explore candidate resource header layouts
  levelmap.py              Parse and validate every map file (133/133)
  rename.py                Apply curated class names to decompiled/renamed/
  verify_rename.py         Prove the rename pass changed only class names
  midp-stubs/              Minimal MIDP 2.0 / CLDC 1.1 surface for javac
docs/
  provenance.md            Input identity, manifest, and import details
  workflow.md              Analysis commands and recovery priorities
  TODO-compile-errors.md   Remaining CFR compile errors, by file and cause
```

## Getting started

Use Python 3 to inspect and decode resources. These scripts use the standard library.

Run the following commands from the repository root.

```sh
python3 tools/resdump.py decompiled/resources/e
python3 tools/hdr_probe.py decompiled/resources/e
python3 tools/decode.py
```

The decoder writes typed assets into `decompiled/extracted/` and refreshes `decompiled/decode_report.json`. Review report changes before committing them. File classifications and text detection are working analysis heuristics that require confirmation against the game code.

Read [the analysis workflow](docs/workflow.md) for decompiler reproduction and the next recovery tasks. [Input provenance](docs/provenance.md) records the supplied JAR's checksum and manifest.

## Build and execution

The manifest targets **MIDP 2.0 / CLDC 1.1** and names `GameMIDletSTRANDED2` as the entry point. A reproducible source build, J2ME SDK configuration, and emulator configuration remain to be established. The `renamed/` tree provides a starting point for source repairs. Its generated names require semantic analysis.

## Contributing

Keep analysis changes focused and record evidence for renamed symbols or resource formats. Include the original class and member names when documenting a finding. Compare recovered behavior with the supplied bytecode or observations from the game, and record the tool version and command used to regenerate decompiler output.

Use issues to track unresolved methods, resource formats, and reproducible build work. Record concrete findings in `docs/` with the affected class, resource ID, and verification method.
