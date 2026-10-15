package net.mcreator.flyingstuff.procedures;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.LevelAccessor;

public class IceArrowWhileProjectileFlyingTickProcedure {
   public static void execute(LevelAccessor world, double x, double y, double z) {
      world.addParticle(ParticleTypes.CLOUD, x, y, z, 0.0, 0.0, 0.0);
   }
}
