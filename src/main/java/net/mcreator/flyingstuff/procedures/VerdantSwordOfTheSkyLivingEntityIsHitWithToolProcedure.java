package net.mcreator.flyingstuff.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class VerdantSwordOfTheSkyLivingEntityIsHitWithToolProcedure {
   public static void execute(Entity entity) {
      if (entity != null && entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
         _entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 200, 2));
      }
   }
}
