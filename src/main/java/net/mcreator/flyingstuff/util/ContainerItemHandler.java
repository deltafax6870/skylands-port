package net.mcreator.flyingstuff.util;

import java.util.stream.IntStream;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

/** Preserve mutable menu slots for vanilla containers while external capabilities use transactions. */
@SuppressWarnings("removal")
public final class ContainerItemHandler implements IItemHandlerModifiable {
    private final Container container;
    private final Direction side;
    private final int[] slots;

    public ContainerItemHandler(Container container, Direction side) {
        this.container = container;
        this.side = side;
        this.slots = side != null && container instanceof WorldlyContainer worldly
                ? worldly.getSlotsForFace(side) : IntStream.range(0, container.getContainerSize()).toArray();
    }

    private int index(int slot) { return slots[slot]; }
    @Override public int getSlots() { return slots.length; }
    @Override public ItemStack getStackInSlot(int slot) { return container.getItem(index(slot)); }
    @Override public int getSlotLimit(int slot) { index(slot); return container.getMaxStackSize(); }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        int index = index(slot);
        return container.canPlaceItem(index, stack) && (side == null || !(container instanceof WorldlyContainer worldly)
                || worldly.canPlaceItemThroughFace(index, stack, side));
    }

    @Override
    public void setStackInSlot(int slot, ItemStack stack) {
        container.setItem(index(slot), stack);
        container.setChanged();
    }

    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (stack.isEmpty() || !isItemValid(slot, stack)) return stack;
        ItemStack current = getStackInSlot(slot);
        if (!current.isEmpty() && !ItemStack.isSameItemSameComponents(current, stack)) return stack;
        int capacity = Math.min(container.getMaxStackSize(stack), stack.getMaxStackSize());
        int inserted = Math.min(stack.getCount(), Math.max(0, capacity - current.getCount()));
        if (inserted == 0) return stack;
        if (!simulate) setStackInSlot(slot, stack.copyWithCount(current.getCount() + inserted));
        return stack.copyWithCount(stack.getCount() - inserted);
    }

    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (amount <= 0) return ItemStack.EMPTY;
        ItemStack current = getStackInSlot(slot);
        if (current.isEmpty() || side != null && container instanceof WorldlyContainer worldly
                && !worldly.canTakeItemThroughFace(index(slot), current, side)) return ItemStack.EMPTY;
        int extracted = Math.min(amount, Math.min(current.getCount(), current.getMaxStackSize()));
        ItemStack result = current.copyWithCount(extracted);
        if (!simulate) setStackInSlot(slot, current.copyWithCount(current.getCount() - extracted));
        return result;
    }
}
