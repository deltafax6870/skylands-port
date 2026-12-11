package net.mcreator.flyingstuff.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public class Goldenlevel1KeyItem extends Item {
   public Goldenlevel1KeyItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.stacksTo(64).rarity(Rarity.COMMON));
   }
}
