package com.khyzs.openmodularturrets.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public abstract class BlockAbstract extends Block {
    protected BlockAbstract(Properties properties) {
        super(properties);
    }
}
