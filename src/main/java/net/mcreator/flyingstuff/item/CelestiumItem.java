package net.mcreator.flyingstuff.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public class CelestiumItem extends Item {
   public CelestiumItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.trimMaterial(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.TRIM_MATERIAL, net.minecraft.resources.Identifier.fromNamespaceAndPath("flying_stuff", "celestium"))).stacksTo(64).rarity(Rarity.COMMON));
   }
}
