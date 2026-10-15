package net.mcreator.flyingstuff.potion;

import net.mcreator.flyingstuff.procedures.FrozenOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class FrozenMobEffect extends MobEffect {
   public FrozenMobEffect() {
      super(MobEffectCategory.HARMFUL, -6684673);
   }

   public boolean applyEffectTick(LivingEntity entity, int amplifier) {
      FrozenOnEffectActiveTickProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
      return true;
   }

   public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
      return true;
   }
}
