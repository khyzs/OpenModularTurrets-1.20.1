package com.khyzs.openmodularturrets.api.lists;

import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AmmoList {
    private static final List<ItemStack> ammoList = new CopyOnWriteArrayList<>();

    public static boolean contains(ItemStack stack) {
        for (ItemStack ammo : ammoList) {
            if (ItemStack.isSameItemSameTags(stack, ammo)) return true;
        }
        return false;
    }

    public static void add(ItemStack stack) {
        ammoList.add(stack.copy());
    }

    public static void remove(ItemStack stack) {
        ammoList.removeIf(ammo -> ItemStack.isSameItemSameTags(stack, ammo));
    }

    public static List<ItemStack> getList() {
        return List.copyOf(ammoList);
    }
}
