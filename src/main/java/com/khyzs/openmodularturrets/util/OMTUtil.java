package com.khyzs.openmodularturrets.util;

import net.minecraft.world.item.ItemStack;

public final class OMTUtil {
    private OMTUtil() {
    }

    public static boolean isItemStackValidAmmo(ItemStack stack) {
        if (stack.isEmpty()) return false;
        return true;
    }
}
