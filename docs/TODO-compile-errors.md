# Compilation recovery

The previous baseline reported 730 game-source errors and two MIDP stub errors. All 33 recovered game sources and all 20 MIDP stub sources now compile with zero errors using `javac --release 8`.

## Verify

Use a JDK that supports `--release 8`, Python 3, and Git.

```sh
python3 tools/verify_rename.py
python3 tools/verify_compile.py
```

The first command regenerates the curated sources into a temporary directory and compares all 33 Java files and the rename map byte for byte. The second performs a clean compilation into a temporary directory, then runs 481 focused comparisons against the supplied original JAR.

The compiler check uses the bundled MIDP declarations. Device packaging, preverification, and full emulator gameplay remain to be established. The temporary class files are removed after verification.

## Repairs applied

| Area | Repair | Evidence |
| --- | --- | --- |
| Static class references | Resolve obfuscated qualifiers such as `k.var_int_b` to `DisplayManager.var_int_b`, while retaining actual field accesses | Original class names, field and method descriptors, and compiler diagnostics |
| Type references | Restore missed class names in casts, declarations, and generic type arguments | Original descriptors and renamed class map |
| Engine drawing and messages | Give images, graphics contexts, text, and substitution arrays distinct local variables | Calls to Image, Graphics, String, and the original `x` method bodies |
| Entity collision data | Use integer arrays for corner records and boolean arrays for blocked corners | Array opcodes in `b`, with corner records compared to the original JAR |
| Entity and animation rendering | Restore `this` references where CFR reused a Graphics parameter or emitted `super.c` | Instance field accesses and private method calls in `b` and `ad` |
| Map resource loading | Split chained narrowing assignments and restore explicit BitSetUtil calls | Signed `readByte`/`readShort` values and the `n` loader |
| Script state | Restore omitted local declarations and distinguish task headers, matrices, item notifications, and entity references | Primitive and reference use sites in `u` |
| Save data | Separate enumeration keys, integer values, vectors, matrices, and entity variables | Save serialization in `u`, with serialized bytes and read results compared against the original JAR |
| Input and conditions | Separate boolean parameters from reused integer locals and preserve 0/1 values where required | Boolean method descriptors and integer branch use sites |
| Stream exceptions | Declare IOException on stream helpers and loaders that propagate it | DataInputStream and DataOutputStream calls, preserving existing exception handlers |
| Area icon selection | Assign the selected icon for every branch before drawing it | Icon selection in `u.a(Graphics,int)` |
| Literal-null array paths | Add explicit array types to literal-null accesses | The original `g` and `ae` bytecode also contains literal nulls. Their exception behavior is retained |

## Reproducible generation

`decompiled/renamed/` remains the imported duplicate-member-renamed CFR output. `tools/rename.py` performs the mechanical class transformation and applies `tools/source-repairs.patch` in a temporary staging directory. It publishes the resulting files after the patch applies successfully.

```sh
python3 tools/rename.py --output scratch/recovered
```

Running `python3 tools/rename.py` regenerates `decompiled/final/` with the recorded repairs. Further edits to the recovered sources should also update the patch. The reproducibility check reports a difference when the source tree and patch disagree.

The earlier inverse-name check was limited to mechanical renaming and exempted several repaired classes. The current check validates the complete renamed and repaired output against the checked-in source tree. It establishes reproducibility. The comparison harness provides separate behavioral checks.

## Focused comparisons

`tools/CompilationChecks.java` loads the original JAR and the recovered classes in isolated class loaders. It selects original methods by their full parameter and return types, since the original bytecode includes methods that differ only in return type.

The 481 comparisons cover the following behavior.

- Save serialization and deserialization for boolean, byte, short, integer, and nested integer arrays, including null arrays and truncated input.
- Resource stream readers, including malformed and negative-length input.
- Masked integer sorting with deterministic randomized fixtures.
- The literal-null binary-search path and its exception type.
- Text substitution and boolean text parsing.
- Entity collision corner records for overlapping, touching, and separated positions.
- Softkey press and release handling, including reversed layouts and disabled labels.

These checks exercise utility and data-handling methods. The initial emulator run now verifies startup, introductory rendering, inventory navigation, movement, and camera scrolling. It also exposed and verified a repair to the right-softkey branch. [Emulator verification](emulator-check.md) records the observations and remaining coverage.

## MIDP declarations

Added the missing MIDletStateChangeException and ConnectionNotFoundException declarations, plus the API methods used by the recovered game for platform requests, image graphics, substring widths, clipping, arcs, colors, and command priority. These declarations support compilation. The stubs supply placeholder method bodies.

The platform request and graphics signatures were checked against the MIDP reference API. [MIDlet reference](https://docs.oracle.com/javame/config/cldc/ref-impl/midp2.0/jsr118/javax/microedition/midlet/MIDlet.html), [Image reference](https://docs.oracle.com/javame/config/cldc/ref-impl/midp1.0/jsr037/javax/microedition/lcdui/Image.html), [Graphics reference](https://docs.oracle.com/javame/config/cldc/ref-impl/midp2.0/jsr118/javax/microedition/lcdui/Graphics.html).
