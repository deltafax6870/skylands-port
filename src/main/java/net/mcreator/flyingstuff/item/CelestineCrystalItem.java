package net.mcreator.flyingstuff.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public class CelestineCrystalItem extends Item {
   public CelestineCrystalItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.stacksTo(64).rarity(Rarity.UNCOMMON));
   }
}
