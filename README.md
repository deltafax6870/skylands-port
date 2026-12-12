# Sky Lands — NeoForge 1.21.1 port

[**Optimization report, benchmark data, and plots**](optimization.md) · [Reproduction and contribution guide](CONTRIBUTING.md)

Unofficial compatibility work on [Sky Lands by DeepCanionStudio](https://github.com/DeepCanionStudio/SkyLandsForge).
See [LICENSE.md](LICENSE.md) for original creator links and the upstream license discrepancy.
See [TESTING.md](TESTING.md) for the Crystal Launcher verification results.

## First worldgen repair

The supplied port contains 323 NBT templates under `data/flying_stuff/structures/`.
Minecraft 1.21.1 loads templates from `data/flying_stuff/structure/`.
The custom feature calls `StructureTemplateManager.getOrCreate`; a missing resource can therefore become an empty template.
The first candidate corrects these paths and two unambiguous template-pool spelling errors.
It also migrates all 100 biome modifiers from `forge/biome_modifier` to `neoforge/biome_modifier`
and updates their `forge:add_features` / `forge:add_spawns` serializers to the NeoForge equivalents.
All 973 compiled classes and all NBT payloads are preserved.
An absolute workstation texture path in an exported material is replaced with the mod texture resource ID.

Build the candidate from the supplied port, using Python 3:

```sh
python3 scripts/repair_worldgen.py \
  .local/originals/flying_stuff-0.6.1-port-1.21.1.jar \
  build/libs/flying_stuff-0.6.1-port-1.21.1-worldgen1.jar
```

The script pins the inspected input by SHA-256, verifies the output, and reports unresolved pool references.
It does not rebuild Java classes. Recovered Java source is in `src/main/java`; its separate Gradle build also passes after repairing decompiler type information and unreachable switch statements. The source-built artifact is named `flying_stuff-0.6.1-port-1.21.1-source-worldgen1.jar`. Both artifacts still need in-game verification.
Copy TerraBlender, GeckoLib, Cloth Config and Player Animator jars matching NeoForge 1.21.1 into `.local/dependencies/` before compiling that source with Java 21 and `bash gradlew build`.

## Remaining work

- Extend in-game testing to the other structure types and newly generated chunks across more seeds.
- Two pool references target NBT absent from both supplied jars: `gsi_big/chunk3` and `isle_tower_dungeon_3`. No substitute content has been invented.
- Audit other legacy data folders and JSON schemas: recipes, loot tables, advancements, and tags.
- Compare source-built runtime behavior with the candidate that preserves the supplied compiled classes.

## In-game verification

Use the same dependency jars as the supplied port and replace its jar with the candidate; keep one Sky Lands jar installed.
In a fresh test world with structures enabled:

1. Run `/place template flying_stuff:isle_small_0` to verify an NBT template loads.
2. Run `/place structure flying_stuff:great_sky_island` in its matching biome.
3. Locate a Sky Lands biome, generate new chunks, and inspect natural island/dungeon generation.
4. Review the game log for missing templates, registry errors, and biome-modifier failures.

A packaging check cannot prove natural generation or client behavior. Existing generated chunks will not automatically gain structures.

## Provenance

Original inputs, reference source, raw decompilation, dependency jars, and logs live in ignored `.local/`.
The attached handoff was reference material, not an instruction to begin a later Minecraft version.
Only 1.21.1 work is active.
