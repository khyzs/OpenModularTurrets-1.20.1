package com.khyzs.openmodularturrets.util;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

public final class AddonShapeUtil {
    private static final EnumMap<Direction, VoxelShape> ADDON_SHAPES = new EnumMap<>(Direction.class);
    private static final EnumMap<Direction, VoxelShape> LEVER_SHAPES = new EnumMap<>(Direction.class);
    private static final VoxelShape DEFAULT_SHAPE = Block.box(2, 2, 2, 14, 14, 14);

    static {
        float hw = 6F;
        float hd = 3F;
        float addonOff = 5.2F;

        ADDON_SHAPES.put(Direction.SOUTH, shape(8 - hw, 8 - hw, 8 + addonOff - hd, 8 + hw, 8 + hw, 8 + addonOff + hd));
        ADDON_SHAPES.put(Direction.NORTH, shape(8 - hw, 8 - hw, 8 - addonOff - hd, 8 + hw, 8 + hw, 8 - addonOff + hd));
        ADDON_SHAPES.put(Direction.EAST, shape(8 + addonOff - hd, 8 - hw, 8 - hw, 8 + addonOff + hd, 8 + hw, 8 + hw));
        ADDON_SHAPES.put(Direction.WEST, shape(8 - addonOff - hd, 8 - hw, 8 - hw, 8 - addonOff + hd, 8 + hw, 8 + hw));
        ADDON_SHAPES.put(Direction.UP, shape(8 - hw, 8 + addonOff - hd, 8 - hw, 8 + hw, 8 + addonOff + hd, 8 + hw));
        ADDON_SHAPES.put(Direction.DOWN, shape(8 - hw, 8 - addonOff - hd, 8 - hw, 8 + hw, 8 - addonOff + hd, 8 + hw));

        float lhw = 4.8F;
        float lhd = 6.4F;
        float leverOff = 1.6F;

        LEVER_SHAPES.put(Direction.SOUTH, shape(8 - lhw, 8 - lhw, 8 + leverOff - lhd, 8 + lhw, 8 + lhw, 8 + leverOff + lhd));
        LEVER_SHAPES.put(Direction.NORTH, shape(8 - lhw, 8 - lhw, 8 - leverOff - lhd, 8 + lhw, 8 + lhw, 8 - leverOff + lhd));
        LEVER_SHAPES.put(Direction.EAST, shape(8 + leverOff - lhd, 8 - lhw, 8 - lhw, 8 + leverOff + lhd, 8 + lhw, 8 + lhw));
        LEVER_SHAPES.put(Direction.WEST, shape(8 - leverOff - lhd, 8 - lhw, 8 - lhw, 8 - leverOff + lhd, 8 + lhw, 8 + lhw));
        LEVER_SHAPES.put(Direction.UP, shape(8 - lhw, 8 + leverOff - lhd, 8 - lhw, 8 + lhw, 8 + leverOff + lhd, 8 + lhw));
        LEVER_SHAPES.put(Direction.DOWN, shape(8 - lhw, 8 - leverOff - lhd, 8 - lhw, 8 + lhw, 8 - leverOff + lhd, 8 + lhw));
    }

    private static VoxelShape shape(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Block.box(
                Math.max(0, Math.min(16, x1)), Math.max(0, Math.min(16, y1)), Math.max(0, Math.min(16, z1)),
                Math.max(0, Math.min(16, x2)), Math.max(0, Math.min(16, y2)), Math.max(0, Math.min(16, z2)));
    }

    public static VoxelShape getAddonShape(Direction facing) {
        return facing != null ? ADDON_SHAPES.getOrDefault(facing, DEFAULT_SHAPE) : DEFAULT_SHAPE;
    }

    public static VoxelShape getLeverShape(Direction facing) {
        return facing != null ? LEVER_SHAPES.getOrDefault(facing, DEFAULT_SHAPE) : DEFAULT_SHAPE;
    }

    private AddonShapeUtil() {
    }
}
