package net.mcreator.flyingstuff.item;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;

public class GliderItem extends Item {
   public GliderItem(net.minecraft.world.item.Item.Properties properties) {
      super(properties.stacksTo(1).rarity(Rarity.UNCOMMON));
   }

   public int getUseDuration(ItemStack itemstack, net.minecraft.world.entity.LivingEntity user) {
      return 5000;
   }

   public void appendHoverText(ItemStack itemstack, TooltipContext context, net.minecraft.world.item.component.TooltipDisplay display, java.util.function.Consumer<Component> list, TooltipFlag flag) {
      super.appendHoverText(itemstack, context, display, list, flag);
   }
}
