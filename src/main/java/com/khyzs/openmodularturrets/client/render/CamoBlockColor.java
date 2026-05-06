package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.api.turret.ICamoSupport;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class CamoBlockColor implements BlockColor {
    @Override
    public int getColor(BlockState state, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos, int tintIndex) {
        if (level == null || pos == null) return -1;
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof ICamoSupport camoSupport) {
            BlockState camoState = camoSupport.getCamoState();
            if (camoState != null && camoState != state) {
                BlockColors blockColors = net.minecraft.client.Minecraft.getInstance().getBlockColors();
                return blockColors.getColor(camoState, level, pos, tintIndex);
            }
        }
        return -1;
    }
}
