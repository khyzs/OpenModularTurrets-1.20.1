package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonTileEntity;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class BlockEntityLever extends BlockEntityBase implements ITurretBaseAddonTileEntity {
    private float rotation = 0F;
    private boolean isTurning = false;

    public BlockEntityLever(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public float getRotation() {
        return rotation;
    }

    public boolean isTurning() {
        return isTurning;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityLever lever) {
        if (level.isClientSide) return;

        BlockEntityTurretBase base = TurretHeadUtil.getTurretBase(level, pos);
        if (base == null || base.getTier() != 1) {
            return;
        }

        if (lever.isTurning) {
            lever.rotation += 30F;
            if (lever.rotation >= 360F) {
                lever.rotation = 0F;
                lever.isTurning = false;
            }
            lever.setChanged();
            lever.syncToClient();
        }
    }

    public void activate(BlockEntityTurretBase base) {
        this.isTurning = true;
        this.rotation = 0F;
        if (base != null && base.getTier() == 1) {
            if (base.getEnergyStorage() != null) {
                base.getEnergyStorage().receiveEnergy(50, false);
            }
        }
        this.setChanged();
        this.syncToClient();
    }

    private void syncToClient() {
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.putFloat("rotation", rotation);
        tag.putBoolean("isTurning", isTurning);
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        this.rotation = tag.getFloat("rotation");
        this.isTurning = tag.getBoolean("isTurning");
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        nbt.putFloat("rotation", rotation);
        nbt.putBoolean("isTurning", isTurning);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.rotation = nbt.getFloat("rotation");
        this.isTurning = nbt.getBoolean("isTurning");
    }
}
