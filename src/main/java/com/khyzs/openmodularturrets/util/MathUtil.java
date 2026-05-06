package com.khyzs.openmodularturrets.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public final class MathUtil {
    private MathUtil() {
    }

    public static AABB getAABBAroundBlockPos(BlockPos pos, int range) {
        return new AABB(pos.getX() - range, pos.getY() - range, pos.getZ() - range,
                pos.getX() + range + 1, pos.getY() + range + 1, pos.getZ() + range + 1);
    }

    public static AABB getAABBAroundEntity(Entity entity, int range) {
        return new AABB(entity.getX() - range, entity.getY() - range, entity.getZ() - range,
                entity.getX() + range + 1, entity.getY() + range + 1, entity.getZ() + range + 1);
    }

    public static Vec3 getVectorFromYawPitch(float yaw, float pitch) {
        float f = net.minecraft.util.Mth.cos(-yaw * 0.017453292F - (float) Math.PI);
        float f1 = net.minecraft.util.Mth.sin(-yaw * 0.017453292F - (float) Math.PI);
        float f2 = -net.minecraft.util.Mth.cos(-pitch * 0.017453292F);
        float f3 = net.minecraft.util.Mth.sin(-pitch * 0.017453292F);
        return new Vec3(f1 * f2, f3, f * f2).normalize();
    }

    public static Vec3 getVelocityVectorFromYawPitch(float yaw, float pitch, float velocity) {
        return getVectorFromYawPitch(yaw, pitch).scale(velocity);
    }

    public static float getRotationXYFromYawPitch(float yaw, float pitch) {
        return (float) ((pitch + 270F) / 90F * (Math.PI / 2F));
    }

    public static float getRotationXZFromYawPitch(float yaw, float pitch) {
        return (float) ((yaw - 90F) / 90F * (Math.PI / 2F));
    }

    public static ArrayList<BlockEntity> getTouchingTileEntities(net.minecraft.world.level.Level level, BlockPos pos) {
        ArrayList<BlockEntity> list = new ArrayList<>();
        for (Direction facing : Direction.values()) {
            BlockEntity te = level.getBlockEntity(pos.relative(facing));
            if (te != null) list.add(te);
        }
        return list;
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> getTouchingTileEntitiesByClass(net.minecraft.world.level.Level level, BlockPos pos, Class<T> clazz) {
        ArrayList<T> list = new ArrayList<>();
        for (Direction facing : Direction.values()) {
            BlockEntity te = level.getBlockEntity(pos.relative(facing));
            if (clazz.isInstance(te)) list.add((T) te);
        }
        return list;
    }
}
