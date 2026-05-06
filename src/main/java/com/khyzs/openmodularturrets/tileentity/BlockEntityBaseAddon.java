package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.permission.PlayerData;
import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonTileEntity;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BlockEntityBaseAddon extends BlockEntityBase implements ITurretBaseAddonTileEntity {
    @Nullable
    private Direction orientation;

    public BlockEntityBaseAddon(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Nullable
    public Direction getOrientation() {
        return orientation;
    }

    public void setOrientation(@Nullable Direction orientation) {
        this.orientation = orientation;
    }

    @Nullable
    public BlockEntityTurretBase getBase() {
        return TurretHeadUtil.getTurretBase(level, getBlockPos());
    }

    @Nullable
    public PlayerData getOwner() {
        BlockEntityTurretBase base = getBase();
        return base != null ? base.getOwner() : null;
    }

    @Nullable
    public String getOwnerName() {
        PlayerData owner = getOwner();
        return owner != null ? owner.getName() : null;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityBaseAddon addon) {
        if (level.isClientSide) return;
        if (addon.getBase() == null) {
            level.destroyBlock(pos, true);
        }
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if (orientation != null) {
            nbt.putInt("orientation", orientation.get3DDataValue());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        if (nbt.contains("orientation")) {
            this.orientation = Direction.from3DDataValue(nbt.getInt("orientation"));
        }
    }
}
