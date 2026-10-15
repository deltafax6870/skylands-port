package net.mcreator.flyingstuff.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item.Properties;

public class UndergroundMusicDiskItem extends Item {
   public UndergroundMusicDiskItem() {
      super(
         new Properties()
            .stacksTo(1)
            .rarity(Rarity.UNCOMMON)
            .jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.parse("flying_stuff:underground_music_disk")))
      );
   }
}
