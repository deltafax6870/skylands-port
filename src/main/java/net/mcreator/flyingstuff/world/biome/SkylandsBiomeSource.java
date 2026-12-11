package net.mcreator.flyingstuff.world.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Persist the compact base source; the expanded climate mapping is reconstructed at startup. */
public final class SkylandsBiomeSource extends BiomeSource {
    public static final MapCodec<SkylandsBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BiomeSource.CODEC.fieldOf("base").forGetter(SkylandsBiomeSource::original)
    ).apply(instance, base -> new SkylandsBiomeSource(base, base)));
    public static final DeferredRegister<MapCodec<? extends BiomeSource>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, "flying_stuff");
    static { REGISTRY.register("skylands", () -> CODEC); }

    private final BiomeSource original;
    private final BiomeSource expanded;

    public SkylandsBiomeSource(BiomeSource original, BiomeSource expanded) {
        this.original = original;
        this.expanded = expanded;
    }

    public BiomeSource original() { return original; }

    @Override
    protected MapCodec<? extends BiomeSource> codec() { return CODEC; }

    @Override
    protected Stream<Holder<Biome>> collectPossibleBiomes() { return expanded.possibleBiomes().stream(); }

    @Override
    public Holder<Biome> getNoiseBiome(int quartX, int quartY, int quartZ, Climate.Sampler sampler) {
        return expanded.getNoiseBiome(quartX, quartY, quartZ, sampler);
    }
}
