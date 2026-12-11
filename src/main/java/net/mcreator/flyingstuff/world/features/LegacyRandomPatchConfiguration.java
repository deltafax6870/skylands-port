package net.mcreator.flyingstuff.world.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Retains the former patch parameters and defaults for existing mod vegetation. */
public record LegacyRandomPatchConfiguration(int tries, int xzSpread, int ySpread, Holder<PlacedFeature> feature) implements FeatureConfiguration {
    public static final Codec<LegacyRandomPatchConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("tries", 128).forGetter(LegacyRandomPatchConfiguration::tries),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("xz_spread", 7).forGetter(LegacyRandomPatchConfiguration::xzSpread),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("y_spread", 3).forGetter(LegacyRandomPatchConfiguration::ySpread),
            PlacedFeature.CODEC.fieldOf("feature").forGetter(LegacyRandomPatchConfiguration::feature)
    ).apply(instance, LegacyRandomPatchConfiguration::new));
}
