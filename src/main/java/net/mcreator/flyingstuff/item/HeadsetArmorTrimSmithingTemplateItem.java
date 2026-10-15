package net.mcreator.flyingstuff.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class HeadsetArmorTrimSmithingTemplateItem extends Item {
   public HeadsetArmorTrimSmithingTemplateItem() {
      super(new Properties().stacksTo(64).rarity(Rarity.UNCOMMON));
   }

   public boolean hasCraftingRemainingItem() {
      return true;
   }

   public ItemStack getCraftingRemainingItem(ItemStack itemstack) {
      return new ItemStack(this);
   }

   public void appendHoverText(ItemStack itemstack, TooltipContext context, List<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, context, list, flag);
      list.add(Component.literal("Headset Armor Trim"));
   }
}
