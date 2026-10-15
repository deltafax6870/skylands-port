# In-game verification — NeoForge 1.21.1

Tested the resource-repaired `0.6.1-port-1.21.1-worldgen1` jar in a separate Crystal Launcher profile with NeoForge 21.1.259, TerraBlender 4.1.0.8, Cloth Config 15.0.140, GeckoLib 4.9.3, and Player Animator 2.0.4. The profile contained only these five jars and began with no saved worlds.

Created a fresh Creative world with structures enabled and seed `94751121`. This test did not use an existing save or the separate jar rebuilt from decompiled Java.

## Passed

- The game reached the main menu and loaded the fresh world.
- `/place template flying_stuff:isle_small_0` returned a successful template-load message. This verifies that a supplied NBT template is accessible in-game.
- `/locate structure flying_stuff:floating_village` found a start near `(512, -688)`.
- Teleporting to that location in Spectator mode showed a generated floating village with substantial buildings and details. No placement command was used at this location. The debug screen reported the `flying_stuff:flying_islands` biome.
- `/locate structure flying_stuff:great_sky_island` also found a nearby start near `(400, -672)`.

## Remaining issues

- This verifies one naturally generated village and one directly loaded template. It does not prove that every Sky Lands structure, feature, biome, or loot table works.
- The log reported nine `Detected setBlock in a far chunk` errors while generating placed feature `flying_stuff:fim_3`. This feature still needs a chunk-safe worldgen review.
- The resource loader reported several missing models and textures, plus three asset paths containing uppercase characters. These are separate rendering fixes.
- Two template-pool references still point to NBT absent from the supplied jar: `gsi_big/chunk3` and `isle_tower_dungeon_3`.

Screenshots, game logs, the test save, launcher profile data, and account information stay local and are excluded from Git.
