package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.power.OMEnergyStorage;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class BlockEntityMachine extends BlockEntityContainerElectric {
    protected boolean active = true;
    protected boolean redstone = false;
    protected EnumMachineMode mode = EnumMachineMode.INVERTED;

    protected BlockEntityMachine(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.storage = new OMEnergyStorage(10, 10);
    }

    public void toggleMode() {
        EnumMachineMode[] modes = EnumMachineMode.values();
        mode = modes[(mode.ordinal() + 1) % modes.length];
        refreshActive();
    }

    protected void refreshActive() {
        switch (mode) {
            case INVERTED -> this.active = !redstone;
            case NONINVERTED -> this.active = redstone;
            case ALWAYS_ON -> this.active = true;
            case ALWAYS_OFF -> this.active = false;
        }
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        nbt.putBoolean("active", active);
        nbt.putBoolean("redstone", redstone);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.active = !nbt.contains("active") || nbt.getBoolean("active");
        this.redstone = nbt.getBoolean("redstone");
    }

    public EnumMachineMode getMode() {
        return mode;
    }

    public void setMode(EnumMachineMode mode) {
        this.mode = mode;
        refreshActive();
    }

    public boolean isActive() {
        return active;
    }

    public boolean getRedstone() {
        return redstone;
    }

    public void setRedstone(boolean redstone) {
        this.redstone = redstone;
        refreshActive();
    }
}
