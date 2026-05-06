package com.khyzs.openmodularturrets.util;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class BlockUtil {
    private BlockUtil() {
    }

    public static void writeBlockStateToNBT(CompoundTag nbt, BlockState state) {
        if (state != null && state.getBlock().builtInRegistryHolder().key().location() != null) {
            ResourceLocation rl = state.getBlock().builtInRegistryHolder().key().location();
            nbt.putString("camoBlockRegName", rl.toString());
        }
    }

    public static BlockState getBlockStateFromNBT(CompoundTag nbt) {
        if (nbt.contains("camoBlockRegName")) {
            ResourceLocation rl = ResourceLocation.tryParse(nbt.getString("camoBlockRegName"));
            if (rl != null) {
                Block block = ForgeRegistries.BLOCKS.getValue(rl);
                if (block != null) {
                    return block.defaultBlockState();
                }
            }
        }
        return null;
    }
}
