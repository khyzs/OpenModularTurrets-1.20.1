package com.khyzs.openmodularturrets.api.turret;

import net.minecraft.core.Direction;

public interface ITurretBaseAddonBlock {
    boolean canPlaceAt(net.minecraft.core.BlockPos pos, net.minecraft.world.level.LevelReader level);

    Direction getBaseDirection(net.minecraft.core.BlockPos pos, net.minecraft.world.level.LevelReader level);
}
