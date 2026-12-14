#!/usr/bin/env python3
"""Export Stranded 2 world areas and render their original sprite artwork.

Reads the supplied JAR without executing it. See docs/map-analysis.md for
field evidence, rendering choices, and remaining uncertainties.
"""

import argparse
from functools import lru_cache
import hashlib
from io import BytesIO
import json
from pathlib import Path
import struct
import zipfile

from PIL import Image

from levelmap import Reader, parse_map, parse_sprite_page_table
from resdump import parse as parse_container


ROOT = Path(__file__).resolve().parents[1]
TILE_SIZE = 24
TERRAIN_BUNDLES = [126, -1, -1, 123, 124, 125, 127, 129, 130, 132]

# AssetTable.a(1085), in the exact order read from resource 43d.
TABLE_SCHEMA = [
    ("beacons", "short"),
    ("text_pairs", "int[]"),
    ("unknown_int_g", "int"),
    ("aquarium_entries", "int"),
    ("garden_entries", "int"),
    ("conditional_connections", "short[]"),
    ("unknown_short_rows_b", "short[]"),
    ("bio_groups", "short[]"),
    ("enclosure_groups", "byte[]"),
    ("conditional_spawns", "short[]"),
    ("unknown_int_a", "int"),
    ("tile_properties", "byte[]"),
    ("areas", "int"),
    ("item_data", "int"),
    ("unused_ints", "int"),
    ("special_bundle_themes", "byte"),
    ("item_images", "int"),
    ("connections", "byte[]"),
    ("common_bundles", "byte"),
    ("additional_common_bundles", "byte"),
    ("unused_bytes", "byte"),
    ("theme_bundles", "byte[]"),
]


def read_array(reader, kind):
    count = reader.u16()
    if kind.endswith("[]"):
        return [read_array(reader, kind[:-2]) for _ in range(count)]
    width, code = {"byte": (1, "b"), "short": (2, "h"), "int": (4, "i")}[kind]
    return list(struct.unpack(">" + str(count) + code, reader.bytes(count * width)))


def read_tables(data):
    reader = Reader(data)
    reader.u8()  # AssetTable's leading format byte.
    tables = {name: read_array(reader, kind) for name, kind in TABLE_SCHEMA}
    if not reader.done():
        raise ValueError("Unconsumed data in resource 43d")
    if len(tables["areas"]) % 5:
        raise ValueError("Area table must contain five integers per area")
    return tables


class GameAssets:
    def __init__(self, archive):
        self.archive = archive
        self.sprite_table = parse_sprite_page_table(self.read("4aa"))
        if len(self.sprite_table["entries"]) != 1488:
            raise ValueError("Expected 1488 sprite references in 4aa")
        if len(self.read("4aa")) != 48 + 1488 * 3:
            raise ValueError("Unexpected trailing data in 4aa")

    def read(self, name):
        return self.archive.read(name)

    @lru_cache(maxsize=None)
    def container(self, name):
        parsed = parse_container(self.read(name))
        return dict(zip(parsed["ids"], parsed["entries"]))

    def english(self, handle):
        if handle < 0:
            return None
        return self.container("4")[handle & 0x7FFF].decode("utf-8").rstrip("\x00")

    @lru_cache(maxsize=None)
    def bundle(self, bundle_id):
        return parse_map(self.read(format(0x4AB + bundle_id, "x")))

    @lru_cache(maxsize=None)
    def sprite(self, reference):
        sprite_id, transform = self.sprite_table["entries"][reference]
        page = 0
        remaining = sprite_id
        while remaining >= self.sprite_table["pages"][page]:
            remaining -= self.sprite_table["pages"][page]
            page += 1
        # MapData.b: 0x22090530 + (page << 16) + sprite_id.
        data = self.container(format(9 + page, "x"))[0x530 + sprite_id]
        with Image.open(BytesIO(data)) as source:
            image = source.convert("RGBA")
        transforms = {
            1: Image.Transpose.FLIP_TOP_BOTTOM,
            2: Image.Transpose.FLIP_LEFT_RIGHT,
            3: Image.Transpose.ROTATE_180,
            4: Image.Transpose.TRANSPOSE,
            5: Image.Transpose.ROTATE_270,
            6: Image.Transpose.ROTATE_90,
            7: Image.Transpose.TRANSVERSE,
        }
        if transform:
            image = image.transpose(transforms[transform])
        return image

    @lru_cache(maxsize=None)
    def frame(self, bundle_id, sequence_id=0):
        """Render the first frame of one sequence, returning image and origin."""
        bundle = self.bundle(bundle_id)
        frame_id, _duration = bundle["layer2"][sequence_id][0]
        # PathNode.c draws the pieces in reverse storage order.
        pieces = [(self.sprite(ref), x, y)
                  for ref, x, y in reversed(bundle["layer1"][frame_id])]
        if not pieces:
            return Image.new("RGBA", (1, 1)), 0, 0
        left = min(x for _, x, _ in pieces)
        top = min(y for _, _, y in pieces)
        right = max(x + image.width for image, x, _ in pieces)
        bottom = max(y + image.height for image, _, y in pieces)
        result = Image.new("RGBA", (right - left, bottom - top))
        for image, x, y in pieces:
            result.alpha_composite(image, (x - left, y - top))
        return result, left, top


