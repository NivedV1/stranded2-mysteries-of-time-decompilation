# Analysis workflow

## Verify the input

Run from the repository root.

```sh
sha256sum original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar
```

Compare the checksum with [input provenance](provenance.md) before comparing analysis results between game variants.

## Inspect recovered source

Start with `decompiled/renamed/GameMIDletSTRANDED2.java` and trace its references into the other classes. Use `decompiled/classes/` to compare the initial decompiler output. Both trees retain the obfuscated class names.

The summaries identify incomplete recovery in these methods.

| Class | Method |
| --- | --- |
| `c` | `keyPressed(int)` |
| `u` | `b(int)` |
| `u` | `t()` |

Record each symbol interpretation with its original name, proposed meaning, and supporting bytecode or runtime evidence.

## Reproduce decompiler output

The imported summaries identify CFR 0.152. With a local copy of that tool and a Java runtime, the following commands provide a starting point for regenerating output into ignored scratch directories.

```sh
java -jar /path/to/cfr-0.152.jar original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar --outputdir scratch/classes
java -jar /path/to/cfr-0.152.jar original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar --renamedupmembers true --outputdir scratch/renamed
```

The exact commands used for the imported source trees were unavailable. Compare new output before replacing tracked files, and record the complete invocation for future runs.

## Inspect resources

```sh
python3 tools/resdump.py decompiled/resources/e
python3 tools/hdr_probe.py decompiled/resources/e
python3 tools/decode.py
```

`resdump.py` parses the container layout described in its module documentation and prints entry classifications. `hdr_probe.py` explores alternative header layouts. `decode.py` processes the resource directory and exports recognized entries to `decompiled/extracted/`.

The current container interpretation uses big-endian flags and a count, optional consecutive IDs, variable-width offsets, and a final end marker. Confirm changes against the resource-loading code in class `w` and actual resource bytes. Keep resource IDs and byte offsets in analysis notes so findings can be checked.

## Recovery priorities

1. Resolve the methods flagged by CFR using bytecode inspection.
2. Map class and member names with evidence from their callers and resource references.
3. Establish the required J2ME APIs and a reproducible compilation process.
4. Verify resource classifications and document additional formats.
5. Record an emulator configuration and compare recovered behavior with the original JAR.
