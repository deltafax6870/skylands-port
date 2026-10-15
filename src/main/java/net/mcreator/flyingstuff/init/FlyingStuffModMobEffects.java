package net.mcreator.flyingstuff.init;

import net.mcreator.flyingstuff.potion.FrozenMobEffect;
import net.mcreator.flyingstuff.potion.HiddenMobEffect;
import net.mcreator.flyingstuff.potion.WarmthMobEffect;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FlyingStuffModMobEffects {
   public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, "flying_stuff");
   public static final DeferredHolder<MobEffect, MobEffect> HIDDEN = REGISTRY.register("hidden", () -> new HiddenMobEffect());
   public static final DeferredHolder<MobEffect, MobEffect> FROZEN = REGISTRY.register("frozen", () -> new FrozenMobEffect());
   public static final DeferredHolder<MobEffect, MobEffect> WARMTH = REGISTRY.register("warmth", () -> new WarmthMobEffect());
}
