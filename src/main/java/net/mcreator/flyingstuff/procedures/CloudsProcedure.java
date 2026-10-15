package net.mcreator.flyingstuff.procedures;

import javax.annotation.Nullable;
import net.mcreator.flyingstuff.init.FlyingStuffModParticleTypes;
import net.mcreator.flyingstuff.network.FlyingStuffModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.PlayerTickEvent.Post;

@EventBusSubscriber
public class CloudsProcedure {
   @SubscribeEvent
   public static void onPlayerTick(Post event) {
      SimplexNoise noise = new SimplexNoise(event.getEntity().level().getRandom());
      execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), noise);
   }

   public static void execute(LevelAccessor world, double x, double y, double z, SimplexNoise noise) {
      execute(null, world, x, y, z, noise);
   }

   private static boolean is_in_biome(double x_new, double z_new, double y, LevelAccessor world) {
      return world.getBiome(BlockPos.containing(x_new, y, z_new)).is(ResourceLocation.parse("flying_stuff:flying_islands"))
         || world.getBiome(BlockPos.containing(x_new, y, z_new)).is(ResourceLocation.parse("flying_stuff:glaciated_floating_islands"))
         || world.getBiome(BlockPos.containing(x_new, y, z_new)).is(ResourceLocation.parse("flying_stuff:lavic_floating_islands"))
         || world.getBiome(BlockPos.containing(x_new, y, z_new)).is(ResourceLocation.parse("flying_stuff:arid_floating_islands"));
   }

   private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, SimplexNoise noise) {
      double x_new = 0.0;
      double z_new = 0.0;
      RandomSource rand = world.getRandom();
      if (world.isClientSide() && FlyingStuffModVariables.CloudActive) {
         x_new = x
            + Mth.nextDouble(
               rand,
               (double)((float)(-FlyingStuffModVariables.CloudDist.getValue()) * 0.75F),
               (double)((float)FlyingStuffModVariables.CloudDist.getValue().intValue() * 0.75F)
            );
         z_new = z
            + Mth.nextDouble(
               rand,
               (double)((float)(-FlyingStuffModVariables.CloudDist.getValue()) * 0.75F),
               (double)((float)FlyingStuffModVariables.CloudDist.getValue().intValue() * 0.75F)
            );
         if (is_in_biome(x_new, z_new, y, world)) {
            for (int i = 0; i < 19; i++) {
               double x_newest = x_new + Mth.nextDouble(rand, -35.0, 35.0);
               double z_newest = z_new + Mth.nextDouble(rand, -22.0, 22.0);
               world.addParticle(
                  (SimpleParticleType)FlyingStuffModParticleTypes.CLOUD_BARRIER_3.get(),
                  x_newest,
                  320.0 + noise.getValue(x_newest / 12000.0, z_newest / 16000.0) * 340.0,
                  z_newest,
                  0.1,
                  0.0,
                  0.06
               );
            }
         }

         if (FlyingStuffModVariables.CloudActiveOutside.getValue()
            && (world instanceof Level _lvl ? _lvl.dimension() : (world instanceof WorldGenLevel _wgl ? _wgl.getLevel().dimension() : Level.OVERWORLD))
               == ResourceKey.create(Registries.DIMENSION, ResourceLocation.parse("minecraft:overworld"))) {
            if ((double)Mth.nextFloat(rand, 0.0F, 1.0F) < 0.65) {
               return;
            }

            x_new = x
               + Mth.nextDouble(rand, (double)(-FlyingStuffModVariables.CloudDist.getValue()), (double)FlyingStuffModVariables.CloudDist.getValue().intValue());
            z_new = z
               + Mth.nextDouble(rand, (double)(-FlyingStuffModVariables.CloudDist.getValue()), (double)FlyingStuffModVariables.CloudDist.getValue().intValue());

            for (int i = 0; i < 20; i++) {
               double x_newest = x_new + Mth.nextDouble(rand, -32.0, 32.0);
               double z_newest = z_new + Mth.nextDouble(rand, -20.0, 20.0);
               world.addParticle(
                  (SimpleParticleType)FlyingStuffModParticleTypes.CLOUD_BARRIER_3.get(),
                  x_newest,
                  310.0 + noise.getValue(x_newest / 11000.0, z_newest / 16000.0) * 120.0,
                  z_newest,
                  0.1,
                  0.0,
                  0.06
               );
            }
         }
      }
   }
}
