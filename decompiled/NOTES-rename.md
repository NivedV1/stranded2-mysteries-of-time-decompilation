# Class rename evidence

The jar is a Glu Mobile MIDP 2.0 / CLDC 1.1 build: 33 obfuscated classes, 280
resources. Names below are derived from behaviour in the bytecode and from the
resources each class touches, never from shape alone.

Generated map: `decompiled/final/RENAME_MAP.txt`.
Applied by `tools/rename.py` using a mechanical class-name transformation followed by the tracked source repair patch. `tools/verify_rename.py` reproduces all 33 Java files and their rename map exactly. `tools/verify_compile.py` checks compilation and focused behavior against the original JAR.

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

The initial transformation conservatively retains ambiguous qualifiers when a field shares a class name. The tracked `tools/source-repairs.patch` resolves those qualifiers using their class and member evidence and includes the remaining compilation repairs. [Compilation recovery notes](../docs/TODO-compile-errors.md) record the repair categories and verification scope.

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

## Source recovery verification

The imported CFR output retains decompiler defects and remains available in `classes/` and `renamed/`. The curated `final/` tree compiles after applying the tracked repairs. Reproducing those files verifies the transformation and patch together. The focused comparison harness separately checks 453 outcomes against the original JAR. Full gameplay behavior requires emulator verification.
