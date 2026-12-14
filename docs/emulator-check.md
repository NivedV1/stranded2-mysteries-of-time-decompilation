# Emulator verification

The recovered game was built against the actual API classes in FreeJ2ME-Plus 1.53 and run through its headless MobilePlatform engine. The emulator LCD was captured directly, and input was delivered through the emulator's keypad API. The original JAR was run with the same settings for comparison. [FreeJ2ME-Plus 1.53 release](https://github.com/TASEmulators/freej2me-plus/releases/tag/1.53).

## Environment

| Setting | Value |
| --- | --- |
| Emulator | FreeJ2ME-Plus 1.53 |
| Source tag commit | `52b25f75824d247c23e352625be45157bfe87620` |
| Emulator JAR SHA-256 | `ddfd1a6da7abecff267b7ec4067dfd2869c578280f798ddbba8e1df463ca0105` |
| Java runtime | Amazon Corretto 21.0.6 |
| LCD | 480 × 800 |
| File encoding | `ISO_8859_1` |
| Audio | Disabled |
| Game data | Separate temporary directories for original and recovered runs |

The game checks for a display width of 480 pixels and draws a doubled 240 × 348 internal canvas. The selected LCD height leaves unused space below that canvas in both versions.

## Observed results

| Check | Result |
| --- | --- |
| Compilation against emulator API | All 33 game sources compiled |
| MIDlet startup | Original and recovered reached the sound selection prompt |
| Startup prompt | Captured pixels matched exactly |
| Title screen | Captured pixels matched exactly |
| Main menu | Both reached scene 18 and accepted Play Game |
| New game | Both entered scene 101 and displayed Episode 1 |
| Introductory dialogue | Advanced through the dream sequence and arrival in Living Quarters |
| World rendering | Island and Living Quarters terrain, scenery, character, and HUD displayed |
| Inventory | Opened with the left softkey. Original and repaired inventory captures matched exactly |
| Inventory back navigation | Repaired handler returned from scene 102 to scene 101 with the right softkey |
| Movement | Directional input moved the player in Living Quarters and scrolled the camera |

[The recorded results](../analysis/emulator/results.json) include artifact checksums and the startup capture evidence IDs. The original startup capture is `ev_a32f87b34abbf8988ef429098a75da7206459da42321b4b5146c4b5881221450`. The recovered startup capture is `ev_e518bf823faf132c55c8be53c72731bba693f99d84f145ac482e34ad11ad26df`. Interactive follow-up input and screenshots were captured through the same emulator probe using terminal sessions. [The process capture archive](../analysis/emulator/process-captures.json) preserves the startup and title-screen runs.

## Runtime input repair

Emulator testing exposed a branch recovery error in `StringBufferUtil.a(int, boolean)`. The imported CFR control flow handled the left softkey, then allowed the right softkey to fall through to regular key mapping. In the original `t.a(int,boolean)` bytecode, offset 63 jumps to offset 70, which dispatches the softkey command.

Before repair, the original inventory closed with key -7 and returned to scene 101, while the recovered game remained in scene 102. The recovered handler now dispatches both softkeys through the same command branch. It retains reversed layouts, disabled-label suppression, ordinary key mapping, and release behavior.

A regression comparison reproduced the right-softkey mismatch before the repair. Twenty-eight new cases cover both softkeys, positive key-code variants, reversed layouts, disabled labels, back input, numeric input, and releases. All 481 focused comparisons now pass. The rebuilt game was then rerun to confirm inventory opening, right-softkey closing, player movement, and camera scrolling.

## Screenshots

Screenshots are captures of the original and recovered game, so they are game data: they are generated locally with the probe below (saved under the Git-ignored `decompiled/extracted/emulator/`) and are not tracked in this repository. The recorded result files above (`results.json`, `process-captures.json`) remain tracked. After running the probe, the captures are available locally as:

- [Recovered title screen](../decompiled/extracted/emulator/recovered-title.png)
- [Recovered island scene](../decompiled/extracted/emulator/recovered-island.png)
- [Recovered inventory](../decompiled/extracted/emulator/recovered-inventory.png)
- [Living Quarters before movement](../decompiled/extracted/emulator/recovered-gameplay.png)
- [Living Quarters after movement](../decompiled/extracted/emulator/recovered-movement.png)

## Reproduce

Extract `freej2me_plus.jar` from the 1.53 release archive into a local tool directory, then build the recovered JAR using the following command.

```sh
python3 tools/build_emulator.py --emulator-jar /path/to/freej2me_plus.jar
```

This writes `build/stranded2-recovered.jar`. It contains the 33 recovered game classes, the original game resources, and a manifest naming `Stranded2MIDlet`. The compiler's classpath uses the emulator API. The build stages its output before replacing the destination JAR.

To repeat the headless probe, compile the probe class and run it with the emulator on the classpath. The following examples use the Linux classpath separator.

```sh
mkdir -p scratch/emulator-probe scratch/emulator-session
javac --release 8 -cp /path/to/freej2me_plus.jar -d scratch/emulator-probe tools/EmulatorProbe.java
java -Djava.awt.headless=true -Dfile.encoding=ISO_8859_1 -cp /path/to/freej2me_plus.jar:scratch/emulator-probe EmulatorProbe build/stranded2-recovered.jar scratch/emulator-session
```

The probe accepts these commands on standard input.

```text
snapshot startup
key -5
state
key -6
snapshot inventory
key -7
key -3
snapshot gameplay
quit
```

Key -5 is fire/select, -6 is the left softkey, -7 is the right softkey, and -3 is left under the tested standard keypad layout. Allow the game to finish each transition before sending the next command. `tap X Y` also sends a pointer press and release. Screenshots are written to the selected session directory; use an ignored directory such as `decompiled/extracted/emulator/` (or the `scratch/emulator-session` above), since the captures are game data and are not tracked. The probe exits on `quit`.

The Java process must use `ISO_8859_1` for this FreeJ2ME-Plus release. Its MobilePlatform constructor attempts to restart the application when the process starts with an unsupported default encoding. [Pinned MobilePlatform source](https://github.com/TASEmulators/freej2me-plus/blob/52b25f75824d247c23e352625be45157bfe87620/src/org/recompile/mobile/MobilePlatform.java).

## Remaining coverage

This run verifies startup and initial gameplay through Living Quarters. Full game completion, later quest paths, save/load after restart, audio output, and physical-device preverification require additional testing. The emulator build targets Java 8 class files for this desktop emulator.
