# Stranded 2 — Mysteries of Time

Private research repository for the decompilation and resource analysis of the J2ME game **Stranded 2 Mysteries of Time 2D** by Glu Mobile Ltd. The project starts from the supplied HTC Rhodium / Touch Pro 2 and SE-X1i JAR variant.

The supplied JAR's manifest identifies the game as *Mysteries of Time*. This repository uses that title for the game referred to as “Stranded 2 Journey of Time” in the project request.

## Current status

The initial import includes 33 Java classes decompiled with CFR 0.152, a second decompiler output with renamed duplicate members, 280 resource files, English and Italian text dumps, and Python resource inspection tools.

Source recovery and resource analysis are in progress. Recompilation and runtime behavior have yet to be verified. CFR reports incomplete control-flow recovery in `c.keyPressed(int)`, `u.b(int)`, and `u.t()`. Original obfuscated class names remain useful for comparison with the bytecode.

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
  extracted/               Generated assets, ignored by Git
tools/
  decode.py                Decode resource containers and write a report
  resdump.py               Inspect resource container entries
  hdr_probe.py             Explore candidate resource header layouts
docs/
  provenance.md            Input identity, manifest, and import details
  workflow.md              Analysis commands and recovery priorities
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
