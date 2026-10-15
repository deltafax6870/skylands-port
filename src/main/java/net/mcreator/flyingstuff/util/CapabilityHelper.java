package net.mcreator.flyingstuff.util;

import java.util.Optional;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities.ItemHandler;
import net.neoforged.neoforge.items.IItemHandler;

public class CapabilityHelper {
   public static Optional<IItemHandler> blockItems(BlockEntity be, Direction dir) {
      return be != null && be.getLevel() != null
         ? Optional.ofNullable((IItemHandler)ItemHandler.BLOCK.getCapability(be.getLevel(), be.getBlockPos(), be.getBlockState(), be, dir))
         : Optional.empty();
   }

   public static Optional<IItemHandler> entityItems(Entity entity) {
      return entity == null ? Optional.empty() : Optional.ofNullable((IItemHandler)entity.getCapability(ItemHandler.ENTITY, (Void)null));
   }

   public static Optional<IItemHandler> stackItems(ItemStack stack) {
      return stack == null ? Optional.empty() : Optional.ofNullable((IItemHandler)ItemHandler.ITEM.getCapability(stack, (Void)null));
   }
}
