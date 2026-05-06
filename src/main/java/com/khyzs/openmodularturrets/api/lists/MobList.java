package com.khyzs.openmodularturrets.api.lists;

import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MobList {
    private static final List<ResourceLocation> mobList = new CopyOnWriteArrayList<>();

    public static boolean contains(ResourceLocation entityId) {
        return mobList.contains(entityId);
    }

    public static void add(ResourceLocation entityId) {
        if (!mobList.contains(entityId)) {
            mobList.add(entityId);
        }
    }

    public static void remove(ResourceLocation entityId) {
        mobList.remove(entityId);
    }

    public static List<ResourceLocation> getList() {
        return List.copyOf(mobList);
    }
}
