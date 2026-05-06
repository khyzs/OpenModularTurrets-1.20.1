package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.power.OMEnergyStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.energy.IEnergyStorage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BlockEntityElectric extends BlockEntityOwnedBlock {
    protected OMEnergyStorage storage;
    private final LazyOptional<IEnergyStorage> energyLazy = LazyOptional.of(() -> storage);

    protected BlockEntityElectric(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if (storage != null) {
            nbt.putInt("maxStorage", storage.getMaxEnergyStored());
            nbt.putInt("energyStored", storage.getEnergyStored());
            nbt.putInt("maxIO", storage.getMaxReceive());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        if (storage != null) {
            storage.setCapacity(nbt.getInt("maxStorage"));
            storage.setEnergyStored(nbt.getInt("energyStored"));
            storage.setMaxReceive(nbt.getInt("maxIO"));
        }
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ENERGY && storage != null) {
            return energyLazy.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        energyLazy.invalidate();
    }

    public int getEnergyStored(@Nullable Direction facing) {
        return storage != null ? storage.getEnergyStored() : 0;
    }

    public int getMaxEnergyStored(@Nullable Direction facing) {
        return storage != null ? storage.getMaxEnergyStored() : 0;
    }

    public void setCapacity(int maxStorage) {
        if (storage != null) storage.setCapacity(maxStorage);
    }

    public void setEnergyStored(int energy) {
        if (storage != null) storage.setEnergyStored(energy);
    }

    public int extractEnergy(int energy, @Nullable Direction facing) {
        return storage != null ? storage.extractEnergy(energy, false) : 0;
    }
}
