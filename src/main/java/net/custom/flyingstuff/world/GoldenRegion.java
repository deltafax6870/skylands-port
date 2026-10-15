package net.custom.flyingstuff.world;

import com.mojang.datafixers.util.Pair;
import java.util.function.Consumer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Climate.ParameterPoint;
import terrablender.api.Region;
import terrablender.api.RegionType;

public class GoldenRegion extends Region {
   public GoldenRegion(ResourceLocation name, int weight) {
      super(name, RegionType.OVERWORLD, weight);
   }

   public void addBiomes(Registry<Biome> registry, Consumer<Pair<ParameterPoint, ResourceKey<Biome>>> mapper) {
      this.addModifiedVanillaOverworldBiomes(
         mapper,
         builder -> {
            builder.replaceBiome(Biomes.PLAINS, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "flying_islands")));
            builder.replaceBiome(Biomes.FOREST, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "flying_islands")));
            builder.replaceBiome(
               Biomes.BIRCH_FOREST, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "flying_islands"))
            );
            builder.replaceBiome(
               Biomes.SNOWY_PLAINS, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "glaciated_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.GROVE, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "glaciated_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.ERODED_BADLANDS, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "lavic_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.SAVANNA_PLATEAU, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "lavic_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.DESERT, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "arid_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.JUNGLE, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "arid_floating_islands"))
            );
            builder.replaceBiome(
               Biomes.CHERRY_GROVE, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "floating_cherry_grove"))
            );
            builder.replaceBiome(
               Biomes.MEADOW, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "floating_cherry_grove"))
            );
            builder.replaceBiome(Biomes.SWAMP, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "floating_swamp")));
            builder.replaceBiome(
               Biomes.MANGROVE_SWAMP, ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath("flying_stuff", "floating_swamp"))
            );
         }
      );
   }
}
