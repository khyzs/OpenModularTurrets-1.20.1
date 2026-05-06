package com.khyzs.openmodularturrets.api.lists;

import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MobBlacklist {
    private static final List<ResourceLocation> blacklist = new CopyOnWriteArrayList<>();

    public static boolean contains(ResourceLocation entityId) {
        return blacklist.contains(entityId);
    }

    public static void add(ResourceLocation entityId) {
        if (!blacklist.contains(entityId)) {
            blacklist.add(entityId);
        }
    }

    public static void remove(ResourceLocation entityId) {
        blacklist.remove(entityId);
    }

    public static List<ResourceLocation> getList() {
        return List.copyOf(blacklist);
    }
}
