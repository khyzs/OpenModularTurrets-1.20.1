package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.permission.IHasTrustManager;
import com.khyzs.openmodularturrets.api.permission.PlayerData;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayersManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class BlockEntityTrustedMachine extends BlockEntityMachine implements IHasTrustManager {
    protected TrustedPlayersManager trustManager;

    protected BlockEntityTrustedMachine(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.trustManager = new TrustedPlayersManager(this.getOwner(), this);
    }

    @Override
    public TrustedPlayersManager getTrustManager() {
        return trustManager;
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        trustManager.writeToNBT(nbt);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        trustManager.readFromNBT(nbt);
        trustManager.setOwner(this.getOwner());
    }

    @Override
    public void setOwner(PlayerData owner) {
        this.trustManager.setOwner(owner);
        super.setOwner(owner);
    }
}
