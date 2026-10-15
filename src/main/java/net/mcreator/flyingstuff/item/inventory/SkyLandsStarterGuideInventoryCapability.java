package net.mcreator.flyingstuff.item.inventory;

import javax.annotation.Nonnull;
import net.mcreator.flyingstuff.client.gui.St0Screen;
import net.mcreator.flyingstuff.init.FlyingStuffModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

@EventBusSubscriber({Dist.CLIENT})
public class SkyLandsStarterGuideInventoryCapability {
   @SubscribeEvent
   @OnlyIn(Dist.CLIENT)
   public static void onItemDropped(ItemTossEvent event) {
      if (event.getEntity().getItem().getItem() == FlyingStuffModItems.SKY_LANDS_STARTER_GUIDE.get() && Minecraft.getInstance().screen instanceof St0Screen) {
         Minecraft.getInstance().player.closeContainer();
      }
   }

   public static ItemStackHandler createItemHandler() {
      return new ItemStackHandler(0) {
         public int getSlotLimit(int slot) {
            return 52;
         }

         public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
            return stack.getItem() != FlyingStuffModItems.SKY_LANDS_STARTER_GUIDE.get();
         }

         public void setSize(int size) {
         }
      };
   }
}
