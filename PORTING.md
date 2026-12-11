# Minecraft 26.1.2 compatibility port

This is an unofficial port of Sky Lands / Flying Stuff. Original creator links and licensing are retained in LICENSE.md and licenses/.

## Build inputs

Use JDK 25 for Gradle and Minecraft. The asset-download helper also requires an installed JDK 21, discoverable through JAVA21_HOME. The project includes a Gradle 9.4.1 wrapper.

Provide the matching NeoForge dependency JARs in the ignored .local/dependencies-26.1.2 folder: GeckoLib 5.5.2, TerraBlender 26.1.2.0.3, Cloth Config 26.1.154 and Player Animation Library 1.2.8. Player Animation Library replaces the older playerAnimator integration.

Legacy spawn egg sprites are read from a locally supplied Minecraft resource JAR; see licenses/LEGACY-ASSET-INPUTS.md. Game resource inputs and test worlds are not tracked.

## Compatibility changes

- Rendering uses captured entity/block render state, current particle layers and item definitions.
- Recipes, loot tables, advancements, tags and biome environment attributes use current resource formats.
- Vegetation retains the former random-patch placement algorithm through a registered compatibility feature.
- Biome feature ordering follows current vanilla constraints without removing mod features.
- The custom biome source saves the compact original source rather than thousands of expanded climate entries. Climate mapping is reconstructed at startup to keep saved worlds within NBT accounting limits.
- Player data uses ValueInput/ValueOutput; container capabilities use the transaction API with a legacy menu bridge.

## Validation status

The full source build succeeds. A disposable dedicated server generated spawn chunks, initialized all five dimensions, located a floating village and successfully placed its templates. Repeated saved-world restarts pass. Isolated smoke checks confirm inventory behavior and registration of all 231 mod recipes and 256 mod loot tables. Structures were also visually confirmed in the development client. Client resource compatibility remains under review; the latest bucket-model and animation-format changes still need a fresh client reload. This remains an experimental port and is not installed on the live server.
