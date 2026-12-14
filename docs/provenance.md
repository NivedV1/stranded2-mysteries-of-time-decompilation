# Input provenance

The initial import comes from the files already present in the local project workspace. Identification below comes directly from the supplied JAR and existing decompiler reports.

## Supplied artifact

| Field | Value |
| --- | --- |
| Filename | `stranded2_HTC_HTCRhodiumTouchPro2_efigs_pt_SE-X1i.jar` |
| Size | 611,951 bytes |
| SHA-256 | `643346a663f22d2563d4383aea9f1be32c5eafd702ed7a1e104cafcd47f3c212` |
| MIDlet name | Stranded 2 |
| MIDlet description | Stranded 2 Mysteries of Time 2D |
| Version | 1.0.4 |
| Vendor | Glu Mobile Ltd |
| Created by | Metaflow |
| Entry point | `GameMIDletSTRANDED2` |
| Profile | MIDP-2.0 |
| Configuration | CLDC-1.1 |

The device variant is inferred from the supplied filename. The `efigs_pt` suffix is retained as part of that filename. The languages supported by this variant require further inspection.

## Manifest

```text
Manifest-Version: 1.0
MIDlet-Name: Stranded 2
MIDlet-Version: 1.0.4
MIDlet-Vendor: Glu Mobile Ltd
MIDlet-1: Stranded 2, /i.png, GameMIDletSTRANDED2
MicroEdition-Profile: MIDP-2.0
MicroEdition-Configuration: CLDC-1.1
MIDlet-Icon: /i.png
MIDlet-Description: Stranded 2 Mysteries of Time 2D
Created-By: Metaflow
```

## Imported analysis

- `decompiled/classes/` contains 33 Java files and a CFR 0.152 summary.
- `decompiled/renamed/` contains 33 Java files and a CFR 0.152 summary. Generated member names distinguish duplicate identifiers.
- The JAR contains 280 non-class resource files. They and the English and Italian text dumps are game data, so they are not tracked; `tools/extract_resources.py` regenerates them into the Git-ignored `decompiled/extracted/resources/`, `decompiled/extracted/strings_en.txt` (container `4`) and `decompiled/extracted/strings_it.txt` (container `3`) from each reader's own JAR.
- The imported decoder report classifies 33 resources as containers and 245 as raw data. Standalone PNG and MIDI files are skipped by the decoder.
- The resource manifest was imported from the workspace. Its original generation command was unavailable.

The Python tools were imported with repository-relative paths substituted for workstation-specific absolute paths in `decode.py` and `hdr_probe.py`.
