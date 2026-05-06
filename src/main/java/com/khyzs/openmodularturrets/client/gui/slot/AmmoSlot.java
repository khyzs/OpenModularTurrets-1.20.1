package com.khyzs.openmodularturrets.client.gui.slot;

import com.khyzs.openmodularturrets.util.OMTUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class AmmoSlot extends SlotItemHandler {
    public AmmoSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return OMTUtil.isItemStackValidAmmo(stack);
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        return Math.min(64, super.getMaxStackSize(stack));
    }
}
