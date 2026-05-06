package com.khyzs.openmodularturrets.util;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class InvUtil {
    private InvUtil() {
    }

    public static boolean areItemStacksEqual(ItemStack stackA, ItemStack stackB) {
        return stackB.getItem() == stackA.getItem() &&
                (!stackA.hasTag() || ItemStack.isSameItemSameTags(stackA, stackB));
    }

    public static boolean mergeItemStackWithStackLimit(ItemStack stack, int startIndex, int endIndex,
                                                        boolean reverseDirection, Container container) {
        boolean flag = false;
        int i = startIndex;
        if (reverseDirection) i = endIndex - 1;

        if (stack.isStackable()) {
            while (!stack.isEmpty() && (!reverseDirection && i < endIndex || reverseDirection && i >= startIndex)) {
                ItemStack slotStack = container.getItem(i);
                if (!slotStack.isEmpty() && ItemStack.isSameItemSameTags(stack, slotStack)) {
                    int j = slotStack.getCount() + stack.getCount();
                    int max = Math.min(stack.getMaxStackSize(), container.getMaxStackSize());
                    if (j <= max) {
                        stack.setCount(0);
                        slotStack.setCount(j);
                        flag = true;
                    } else if (slotStack.getCount() < max) {
                        stack.shrink(max - slotStack.getCount());
                        slotStack.setCount(max);
                        flag = true;
                    }
                }
                if (reverseDirection) --i; else ++i;
            }
        }

        if (!stack.isEmpty()) {
            if (reverseDirection) i = endIndex - 1; else i = startIndex;
            while (!reverseDirection && i < endIndex || reverseDirection && i >= startIndex) {
                ItemStack slotStack = container.getItem(i);
                if (slotStack.isEmpty()) {
                    container.setItem(i, stack.copy());
                    stack.setCount(0);
                    flag = true;
                    break;
                }
                if (reverseDirection) --i; else ++i;
            }
        }
        return flag;
    }
}
