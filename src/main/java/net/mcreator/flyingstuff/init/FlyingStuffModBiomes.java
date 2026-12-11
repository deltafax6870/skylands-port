package net.mcreator.flyingstuff.init;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Direct;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.FeatureSorter;
import net.minecraft.world.level.biome.MultiNoiseBiomeSource;
import net.minecraft.world.level.biome.Climate.Parameter;
import net.minecraft.world.level.biome.Climate.ParameterList;
import net.minecraft.world.level.biome.Climate.ParameterPoint;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.SurfaceRules.RuleSource;
import net.minecraft.world.level.levelgen.SurfaceRules.SequenceRuleSource;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;

@EventBusSubscriber
public class FlyingStuffModBiomes {
   @SubscribeEvent
   public static void onServerAboutToStart(ServerAboutToStartEvent event) {
      MinecraftServer server = event.getServer();
      Registry<DimensionType> dimensionTypeRegistry = server.registryAccess().lookupOrThrow(Registries.DIMENSION_TYPE);
      Registry<LevelStem> levelStemTypeRegistry = server.registryAccess().lookupOrThrow(Registries.LEVEL_STEM);
      Registry<Biome> biomeRegistry = server.registryAccess().lookupOrThrow(Registries.BIOME);

      for (LevelStem levelStem : levelStemTypeRegistry.stream().toList()) {
         DimensionType dimensionType = (DimensionType)levelStem.type().value();
         if (dimensionType == dimensionTypeRegistry.getOrThrow(BuiltinDimensionTypes.OVERWORLD).value()) {
            ChunkGenerator chunkGenerator = levelStem.generator();
            net.minecraft.world.level.biome.BiomeSource originalSource = chunkGenerator.getBiomeSource();
            if (originalSource instanceof net.mcreator.flyingstuff.world.biome.SkylandsBiomeSource skylands) {
               originalSource = skylands.original();
            }
            if (originalSource instanceof MultiNoiseBiomeSource noiseSource) {
               List<Pair<ParameterPoint, Holder<Biome>>> parameters = new ArrayList<>(noiseSource.parameters().values());
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-0.9F, 0.9F),
                        Parameter.span(0.1F, 1.0034F),
                        Parameter.span(-0.3724F, 0.5057F),
                        Parameter.point(0.0F),
                        Parameter.span(0.5F, 1.0F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "flying_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-0.9F, 0.9F),
                        Parameter.span(0.1F, 1.0034F),
                        Parameter.span(-0.3724F, 0.5057F),
                        Parameter.point(1.0F),
                        Parameter.span(0.5F, 1.0F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "flying_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-0.7F, 0.9F),
                        Parameter.span(0.4535F, 1.0021F),
                        Parameter.span(-0.9F, 0.2921F),
                        Parameter.point(0.0F),
                        Parameter.span(-0.1F, 0.5F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "glaciated_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-0.7F, 0.9F),
                        Parameter.span(0.4535F, 1.0021F),
                        Parameter.span(-0.9F, 0.2921F),
                        Parameter.point(1.0F),
                        Parameter.span(-0.1F, 0.5F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "glaciated_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-1.0F, 0.2F),
                        Parameter.span(-0.5F, 1.0F),
                        Parameter.span(-1.0F, 0.2F),
                        Parameter.point(0.0F),
                        Parameter.span(-1.0F, -0.55F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "lavic_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-1.0F, 0.2F),
                        Parameter.span(-0.5F, 1.0F),
                        Parameter.span(-1.0F, 0.2F),
                        Parameter.point(1.0F),
                        Parameter.span(-1.0F, -0.55F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "lavic_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0F, 0.3F),
                        Parameter.span(-0.2F, 0.4F),
                        Parameter.span(-0.55F, 1.0F),
                        Parameter.point(0.0F),
                        Parameter.span(-0.45F, 0.0F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "arid_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0F, 0.3F),
                        Parameter.span(-0.2F, 0.4F),
                        Parameter.span(-0.55F, 1.0F),
                        Parameter.point(1.0F),
                        Parameter.span(-0.45F, 0.0F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "arid_floating_islands"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.point(0.0F),
                        Parameter.span(0.0F, 1.0E-4F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_cherry_grove"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.point(1.0F),
                        Parameter.span(0.0F, 1.0E-4F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_cherry_grove"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.point(0.0F),
                        Parameter.span(0.0F, 1.0E-4F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_swamp"))
                     )
                  )
               );
               addParameterPoint(
                  parameters,
                  new Pair(
                     new ParameterPoint(
                        Parameter.span(0.0F, 1.0E-4F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.span(-1.0E-4F, 0.0F),
                        Parameter.point(1.0F),
                        Parameter.span(0.0F, 1.0E-4F),
                        0L
                     ),
                     biomeRegistry.getOrThrow(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_swamp"))
                     )
                  )
               );
               chunkGenerator.biomeSource = new net.mcreator.flyingstuff.world.biome.SkylandsBiomeSource(originalSource, MultiNoiseBiomeSource.createFromList(new ParameterList(parameters)));
               chunkGenerator.featuresPerStep = Suppliers.memoize(
                  () -> FeatureSorter.buildFeaturesPerStep(
                        List.copyOf(chunkGenerator.biomeSource.possibleBiomes()),
                        biome -> ((BiomeGenerationSettings)chunkGenerator.generationSettingsGetter.apply(biome)).features(),
                        true
                     )
               );
            }

            if (chunkGenerator instanceof NoiseBasedChunkGenerator) {
               NoiseBasedChunkGenerator noiseGenerator = (NoiseBasedChunkGenerator)chunkGenerator;
               NoiseGeneratorSettings noiseGeneratorSettings = (NoiseGeneratorSettings)noiseGenerator.settings.value();
               if (noiseGeneratorSettings.surfaceRule() instanceof SequenceRuleSource sequenceRuleSource) {
                  List<RuleSource> surfaceRules = new ArrayList<>(sequenceRuleSource.sequence());
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "flying_islands")),
                        Blocks.TUFF.defaultBlockState(),
                        Blocks.TUFF.defaultBlockState(),
                        Blocks.STONE.defaultBlockState()
                     )
                  );
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "glaciated_floating_islands")),
                        Blocks.DIORITE.defaultBlockState(),
                        Blocks.DIORITE.defaultBlockState(),
                        Blocks.DIORITE.defaultBlockState()
                     )
                  );
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "lavic_floating_islands")),
                        Blocks.MUD.defaultBlockState(),
                        Blocks.BLACKSTONE.defaultBlockState(),
                        Blocks.BLACKSTONE.defaultBlockState()
                     )
                  );
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "arid_floating_islands")),
                        Blocks.SAND.defaultBlockState(),
                        Blocks.SANDSTONE.defaultBlockState(),
                        Blocks.SAND.defaultBlockState()
                     )
                  );
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_cherry_grove")),
                        Blocks.TUFF.defaultBlockState(),
                        Blocks.TUFF.defaultBlockState(),
                        Blocks.TUFF.defaultBlockState()
                     )
                  );
                  addSurfaceRule(
                     surfaceRules,
                     1,
                     preliminarySurfaceRule(
                        ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("flying_stuff", "floating_swamp")),
                        Blocks.GRASS_BLOCK.defaultBlockState(),
                        Blocks.DIRT.defaultBlockState(),
                        Blocks.DIRT.defaultBlockState()
                     )
                  );
                  NoiseGeneratorSettings moddedNoiseGeneratorSettings = new NoiseGeneratorSettings(
                     noiseGeneratorSettings.noiseSettings(),
                     noiseGeneratorSettings.defaultBlock(),
                     noiseGeneratorSettings.defaultFluid(),
                     noiseGeneratorSettings.noiseRouter(),
                     SurfaceRules.sequence(surfaceRules.toArray(RuleSource[]::new)),
                     noiseGeneratorSettings.spawnTarget(),
                     noiseGeneratorSettings.seaLevel(),
                     noiseGeneratorSettings.disableMobGeneration(),
                     noiseGeneratorSettings.aquifersEnabled(),
                     noiseGeneratorSettings.oreVeinsEnabled(),
                     noiseGeneratorSettings.useLegacyRandomSource()
                  );
                  noiseGenerator.settings = net.minecraft.core.Holder.direct(moddedNoiseGeneratorSettings);
               }
            }
         }
      }
   }

   private static RuleSource preliminarySurfaceRule(
      ResourceKey<Biome> biomeKey, BlockState groundBlock, BlockState undergroundBlock, BlockState underwaterBlock
   ) {
      return SurfaceRules.ifTrue(
         SurfaceRules.isBiome(new ResourceKey[]{biomeKey}),
         SurfaceRules.ifTrue(
            SurfaceRules.abovePreliminarySurface(),
            SurfaceRules.sequence(
               new RuleSource[]{
                  SurfaceRules.ifTrue(
                     SurfaceRules.stoneDepthCheck(0, false, 0, CaveSurface.FLOOR),
                     SurfaceRules.sequence(
                        new RuleSource[]{
                           SurfaceRules.ifTrue(SurfaceRules.waterBlockCheck(-1, 0), SurfaceRules.state(groundBlock)), SurfaceRules.state(underwaterBlock)
                        }
                     )
                  ),
                  SurfaceRules.ifTrue(SurfaceRules.stoneDepthCheck(0, true, 0, CaveSurface.FLOOR), SurfaceRules.state(undergroundBlock))
               }
            )
         )
      );
   }

   private static void addParameterPoint(List<Pair<ParameterPoint, Holder<Biome>>> parameters, Pair<ParameterPoint, Holder<Biome>> point) {
      if (!parameters.contains(point)) {
         parameters.add(point);
      }
   }

   private static void addSurfaceRule(List<RuleSource> surfaceRules, int index, RuleSource rule) {
      if (!surfaceRules.contains(rule)) {
         surfaceRules.add(index, rule);
      }
   }
}
