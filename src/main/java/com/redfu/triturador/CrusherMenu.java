package com.redfu.triturador;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class CrusherMenu extends AbstractContainerMenu {
    public final ContainerData data;

    public CrusherMenu(int id, Inventory inventory, BlockPos pos) {
        this(id, inventory, new SimpleContainer(2), new SimpleContainerData(2));
    }

    public CrusherMenu(int id, Inventory inventory, Container container, ContainerData data) {
        super(TrituradorMod.CRUSHER_MENU, id);
        this.data = data;
        addSlot(new Slot(container, 0, 56, 35) {
            @Override public boolean mayPlace(ItemStack stack) {
                return CrusherBlockEntity.RECIPES.containsKey(stack.getItem());
            }
        });
        addSlot(new Slot(container, 1, 116, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        addStandardInventorySlots(inventory, 8, 84);
        addDataSlots(data);
    }

    public int progress() { return data.get(0); }
    public int maxProgress() { return Math.max(1, data.get(1)); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            if (index < 2) {
                if (!moveItemStackTo(stack, 2, 38, true)) return ItemStack.EMPTY;
            } else if (CrusherBlockEntity.RECIPES.containsKey(stack.getItem())) {
                if (!moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY;
            } else return ItemStack.EMPTY;
            if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
            else slot.setChanged();
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) { return true; }
}
