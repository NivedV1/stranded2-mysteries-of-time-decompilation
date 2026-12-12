# TODO — remaining compile errors

`decompiled/final/` does not fully compile. This is inherited from CFR, not
from the rename pass: the rename layer is proven faithful by
`python3 tools/verify_rename.py` (33/33 files are exact inverses of the raw
CFR output).

**Current state: 730 errors in project sources** (plus 2 in the bundled MIDP
stubs, which are a stub-fidelity issue, not a game issue).

Reproduce with:

```bash
javac -nowarn -Xmaxerrs 100000 -d /tmp/out \
  -sourcepath tools/midp-stubs \
  tools/midp-stubs/javax/microedition/*/*.java \
  decompiled/final/*.java
```

## Root cause

CFR collapses distinct local slots onto one name and mixes up static fields and
class names. The dominant symptom is that it emits **both a field and a class
with the same single letter**, which Java forbids in one scope:

```java
// decompiled/final/Engine.java
private static int h;          // field named h
...
h.c                            // bytecode: getstatic h.c  (the CLASS h)
```

Since the field shadows the class inside the method body, `h.c` never resolves.
The same collision produces `String[] s` being assigned an `Image`, and so on.
Fixing these correctly means renaming the **variables** per method scope, which
requires a real local-variable table rather than text matching.

## Errors by file

| file | errors | distinct lines | line range |
|---|---|---|---|
| `Engine.java` | 289 | 194 | 52–976 |
| `GameState.java` | 194 | 162 | 334–7245 |
| `Entity.java` | 133 | 88 | 54–1762 |
| `HudRenderer.java` | 53 | 51 | 36–443 |
| `TextRenderer.java` | 16 | 15 | 32–173 |
| `StringBufferUtil.java` | 11 | 10 | 44–277 |
| `MapData.java` | 10 | 10 | 84–193 |
| `HashUtil.java` | 7 | 4 | 86–105 |
| `SpriteCatalog.java` | 5 | 5 | 74–183 |
| `PathNode.java` | 3 | 3 | 90–162 |
| `ResourceManager.java` | 3 | 1 | 224 |
| `GameCanvas.java` | 2 | 2 | 76–203 |
| `Rng.java` | 2 | 2 | 14–18 |
| `DisplayManager.java` | 1 | 1 | 276 |
| `EntityFactory.java` | 1 | 1 | 29 |

## Errors by category

| category | count | example |
|---|---|---|
| `int cannot be dereferenced` | 407 | `Engine:52` |
| `cannot find symbol` | 159 | `DisplayManager:276` |
| `bad operand types for '!='` | 18 | `Entity:1443` |
| `bad operand types for '=='` | 16 | `Entity:1382` |
| `array required, but Object found` | 15 | `GameState:3885` |
| `boolean cannot be converted to int` | 12 | `Engine:361` |
| `array required, but <null> found` | 12 | `TextRenderer:32` |
| `non-static variable i cannot be referenced from a static context` | 6 | `Entity:1338` |
| `boolean cannot be converted to int[]` | 6 | `GameState:4665` |
| `possible lossy conversion from int to byte` | 5 | `Entity:721` |
| `String[] cannot be converted to Graphics` | 4 | `Engine:84` |
| `int cannot be converted to int[]` | 4 | `GameState:4703` |
| `int cannot be converted to boolean` | 4 | `GameState:5669` |
| `Integer cannot be converted to Vector` | 4 | `GameState:6415` |
| `possible lossy conversion from int to short` | 3 | `PathNode:162` |
| `Image cannot be converted to String[]` | 3 | `Engine:186` |
| `String[] cannot be converted to Image` | 3 | `Engine:190` |
| `Object cannot be converted to Entity` | 3 | `Entity:1255` |
| `Object cannot be converted to int[][]` | 3 | `GameState:3900` |
| `Object cannot be converted to int[]` | 3 | `GameState:4038` |
| `int[][] cannot be converted to int[]` | 3 | `GameState:4664` |
| `incomparable types: boolean and int` | 3 | `GameState:5670` |
| `boolean cannot be dereferenced` | 3 | `HashUtil:87` |
| everything else (34 categories, 1–2 each) | ~43 | see below |

Remaining long tail of 1–2-count errors worth handling individually:

- `GameState:4190` — `reference to void_a is ambiguous` (overload set is real; needs an explicit cast)
- `GameState:541` — `Enumeration<Integer>` used where an `Enumeration` is expected
- `GameState:6093` — `bad operand type boolean for unary operator '++'` and `bad operand types for '<'` (same line)
- `GameState:4412` / `4420` — `char[][]` / `char[]` type mixups
- `GameState:6498`, `Entity:1255` — `Entity`/`Object` vector element type
- `TextRenderer:44`/`45` — `String` vs `TextRenderer` argument order swapped
- `HudRenderer:64`–`66` — `Object[]`/`String`/`int[]` argument mixup
- `ResourceManager:224` — `no suitable constructor found for String(Object,String)`
- `EntityFactory:29` — `bad type in conditional expression`
- `Rng:14` — `<null> cannot be dereferenced` (dead `aconst_null` path, present in bytecode)
- `GameCanvas:76`, `203` — soft-key handling
- `DisplayManager:276` — missing symbol

## Suggested order of work

1. **Fix the shadowing collisions** (`int cannot be dereferenced`, 407 errors —
   56% of the total). One systematic pass over variable declarations that share
   a name with a class key removes most of the count at once.
2. **`cannot find symbol` (159)** — likely the same collision seen from the
   other side, plus fields CFR failed to declare.
3. **Method-scoped local typing** (`boolean`↔`int`, `[]` confusions) — these need
   the bytecode's local variable table rather than guesswork.
4. **Long tail** — hand-check against `javap -c`, as was already done for
   `GameCanvas.keyPressed`, `GameState.t()`, `GameState.b(int)` case 103,
   `Rng.a(int[],int,int,int)` and `TextRenderer`'s glyph locals.

## Already repaired by hand

These four were rebuilt from bytecode and are correct now; they are listed in
`tools/verify_rename.py` under `PATCHED` so the structural check stays honest:

| location | was | now |
|---|---|---|
| `GameCanvas.keyPressed` | `if (!c) ** GOTO lbl-1000` | side-swapped if/else chain |
| `GameState.t()` | scrambled `av`/`F` matrix | three-way branch on `var_byte_a` |
| `GameState.b(int)` case 103 | `lbl231`/`lbl220` gotos | `dispatch:` labeled block |
| `Rng.a(int[],…)`, `TextRenderer` glyphs | `void varN_M` | `int varN_M` |

## Note on the MIDP stubs

`tools/midp-stubs/` is a hand-written minimal MIDP 2.0 / CLDC 1.1 surface, just
enough to typecheck. It has 2 known errors of its own (`MIDlet.java:8`, `:11`),
so `javac` reports 732 total while only 730 belong to the game sources.
