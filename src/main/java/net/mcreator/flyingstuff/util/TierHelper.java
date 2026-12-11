package net.mcreator.flyingstuff.util;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public class TierHelper {
   public static int getLevel(ToolMaterial tier) {
      TagKey<Block> tag = tier.incorrectBlocksForDrops();
      if (tag.equals(BlockTags.INCORRECT_FOR_NETHERITE_TOOL)) {
         return 4;
      } else if (tag.equals(BlockTags.INCORRECT_FOR_DIAMOND_TOOL)) {
         return 3;
      } else if (tag.equals(BlockTags.INCORRECT_FOR_IRON_TOOL)) {
         return 2;
      } else {
         return tag.equals(BlockTags.INCORRECT_FOR_STONE_TOOL) ? 1 : 0;
      }
   }
}