def read_area(assets, tables, area_id, object_definitions):
    row = tables["areas"][area_id * 5:area_id * 5 + 5]
    handle, environment, unknown, name_handle, period = row
    resource = format(handle & 0x7FFF, "x")
    reader = Reader(assets.read(resource))
    theme, height, width = reader.u8(), reader.u8(), reader.u8()
    grid = list(reader.bytes(width * height))
    objects = []
    for _ in range(reader.u8()):
        definition_id, x, y = reader.u8(), reader.s16(), reader.s16()
        definition = object_definitions[definition_id]
        objects.append({"definition_id": definition_id, "bundle_id": definition[0],
                        "x": x, "y": y})
    trailer = reader.bytes(len(reader.d) - reader.p)
    properties = tables["tile_properties"][theme]
    tile_types = len(properties) // 3
    if any(value != 255 and value >= tile_types for value in grid):
        raise ValueError("Invalid tile type in area " + str(area_id))
    return {
        "id": area_id, "name": assets.english(name_handle),
        "resource": resource, "handle": handle, "name_handle": name_handle,
        "period": period, "environment_flag": environment,
        "unknown_table_field": unknown, "theme": theme,
        "width": width, "height": height, "tile_size": TILE_SIZE,
        "terrain_bundle": TERRAIN_BUNDLES[theme], "tiles": grid,
        "tile_properties": [properties[i:i + 3] for i in range(0, len(properties), 3)],
        "objects": objects, "uninterpreted_trailer_hex": trailer.hex(),
    }


def draw_object(scene, assets, area, obj):
    image, left, top = assets.frame(obj["bundle_id"])
    tile_row, tile_col = obj["y"] // TILE_SIZE, obj["x"] // TILE_SIZE
    elevation = 0
    if 0 <= tile_row < area["height"] and 0 <= tile_col < area["width"]:
        tile = area["tiles"][tile_row * area["width"] + tile_col]
        if tile != 255:
            elevation = area["tile_properties"][tile][2] * TILE_SIZE
    scene.alpha_composite(image, (obj["x"] + left, obj["y"] + top - elevation))


