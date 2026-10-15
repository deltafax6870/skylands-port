package net.mcreator.flyingstuff.procedures;

import net.mcreator.flyingstuff.init.FlyingStuffModMobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class WarmthPotionPlayerFinishesUsingItemProcedure {
   public static void execute(Entity entity) {
      if (entity != null && entity instanceof LivingEntity _entity && !_entity.level().isClientSide()) {
         _entity.addEffect(new MobEffectInstance(FlyingStuffModMobEffects.WARMTH, 1000, 1));
      }
   }
}
