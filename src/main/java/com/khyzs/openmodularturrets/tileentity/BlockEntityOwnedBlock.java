package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.permission.IHasOwner;
import com.khyzs.openmodularturrets.api.permission.PlayerData;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public abstract class BlockEntityOwnedBlock extends BlockEntityBase implements IHasOwner {
    protected PlayerData owner;

    protected BlockEntityOwnedBlock(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if (this.owner != null) {
            CompoundTag ownerTag = new CompoundTag();
            this.owner.writeToNBT(ownerTag);
            nbt.put("owner", ownerTag);
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        if (nbt.contains("owner")) {
            this.owner = PlayerData.readFromNBT(nbt.getCompound("owner"));
        }
    }

    @Nullable
    @Override
    public PlayerData getOwner() {
        return owner;
    }

    @Override
    public void setOwner(PlayerData owner) {
        this.owner = owner;
    }
}
