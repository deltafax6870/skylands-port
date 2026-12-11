package net.mcreator.flyingstuff.procedures;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

public class GliderPropertyValueProviderProcedure {
   public static double execute(ItemStack itemstack) {
      return ((CustomData)itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY)).copyTag().getDoubleOr("canvas", 0.0);
   }
}
