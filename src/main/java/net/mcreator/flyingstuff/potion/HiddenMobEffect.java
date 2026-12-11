package net.mcreator.flyingstuff.potion;

import net.mcreator.flyingstuff.procedures.HiddenEffectExpiresProcedure;
import net.mcreator.flyingstuff.procedures.HiddenOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity.RemovalReason;

public class HiddenMobEffect extends MobEffect {
   public HiddenMobEffect() {
      super(MobEffectCategory.BENEFICIAL, -1);
   }

   public boolean applyEffectTick(net.minecraft.server.level.ServerLevel level, LivingEntity entity, int amplifier) {
      HiddenOnEffectActiveTickProcedure.execute(entity);
      return true;
   }

   public void onMobRemoved(net.minecraft.server.level.ServerLevel level, LivingEntity entity, int amplifier, RemovalReason reason) {
      super.onMobRemoved(level, entity, amplifier, reason);
      HiddenEffectExpiresProcedure.execute(entity);
   }

   public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
      return true;
   }
}
