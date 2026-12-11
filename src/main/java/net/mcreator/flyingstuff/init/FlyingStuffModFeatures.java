package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.world.features.LAUNCHER01FeatureFeature;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FlyingStuffModFeatures {
   public static final DeferredRegister<Feature<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.FEATURE, "flying_stuff");
   public static final DeferredHolder<Feature<?>, Feature<?>> LAUNCHER_01_FEATURE = REGISTRY.register("launcher_01_feature", LAUNCHER01FeatureFeature::new);
   public static final DeferredHolder<Feature<?>, Feature<?>> LEGACY_RANDOM_PATCH = REGISTRY.register(
      "legacy_random_patch", net.mcreator.flyingstuff.world.features.LegacyRandomPatchFeature::new);
}
