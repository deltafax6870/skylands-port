package net.mcreator.flyingstuff.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class LightlyWeatheredCutCopperStairsGliderDesignItem extends Item {
   public LightlyWeatheredCutCopperStairsGliderDesignItem() {
      super(new Properties().stacksTo(64).rarity(Rarity.UNCOMMON));
   }

   public void appendHoverText(ItemStack itemstack, TooltipContext context, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, context, list, flag);
      list.add(Component.literal("Waxed Lightly Weathered Cut Copper Stairs Design by DeepCanionStudio"));
   }
}
