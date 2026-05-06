package com.khyzs.openmodularturrets.client.gui.container;

import com.khyzs.openmodularturrets.client.gui.slot.AmmoSlot;
import com.khyzs.openmodularturrets.init.ModMenuTypes;
import com.khyzs.openmodularturrets.tileentity.BlockEntityExpander;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ExpanderInvMenu extends AbstractContainerMenu {
    private final BlockEntityExpander expander;
    private final int expanderSlotCount;

    public ExpanderInvMenu(int containerId, Inventory playerInv, BlockPos pos) {
        super(ModMenuTypes.EXPANDER_INV.get(), containerId);
        this.expander = (BlockEntityExpander) playerInv.player.level().getBlockEntity(pos);
        layoutExpanderSlots();
        layoutPlayerSlots(playerInv);
        this.expanderSlotCount = expander != null && !expander.isPowerExpander() ? 9 : 0;
    }

    private void layoutExpanderSlots() {
        if (expander == null || expander.isPowerExpander()) return;
        IItemHandler inv = expander.getInventory();
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                addSlot(new AmmoSlot(inv, x + y * 3, 62 + x * 18, 17 + y * 18));
            }
        }
    }

    private void layoutPlayerSlots(Inventory playerInv) {
        for (int x = 0; x < 9; x++) {
            addSlot(new Slot(playerInv, x, 8 + x * 18, 142));
        }
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                addSlot(new Slot(playerInv, 9 + x + y * 9, 8 + x * 18, 84 + y * 18));
            }
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return expander != null && player.distanceToSqr(
                expander.getBlockPos().getX(), expander.getBlockPos().getY(), expander.getBlockPos().getZ()) < 64;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            itemstack = stack.copy();

            int expanderEnd = expanderSlotCount;
            int playerStart = expanderSlotCount;
            int playerEnd = expanderSlotCount + 36;

            if (index < expanderSlotCount) {
                if (!this.moveItemStackTo(stack, playerStart, playerEnd, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (!this.moveItemStackTo(stack, 0, expanderEnd, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    public BlockEntityExpander getExpander() {
        return expander;
    }
}
