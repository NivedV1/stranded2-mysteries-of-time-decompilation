# Easter eggs and hidden developer features

Static investigation of the supplied HTC / SE-X1i version 1.0.4 JAR.
SHA-256: `643346a663f22d2563d4383aea9f1be32c5eafd702ed7a1e104cafcd47f3c212`.
No game files or saves were modified and these triggers were not tested in a running game.

## Confirmed: developer cheats

`DisplayManager.b()` (original `k.b()`) reads the application property
`Glu-Cheats-Enable` into `var_boolean_e` (original `k.e`).
`TextFormat.a(String)` accepts `true` case-insensitively, or `1`.
The property is absent from the supplied manifest, so cheats default to disabled.
An external JAD could supply it; none was inspected. The enabling property is:

```text
Glu-Cheats-Enable: true
```

In normal gameplay, state 101, `GameState.void_b(int)` (original `u.b(int)`)
checks this flag and implements the following:

| Input | Hidden behavior |
| --- | --- |
| `*` | Set every inventory quantity, indexes 0–134, to exactly 100. This overwrites quantities rather than adding 100. |
| `#` | Advance to the next story episode and reload through state 100. Clear the episode flags first; stop when the selected episode index is 8. When resuming a save, use the current script episode `ak` as the starting point. |

`StringBufferUtil.int_a(int)` maps ASCII 42 (`*`) to input mask 512,
and ASCII 35 (`#`) to mask 1024. Resource `43d`, read by
`AssetTable.a(1085)`, contains exactly 135 six-integer item records, matching
the inventory cheat's loop bounds. The story resource table has nine entries,
including the initial `-1` sentinel and eight script resources.

Source: `decompiled/final/DisplayManager.java:92`, `TextFormat.java:24`,
`StringBufferUtil.java:125`, and `GameState.java:1816`.

The original bytecode independently confirms both cheats. Reproduce with:

```sh
javap -classpath original/stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar -c -p u
```

In `u.b(int)`, bytecode offsets 492–600 contain the `k.e` gate,
mask checks, episode increment, and the loop writing 100 into all 135 shorts.

## Confirmed: invisible touch shortcuts

With the same cheat flag enabled, `GameCanvas.pointerPressed(int,int)`
(original `c.pointerPressed`) synthesizes the cheat keys from corner taps:

| Logical coordinates, after scaling/rotation | Synthesized input |
| --- | --- |
| `x < 20 && y < 20` | `*`: inventory cheat |
| `x > 220 && y < 20` | `#`: episode skip |

These are the upper corners of the logical 240 × 348 game screen. Physical
coordinates depend on orientation; the unrotated 480 × 696 canvas doubles
logical coordinates. Both key press and release events are synthesized.
Their gameplay effects still require state 101.

Source: `decompiled/final/GameCanvas.java:167`. Original `c` bytecode offsets
31–86 of `pointerPressed` confirm the gate and coordinate tests.

## Likely reference: Back to the Future

English text entry 562 calls a time-machine component **Flux Aviator**.
Entry 1171 says it restores the machine's ability to travel to any time.
The Spanish localization of entry 562 is **Condensador de flujo**,
literally a flux capacitor. This strongly suggests a reference to the
[flux capacitor from Back to the Future](https://backtothefuture.fandom.com/wiki/Flux_capacitor).
The component and translations are observed facts; developer intent is inferred.

Evidence read directly from the original JAR: container `4`, entries 562 and
1171, and container `5`, the same entries. Item record 11 in resource `43d`
uses text handle `570360370` (`0x21ff0232`, low entry ID 562).
See entries 562 and 1171 in the generated `decompiled/extracted/strings_en.txt` (lines 190 and 680), produced by `tools/extract_resources.py` from container `4`.

## Likely namesake: a real paleontologist

English entry 537 introduces **Professor Victor Van Straelen**.
The name is retained in all six language containers (`3`–`8`).
There was a real paleontologist and naturalist named Victor Van Straelen,
documented by the [Royal Academy of Belgium](https://academieroyale.be/fr/la-biographie-nationale-personnalites-detail/personnalites/victor-van-straelen/Vrai/)
and [Ghent University](https://ugentmemorie.be/personen/van-straelen-victor-1889-1964).
The matching full name and prehistoric subject matter suggest a deliberate
namesake, although the code contains no statement confirming the inspiration.

Source: entry 537 in the generated `decompiled/extracted/strings_en.txt` (line 372); original container `4`, entry 537.

## Search boundary and false leads

The pass inspected the 33-class recovered source tree, input dispatch and
cheat-flag references, the English text dump, selected original localization
entries, inventory/story tables, and the original manifest. No numeric password
or Konami-style input sequence was identified in that input path.
This is not an exhaustive visual inspection of every sprite or a playthrough.

The cheat-only addition to the About screen in `Engine.java:257` is not
a secret developer message: handle `570360738` resolves to entry 930, a
font-character test string in English, and an empty string in the other
five language containers.

REA inventory evidence: `ev_4b044f936d8bf7aedad95c3005bff6ecc102b24def3fa618d6f0442d53a9da1d`
(archive inventory only; gameplay findings come from local source, `javap`,
and resource parsing). All four findings above are answered statically;
runtime activation and any additional visual Easter eggs remain unverified.
