package com.khyzs.openmodularturrets.client.gui.slot;

import com.khyzs.openmodularturrets.item.AddonItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class AddonSlot extends SlotItemHandler {
    public AddonSlot(IItemHandler itemHandler, int index, int xPosition, int yPosition) {
        super(itemHandler, index, xPosition, yPosition);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.getItem() instanceof AddonItem;
    }

    @Override
    public int getMaxStackSize(ItemStack stack) {
        if (stack.getItem() instanceof AddonItem addon) {
            return addon.getAddonType() == AddonItem.AddonType.DAMAGE_AMP
                    || addon.getAddonType() == AddonItem.AddonType.FAKE_DROPS ? 4 : 1;
        }
        return 1;
    }
}
