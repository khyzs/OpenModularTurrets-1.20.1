package com.khyzs.openmodularturrets.api.turret;

import net.minecraft.world.level.block.state.BlockState;

public interface ICamoSupport {
    BlockState getDefaultCamoState();

    BlockState getCamoState();

    void setCamoState(BlockState state);
}
