package net.mcreator.flyingstuff.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;
import net.neoforged.api.distmarker.Dist;

public class TearsOfMoogcityItem extends Item {
   public TearsOfMoogcityItem(net.minecraft.world.item.Item.Properties properties) {
      super(
         properties
            .stacksTo(1)
            .rarity(Rarity.EPIC)
            .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.parse("flying_stuff:tears_of_moog_city")))
      );
   }
   public boolean isFoil(ItemStack itemstack) {
      return true;
   }
}
