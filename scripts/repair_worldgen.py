#!/usr/bin/env python3
"""Apply the reviewed worldgen resource repair to the supplied 1.21.1 port."""

import argparse
import hashlib
import json
from pathlib import Path
import re
import zipfile

EXPECTED_SHA256 = "a9f5c3ce4e8ed2e30a3c715e2f29026be130ebc478cc7651088a81e5d2556358"
VERSION = "0.6.1-port-1.21.1-worldgen1"
POOL_TYPOS = {
    "flying_stuff:golden_village/road_curved": "flying_stuff:golden_village/road_curve",
    "flying_stuff:glaciated_arcipelago/empty": "flying_stuff:glaciated_archipelago/empty",
}
KNOWN_MISSING = {"flying_stuff:gsi_big/chunk3", "flying_stuff:isle_tower_dungeon_3"}


def locations(value):
    if isinstance(value, dict):
        if isinstance(value.get("location"), str):
            yield value["location"]
        for child in value.values():
            yield from locations(child)
    elif isinstance(value, list):
        for child in value:
            yield from locations(child)


def validate(entries):
    templates = {n for n in entries if n.startswith("data/flying_stuff/structure/") and n.endswith(".nbt")}
    if len(templates) != 323:
        raise ValueError(f"Expected 323 templates, found {len(templates)}")
    if any(n.startswith("data/flying_stuff/structures/") for n in entries):
        raise ValueError("Legacy structures directory remains")
    modifiers = {n: data for n, data in entries.items() if n.startswith("data/flying_stuff/neoforge/biome_modifier/")}
    if len(modifiers) != 100:
        raise ValueError(f"Expected 100 NeoForge biome modifiers, found {len(modifiers)}")
    for name, data in modifiers.items():
        modifier = json.loads(data)
        if modifier["type"] not in {"neoforge:add_features", "neoforge:add_spawns"}:
            raise ValueError(f"Unexpected biome modifier type: {name}")
        features = modifier.get("features", [])
        if isinstance(features, str):
            features = [features]
        for feature in features:
            if feature.startswith("flying_stuff:"):
                path = feature.split(":", 1)[1]
                if f"data/flying_stuff/worldgen/placed_feature/{path}.json" not in entries:
                    raise ValueError(f"Missing placed feature: {feature}")
    if any(n.startswith("data/flying_stuff/forge/biome_modifier/") for n in entries):
        raise ValueError("Legacy biome modifier directory remains")
    references = set()
    for name, data in entries.items():
        if name.startswith("data/flying_stuff/worldgen/template_pool/") and name.endswith(".json"):
            references.update(locations(json.loads(data)))
    missing = set()
    for location in references:
        if location.startswith("flying_stuff:"):
            path = location.split(":", 1)[1]
            if f"data/flying_stuff/structure/{path}.nbt" not in entries:
                missing.add(location)
    if missing != KNOWN_MISSING:
        raise ValueError(f"Unexpected missing template set: {sorted(missing)}")
    return len(templates), len(references), sorted(missing)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("input", type=Path)
    parser.add_argument("output", type=Path)
    args = parser.parse_args()
    if args.input.resolve() == args.output.resolve():
        parser.error("Output must differ from input")
    if hashlib.sha256(args.input.read_bytes()).hexdigest() != EXPECTED_SHA256:
        parser.error("Input does not match the inspected 1.21.1 port; refusing an unreviewed jar")
    entries = {}
    with zipfile.ZipFile(args.input) as original:
        original_classes = {n: original.read(n) for n in original.namelist() if n.endswith(".class")}
        for entry in original.infolist():
            if entry.is_dir():
                continue
            name = entry.filename
            parts = name.split("/")
            if len(parts) > 3 and parts[0] == "data" and parts[2] == "structures":
                parts[2] = "structure"
                name = "/".join(parts)
            data = original.read(entry)
            if name.endswith(".mtl"):
                # Exported materials must not retain an author's workstation path.
                data = re.sub(rb"(?m)^map_d [A-Za-z]:[^\r\n]*roundaboutcloud\.png", b"map_d flying_stuff:block/roundaboutcloud", data)
            if "/forge/biome_modifier/" in name:
                name = name.replace("/forge/biome_modifier/", "/neoforge/biome_modifier/")
                data = data.replace(b'"forge:add_features"', b'"neoforge:add_features"')
                data = data.replace(b'"forge:add_spawns"', b'"neoforge:add_spawns"')
            if "/worldgen/template_pool/" in name and name.endswith(".json"):
                for old, new in POOL_TYPOS.items():
                    data = data.replace(('"' + old + '"').encode(), ('"' + new + '"').encode())
            if name == "META-INF/neoforge.mods.toml":
                data = data.replace(b'version="0.6.1-port-1.21.1"', f'version="{VERSION}"'.encode())
            if name in entries:
                raise ValueError(f"Duplicate output entry: {name}")
            entries[name] = data
        for name, data in original_classes.items():
            if entries[name] != data:
                raise ValueError(f"Class unexpectedly changed: {name}")
    root = Path(__file__).resolve().parents[1]
    entries["LICENSE.md"] = (root / "LICENSE.md").read_bytes()
    for file in (root / "licenses").glob("*.txt"):
        entries[f"licenses/{file.name}"] = file.read_bytes()
    count, references, missing = validate(entries)
    args.output.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(args.output, "w", compression=zipfile.ZIP_DEFLATED) as output:
        for name, data in sorted(entries.items()):
            info = zipfile.ZipInfo(name, date_time=(2026, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            info.external_attr = 0o100644 << 16
            output.writestr(info, data)
    with zipfile.ZipFile(args.output) as output:
        validate({n: output.read(n) for n in output.namelist()})
        assert all(output.read(n) == data for n, data in original_classes.items())
    print(f"Validated {count} templates, 100 biome modifiers, {references} distinct pool references, and {len(original_classes)} unchanged classes.")
    print(f"Known absent upstream templates: {', '.join(missing)}")
    print(f"SHA-256: {hashlib.sha256(args.output.read_bytes()).hexdigest()}")
    print("Candidate built; in-game generation testing is still required.")


if __name__ == "__main__":
    main()
