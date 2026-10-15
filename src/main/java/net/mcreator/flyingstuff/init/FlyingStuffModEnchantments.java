package net.mcreator.flyingstuff.init;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.Enchantment;

public class FlyingStuffModEnchantments {
   public static final ResourceKey<Enchantment> LIGHTWEIGHT = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.parse("flying_stuff:lightweight"));

   public static Holder<Enchantment> lightweight(Provider provider) {
      return provider.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(LIGHTWEIGHT);
   }
}
