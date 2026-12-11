package net.mcreator.flyingstuff.util;

import java.util.Optional;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.transfer.access.ItemAccess;

/** Bridge existing menus to NeoForge's transaction-aware item capability. */
public class CapabilityHelper {
    public static Optional<IItemHandler> blockItems(BlockEntity blockEntity, Direction direction) {
        if (blockEntity == null || blockEntity.getLevel() == null) return Optional.empty();
        if (blockEntity instanceof net.minecraft.world.Container container) return Optional.of(new ContainerItemHandler(container, direction));
        return Optional.ofNullable(Capabilities.Item.BLOCK.getCapability(blockEntity.getLevel(), blockEntity.getBlockPos(),
                blockEntity.getBlockState(), blockEntity, direction)).map(IItemHandler::of);
    }

    public static Optional<IItemHandler> entityItems(Entity entity) {
        if (entity instanceof net.minecraft.world.entity.player.Player player) return Optional.of(new ContainerItemHandler(player.getInventory(), null));
        if (entity instanceof net.minecraft.world.Container container) return Optional.of(new ContainerItemHandler(container, null));
        return entity == null ? Optional.empty() : Optional.ofNullable(entity.getCapability(Capabilities.Item.ENTITY, null)).map(IItemHandler::of);
    }

    public static Optional<IItemHandler> stackItems(ItemStack stack) {
        return stack == null ? Optional.empty() : Optional.ofNullable(Capabilities.Item.ITEM.getCapability(stack, ItemAccess.forStack(stack))).map(IItemHandler::of);
    }
}
