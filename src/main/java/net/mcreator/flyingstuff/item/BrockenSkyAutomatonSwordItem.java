package net.mcreator.flyingstuff.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public class BrockenSkyAutomatonSwordItem extends Item {
   public BrockenSkyAutomatonSwordItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.stacksTo(1).rarity(Rarity.UNCOMMON));
   }
}
