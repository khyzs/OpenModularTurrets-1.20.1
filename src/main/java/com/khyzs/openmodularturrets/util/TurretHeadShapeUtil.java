package com.khyzs.openmodularturrets.util;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;

public final class TurretHeadShapeUtil {
    private static final EnumMap<Direction, VoxelShape> FACING_SHAPES = new EnumMap<>(Direction.class);
    private static final VoxelShape DEFAULT_SHAPE = Block.box(3.2, 3.2, 3.2, 12.8, 12.8, 12.8);
    private static final VoxelShape CONCEALED_SHAPE = Block.box(0, 0, 0, 0, 0, 0);

    static {
        //炮塔头部碰撞箱: 基于基座朝向,沿远离基座方向延伸
        //getBoundingBoxFromFacing: (-0.3,-0.3,-0.5)~(0.3,0.3,0.5) 旋转后偏移到方块中心
        float hw = 4.8F;  // 半宽 0.3*16
        float hd = 8F;    // 半深 0.5*16

        // SOUTH: 基座在南,炮塔向北延伸,深轴为Z
        FACING_SHAPES.put(Direction.SOUTH, shape(8 - hw, 8 - hw, 8 - hd, 8 + hw, 8 + hw, 8 + hd));
        // NORTH: 基座在北,炮塔向南延伸
        FACING_SHAPES.put(Direction.NORTH, shape(8 - hw, 8 - hw, 8 - hd, 8 + hw, 8 + hw, 8 + hd));
        // EAST: 基座在东,炮塔向西延伸,深轴为X
        FACING_SHAPES.put(Direction.EAST, shape(8 - hd, 8 - hw, 8 - hw, 8 + hd, 8 + hw, 8 + hw));
        // WEST: 基座在西,炮塔向东延伸
        FACING_SHAPES.put(Direction.WEST, shape(8 - hd, 8 - hw, 8 - hw, 8 + hd, 8 + hw, 8 + hw));
        // UP: 基座在上,炮塔向下延伸,深轴为Y
        FACING_SHAPES.put(Direction.UP, shape(8 - hw, 8 - hd, 8 - hw, 8 + hw, 8 + hd, 8 + hw));
        // DOWN: 基座在下,炮塔向上延伸
        FACING_SHAPES.put(Direction.DOWN, shape(8 - hw, 8 - hd, 8 - hw, 8 + hw, 8 + hd, 8 + hw));
    }

    private static VoxelShape shape(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Block.box(
                Math.max(0, Math.min(16, x1)), Math.max(0, Math.min(16, y1)), Math.max(0, Math.min(16, z1)),
                Math.max(0, Math.min(16, x2)), Math.max(0, Math.min(16, y2)), Math.max(0, Math.min(16, z2)));
    }

    public static VoxelShape getShape(Direction facing) {
        return facing != null ? FACING_SHAPES.getOrDefault(facing, DEFAULT_SHAPE) : DEFAULT_SHAPE;
    }

    public static VoxelShape getConcealedShape() {
        return CONCEALED_SHAPE;
    }

    public static VoxelShape getDefaultShape() {
        return DEFAULT_SHAPE;
    }

    private TurretHeadShapeUtil() {
    }
}
