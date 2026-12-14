# Analysis workflow

## Verify the input

Run from the repository root.

```sh
sha256sum original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar
```

Compare the checksum with [input provenance](provenance.md) before comparing analysis results between game variants.

## Inspect recovered source

Start with `decompiled/final/Stranded2MIDlet.java` and trace its references into the other classes. `decompiled/classes/` and `decompiled/renamed/` preserve the imported CFR output. The curated sources include recorded compilation repairs.

The imported CFR summaries originally identified incomplete recovery in these methods. The curated output includes their recorded repairs.

| Class | Method |
| --- | --- |
| `c` | `keyPressed(int)` |
| `u` | `b(int)` |
| `u` | `t()` |

Record each symbol interpretation with its original name, proposed meaning, and supporting bytecode or runtime evidence.

## Verify recovered source

```sh
python3 tools/verify_rename.py
python3 tools/verify_compile.py
```

The checks reproduce all 33 Java files, perform a clean compilation with the MIDP stubs, and compare 481 focused outcomes with the original JAR. [The compilation recovery notes](TODO-compile-errors.md) record their scope.

To regenerate the repaired tree in a scratch directory, run the following command.

```sh
python3 tools/rename.py --output scratch/recovered
```

## Reproduce decompiler output

The imported summaries identify CFR 0.152. With a local copy of that tool and a Java runtime, the following commands provide a starting point for regenerating output into ignored scratch directories.

```sh
java -jar /path/to/cfr-0.152.jar original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar --outputdir scratch/classes
java -jar /path/to/cfr-0.152.jar original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar --renamedupmembers true --outputdir scratch/renamed
```

The exact commands used for the imported source trees were unavailable. Compare new output before replacing tracked files, and record the complete invocation for future runs.

## Inspect resources

```sh
python3 tools/extract_resources.py
python3 tools/resdump.py decompiled/extracted/resources/e
python3 tools/hdr_probe.py decompiled/extracted/resources/e
python3 tools/decode.py
```

`extract_resources.py` writes the JAR's resources and text dumps to the Git-ignored `decompiled/extracted/` from your own copy of the game. `resdump.py` parses the container layout described in its module documentation and prints entry classifications. `hdr_probe.py` explores alternative header layouts. `decode.py` processes the extracted resource directory and exports recognized entries to `decompiled/extracted/`.

The current container interpretation uses big-endian flags and a count, optional consecutive IDs, variable-width offsets, and a final end marker. Confirm changes against the resource-loading code in class `w` and actual resource bytes. Keep resource IDs and byte offsets in analysis notes so findings can be checked.

## Recovery priorities

1. Establish J2ME SDK configuration, device packaging, and preverification.
2. Record an emulator configuration and compare gameplay with the original JAR.
3. Extend method and member names with evidence from their callers and resources.
4. Recover story-dependent world changes and additional resource semantics.
