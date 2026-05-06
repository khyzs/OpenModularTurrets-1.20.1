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
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BlockEntityContainerElectric extends BlockEntityElectric {
    protected LazyOptional<IItemHandler> inventoryLazy;

    protected BlockEntityContainerElectric(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    protected void initInventoryLazy() {
        this.inventoryLazy = LazyOptional.of(this::getCapabilityInventory);
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        IItemHandlerModifiable inv = getInventory();
        if (inv instanceof ItemStackHandler handler) {
            nbt.put("Items", handler.serializeNBT());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        IItemHandlerModifiable inv = getInventory();
        if (inv instanceof ItemStackHandler handler && nbt.contains("Items")) {
            handler.deserializeNBT(nbt.getCompound("Items"));
        }
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER && getInventory() != null) {
            if (inventoryLazy == null) initInventoryLazy();
            return inventoryLazy.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        if (inventoryLazy != null) inventoryLazy.invalidate();
    }

    public abstract IItemHandlerModifiable getInventory();

    public abstract IItemHandler getCapabilityInventory();
}
