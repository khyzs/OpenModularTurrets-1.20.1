package com.khyzs.openmodularturrets.util;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class WorldUtil {
    private WorldUtil() {
    }

    public static ArrayList<BlockEntity> getTouchingTileEntities(Level level, BlockPos pos) {
        ArrayList<BlockEntity> list = new ArrayList<>();
        for (net.minecraft.core.Direction facing : net.minecraft.core.Direction.values()) {
            BlockEntity te = level.getBlockEntity(pos.relative(facing));
            if (te != null) list.add(te);
        }
        return list;
    }
}
