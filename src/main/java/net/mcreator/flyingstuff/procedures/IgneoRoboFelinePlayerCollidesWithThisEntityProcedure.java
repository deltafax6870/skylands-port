package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.entity.IgneoRoboFelineEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class IgneoRoboFelinePlayerCollidesWithThisEntityProcedure {
   public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
      if (entity != null && sourceentity != null) {
         if (entity instanceof IgneoRoboFelineEntity) {
            ((IgneoRoboFelineEntity)entity).setAnimation("attack");
         }

         sourceentity.hurtOrSimulate(new DamageSource(world.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(DamageTypes.GENERIC)), 3.0F);
      }
   }
}
