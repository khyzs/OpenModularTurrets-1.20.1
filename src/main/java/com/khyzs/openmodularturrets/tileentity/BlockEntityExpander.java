package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonTileEntity;
import com.khyzs.openmodularturrets.util.OMTUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.khyzs.openmodularturrets.util.WorldUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BlockEntityExpander extends BlockEntityContainerElectric implements ITurretBaseAddonTileEntity {
    private boolean powerExpander;
    private int tier;
    @Nullable
    private Direction orientation;
    protected ItemStackHandler inventory;

    public BlockEntityExpander(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public void initExpander(boolean powerExpander, int tier) {
        this.powerExpander = powerExpander;
        this.tier = tier;
        setupExpanderInventory();
    }

    private void setupExpanderInventory() {
        if (powerExpander) {
            inventory = new ItemStackHandler(0) {
                @Override
                protected void onContentsChanged(int slot) {
                    super.onContentsChanged(slot);
                    setChanged();
                }
            };
        } else {
            int slotLimit = (int) Math.pow(2, tier + 1);
            inventory = new ItemStackHandler(9) {
                @Override
                protected void onContentsChanged(int slot) {
                    super.onContentsChanged(slot);
                    setChanged();
                }

                @Override
                public boolean isItemValid(int slot, @NotNull ItemStack stack) {
                    return OMTUtil.isItemStackValidAmmo(stack);
                }

                @Override
                public int getSlotLimit(int slot) {
                    return slotLimit;
                }

                @NotNull
                @Override
                public ItemStack insertItem(int slot, @NotNull ItemStack stack, boolean simulate) {
                    if (!isItemValid(slot, stack)) return stack;
                    return super.insertItem(slot, stack, simulate);
                }
            };
        }
        inventoryLazy = LazyOptional.of(this::getCapabilityInventory);
    }

    @Override
    public IItemHandlerModifiable getInventory() {
        return inventory;
    }

    @Override
    public IItemHandler getCapabilityInventory() {
        return inventory;
    }

    public boolean isPowerExpander() {
        return powerExpander;
    }

    public int getTier() {
        return tier;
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

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityExpander expander) {
        if (level.isClientSide) return;
        if (expander.getBase() == null) {
            level.destroyBlock(pos, true);
        }
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        nbt.putBoolean("powerExpander", powerExpander);
        nbt.putInt("tier", tier);
        if (orientation != null) {
            nbt.putInt("orientation", orientation.get3DDataValue());
        }
        if (inventory != null) {
            nbt.put("Items", inventory.serializeNBT());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.powerExpander = nbt.getBoolean("powerExpander");
        this.tier = nbt.getInt("tier");
        if (nbt.contains("orientation")) {
            this.orientation = Direction.from3DDataValue(nbt.getInt("orientation"));
        }
        setupExpanderInventory();
        if (inventory != null && nbt.contains("Items")) {
            inventory.deserializeNBT(nbt.getCompound("Items"));
        }
    }
}
