#!/usr/bin/env python3
"""Extract game data from your own copy of the Stranded 2 JAR.

Writes only into the Git-ignored ``decompiled/extracted/`` directory:

* every non-class JAR entry to ``decompiled/extracted/resources/``
  (the layout ``decode.py``, ``resdump.py``, ``hdr_probe.py`` and
  ``levelmap.py`` read), and
* the English (container ``4``) and Italian (container ``3``) text
  dumps to ``decompiled/extracted/strings_en.txt`` and
  ``decompiled/extracted/strings_it.txt`` as ``id<TAB>text`` lines in
  container order, skipping the leading PNG entry. A single leading
  control byte (present on entries 481, 995 and 1191) is dropped and
  trailing NULs are stripped, matching the game's text entries.

The supplied JAR is never redistributed by this repository; place your
own copy in ``original/`` (see README.md for the exact artifact) or
pass ``--jar``.
"""

import argparse
import zipfile
from pathlib import Path

from resdump import parse as parse_container

ROOT = Path(__file__).resolve().parents[1]
EXTRACTED = ROOT / "decompiled" / "extracted"

# Locale containers 3-8 hold the same entry IDs; 4 is English and 3 Italian.
STRING_CONTAINERS = {"strings_en.txt": "4", "strings_it.txt": "3"}


def find_jar(explicit):
    if explicit:
        return explicit
    candidates = sorted((ROOT / "original").glob("*.jar")) + sorted(ROOT.glob("*.jar"))
    return candidates[0] if candidates else None


def extract_resources(archive, output):
    output.mkdir(parents=True, exist_ok=True)
    written = 0
    for name in archive.namelist():
        if name.endswith("/") or name.endswith(".class"):
            continue
        target = (output / name).resolve()
        if EXTRACTED.resolve() not in target.parents:
            raise ValueError(f"refusing to extract outside {EXTRACTED}: {name!r}")
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(archive.read(name))
        written += 1
    return written


def extract_strings(archive, output):
    output.mkdir(parents=True, exist_ok=True)
    for filename, container in STRING_CONTAINERS.items():
        parsed = parse_container(archive.read(container))
        lines = []
        for entry_id, entry in zip(parsed["ids"], parsed["entries"]):
            if entry.startswith(b"\x89PNG"):
                continue
            if entry and entry[0] < 32:
                entry = entry[1:]
            lines.append(f"{entry_id}\t{entry.decode('utf-8').rstrip(chr(0))}")
        (output / filename).write_text("\n".join(lines), encoding="utf-8")
        print(f"{filename}: {len(lines)} entries from container {container}")


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--jar", type=Path)
    args = parser.parse_args()
    jar = find_jar(args.jar)
    if jar is None:
        parser.error("Provide the original game JAR with --jar or place it in original/")
    with zipfile.ZipFile(jar) as archive:
        count = extract_resources(archive, EXTRACTED / "resources")
        extract_strings(archive, EXTRACTED)
    print(f"Extracted {count} resource files to {EXTRACTED / 'resources'}")


if __name__ == "__main__":
    main()
