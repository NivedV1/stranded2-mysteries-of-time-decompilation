# Class rename evidence

The jar is a Glu Mobile MIDP 2.0 / CLDC 1.1 build: 33 obfuscated classes, 280
resources. Names below are derived from behaviour in the bytecode and from the
resources each class touches, never from shape alone.

Generated map: `decompiled/final/RENAME_MAP.txt`.
Applied by: `tools/rename.py` (scope-aware, type positions only).
Verified by: `tools/verify_rename.py` — 33/33 files invert exactly.

---

## Entry point and frame loop

| obf | name | evidence |
|---|---|---|
| `GameMIDletSTRANDED2` | `Stranded2MIDlet` | `extends MIDlet`, only `startApp`/`destroyApp`/`pauseApp` |
| `c` | `GameCanvas` | `extends Canvas implements Runnable`; owns the paint loop and `keyPressed` |
| `k` | `DisplayManager` | holds `Display`, `width`/`height`, soft-key state |
| `x` | `Engine` | static scene switch on `n5`; drives `GameState`, `HudRenderer`, `MapData` |
| `u` | `GameState` | largest class; menu/in-game state machine, entity list, movement |

## World and resources

| obf | name | evidence |
|---|---|---|
| `w` | `ResourceManager` | `a(int)` handle decode, `b(int)` container header parse |
| `n` | `MapData` | `a()` loads `4aa`; `a(int)` loads `4ab+n`; tileset deref `571016496 + (ts<<16) + t` |
| `v` | `SpriteCatalog` | sprite id → atlas page lookup using the `4aa` page table |
| `m` | `EntityFactory` | `a(int,int,Object[],...)` builds `Object[]` variants keyed by scene |
| `o` | `HashUtil` | static object store; `var_boolean_a`/`var_int_a` gate HUD hit-testing |
| `i` | `AssetTable` | maps logical asset ids to handles |
| `l` | `AssetUser` | empty marker `extends s`; declares the "uses assets" contract |
| `s` | `AssetConstants` | `byte[]` payloads `l`,`m`,`n` and boxed `Integer` 0–3 |
| `aa` | `ResourceOverlay` | overlays resource bytes without copying |

## Entities and rendering

| obf | name | evidence |
|---|---|---|
| `b` | `Entity` | per-object state; `e(Entity)` is the generic update step |
| `y` | `EntityList` | add/remove/iterate over `Entity`, used by `GameState` |
| `p` | `SpriteImage` | wraps `Image`/`byte[]`; `a(Graphics,…)`/`b(Graphics,…)` blit |
| `h` | `HudRenderer` | static `c,d,e,f` = HUD rect; `a(String)` draws the message bar |
| `ae` | `TextRenderer` | `Font` glyph advancing, `char[]` layout, clip-aware draw |
| `e` | `Rect` | 4 public ints `c,d,e,f`; `a(Rect,int,int)` = hit test |
| `q` | `ScreenUtil` | `a(Graphics)` sets a global clip; `fillRect` helper |
| `ad` | `PathNode` | `int[]` waypoint list consumed by the HUD heading |
| `ac` | `TextFormat` | number/string formatting for HUD text |

## Input, audio, persistence, misc

| obf | name | evidence |
|---|---|---|
| `t` | `StringBufferUtil` | key event queue + `StringBuffer` reuse; `a(int)`/`b(int)` poll |
| `r` | `SoundPlayer` | `Manager.playTone`/player start-stop |
| `f` | `SoundBank` | tone/sample id table with enable flags |
| `af` | `TimerBank` | scheduled callbacks with remaining-ticks counters |
| `z` | `SaveStore` | `RecordStore` open/read/write of the save blob |
| `g` | `Rng` | `java.util.Random` wrapper: `a(int,int)` inclusive range, binary search helper |
| `j` | `BitMasks` | `a(boolean[])` packs flags into an int bitmask |
| `d` | `BitSetUtil` | bit tests/sets over `int[]`, used by the tileset masks |
| `ab` | `StreamIO` | `DataInputStream` helpers and length-prefixed reads |

---

## Renaming rules that keep this safe

Single-letter class names are also legal field and local names, so a directory
of blind substitutions is wrong. `tools/rename.py` therefore rewrites a token
**only in a position where a type can legally appear**:

1. `class|interface|extends|implements|throws X`
2. `new X(` / `new X[`
3. casts `(X)` — skipped when `X` is a declared member of the same file
4. `instanceof X`, `catch (X`
5. declared types `X name`
6. static access `X.member` — skipped when `X` is declared in the same file
7. the class' own constructor name

That last exclusion is why `h.c` in `Engine.java` keeps its single letter: CFR
also emitted a field `h` in that class, so the text is ambiguous even though
the bytecode (`getstatic h.c`) is not. Resolving that collision properly needs
the variable renamed, not the class — it is left as-is because it is a CFR
artifact, not a naming decision.

## Method names: deliberately not renamed

Only 60 of the 97 method names in the jar are globally unique. The rest are
shared single letters (`a`, `b`, …) plus CFR's generated `byte_arr_a` family,
and a method token is not distinguishable from a field or local token without
full type attribution. Renaming those by text would corrupt call sites.

What is available instead is a per-class role map (above), which is what a
reader actually needs: the class names make the call graph legible
(`GameState` → `EntityFactory` → `Entity`), and the two largest state machines
(`GameState.b(int)` case 103, `GameState.t()`) were reconstructed from bytecode
with inline comments.

## Why the compile count is not the oracle

Raw CFR output does not compile, and never did: it prints literal `null[...]`
for dead array paths, emits `** GOTO lbl-1000` for irreducible branches,
collapses distinct local slots onto one name, and loses parts of three method
bodies. `javac` aborts on syntax long before semantic analysis, so repairing
syntax *raises* the visible error count. Four methods were repaired by hand
from bytecode after the rename pass (listed in `tools/verify_rename.py` as
`PATCHED`); the rename layer itself is checked structurally instead, by
inverting the 1:1 class map and demanding byte equality. Result: **33/33**.
