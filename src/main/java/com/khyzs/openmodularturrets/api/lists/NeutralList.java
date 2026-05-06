package com.khyzs.openmodularturrets.api.lists;

import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class NeutralList {
    private static final List<ResourceLocation> neutralList = new CopyOnWriteArrayList<>();

    public static boolean contains(ResourceLocation entityId) {
        return neutralList.contains(entityId);
    }

    public static void add(ResourceLocation entityId) {
        if (!neutralList.contains(entityId)) {
            neutralList.add(entityId);
        }
    }

    public static void remove(ResourceLocation entityId) {
        neutralList.remove(entityId);
    }

    public static List<ResourceLocation> getList() {
        return List.copyOf(neutralList);
    }
}