def render_area(assets, area, output):
    size = (area["width"] * TILE_SIZE, area["height"] * TILE_SIZE)
    terrain = Image.new("RGBA", size)
    scene = Image.new("RGBA", size)
    objects = sorted(area["objects"], key=lambda obj: (obj["y"], obj["x"]))
    object_index = 0
    drawn_tiles = 0
    for row in range(area["height"]):
        for col in range(area["width"]):
            tile = area["tiles"][row * area["width"] + col]
            if tile == 255 or not area["tile_properties"][tile][0] & 4:
                continue
            image, left, top = assets.frame(area["terrain_bundle"], tile)
            position = (col * TILE_SIZE + 12 + left, row * TILE_SIZE + 24 + top)
            terrain.alpha_composite(image, position)
            scene.alpha_composite(image, position)
            drawn_tiles += 1
        while object_index < len(objects) and objects[object_index]["y"] // TILE_SIZE <= row:
            draw_object(scene, assets, area, objects[object_index])
            object_index += 1
    # SpriteCatalog also draws remaining entities after its last terrain row.
    for obj in objects[object_index:]:
        draw_object(scene, assets, area, obj)
    prefix = "area-" + str(area["id"]).zfill(2)
    terrain.save(output / (prefix + "-terrain.png"))
    scene.save(output / (prefix + ".png"))
    area["image"] = prefix + ".png"
    area["terrain_image"] = prefix + "-terrain.png"
    area["drawn_tiles"] = drawn_tiles


def write_viewer(output, manifest):
    template = Path(__file__).with_name("map-viewer.html").read_text()
    payload = json.dumps(manifest, ensure_ascii=False).replace("<", "\\u003c")
    (output / "index.html").write_text(template.replace("__MAP_DATA__", payload))


def export(archive_path, output):
    output.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(archive_path) as archive:
        assets = GameAssets(archive)
        tables = read_tables(assets.read("43d"))
        definitions_reader = Reader(assets.read("457"))
        definitions_reader.u8()
        definitions = read_array(definitions_reader, "byte[]")
        if not definitions_reader.done():
            raise ValueError("Unconsumed data in scenery definitions 457")
        areas = [read_area(assets, tables, area_id, definitions)
                 for area_id in range(len(tables["areas"]) // 5)]
        for area in areas:
            render_area(assets, area, output)
        connections = []
        for index, record in enumerate(tables["connections"]):
            if len(record) != 10:
                raise ValueError("Unexpected connection record length")
            source, x1, y1, x2, y2, target, target_x, target_y, direction, flag = record
            if not 0 <= source < len(areas) or not 0 <= target < len(areas):
                raise ValueError("Connection references an invalid area")
            connections.append({"id": index, "source": source, "target": target,
                                "x1": x1, "y1": y1, "x2": x2, "y2": y2,
                                "target_x": target_x, "target_y": target_y,
                                "direction": direction, "flag": flag})
        manifest = {
            "title": "Stranded 2 world areas",
            "source_jar": archive_path.name,
            "source_sha256": hashlib.sha256(archive_path.read_bytes()).hexdigest(),
            "tile_size": TILE_SIZE,
            "periods": {"0": assets.english(571), "1": assets.english(335),
                        "2": assets.english(1071)},
            "rendering": "First animation frame, original terrain and placed scenery. "
                         "Story state, moving characters, lighting, and runtime changes require further recovery.",
            "areas": areas, "connections": connections,
            "conditional_connections": tables["conditional_connections"],
        }
    (output / "world.json").write_text(json.dumps(manifest, indent=2, ensure_ascii=False))
    write_viewer(output, manifest)
    named = sum(area["name"] is not None for area in areas)
    print(f"Exported {len(areas)} areas, {named} named, {len(connections)} connection records")
    print(output / "index.html")


def main():
    candidates = sorted((ROOT / "original").glob("*.jar")) + sorted(ROOT.glob("*.jar"))
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--jar", type=Path, default=candidates[0] if candidates else None)
    parser.add_argument("--output", type=Path,
                        default=ROOT / "decompiled" / "extracted" / "maps")
    args = parser.parse_args()
    if args.jar is None:
        parser.error("Provide the original game JAR with --jar")
    export(args.jar, args.output)


if __name__ == "__main__":
    main()
