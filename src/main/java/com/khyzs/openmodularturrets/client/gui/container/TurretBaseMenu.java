package com.khyzs.openmodularturrets.client.gui.container;

import com.khyzs.openmodularturrets.client.gui.slot.AddonSlot;
import com.khyzs.openmodularturrets.client.gui.slot.AmmoSlot;
import com.khyzs.openmodularturrets.client.gui.slot.UpgradeSlot;
import com.khyzs.openmodularturrets.init.ModMenuTypes;
import com.khyzs.openmodularturrets.item.AddonItem;
import com.khyzs.openmodularturrets.item.UpgradeItem;
import com.khyzs.openmodularturrets.network.ModNetwork;
import com.khyzs.openmodularturrets.network.message.MessageTurretBaseSync;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class TurretBaseMenu extends AbstractContainerMenu {
    private final BlockEntityTurretBase base;
    private final int tier;
    private final Player player;

    public TurretBaseMenu(int containerId, Inventory playerInv, BlockEntityTurretBase base, int tier) {
        super(ModMenuTypes.TURRET_BASE.get(), containerId);
        this.base = base;
        this.tier = tier;
        this.player = playerInv.player;
        layoutPlayerSlots(playerInv);
        layoutBaseSlots();
    }

    public TurretBaseMenu(int containerId, Inventory playerInv, BlockPos pos, int tier) {
        super(ModMenuTypes.TURRET_BASE.get(), containerId);
        this.base = (BlockEntityTurretBase) playerInv.player.level().getBlockEntity(pos);
        this.tier = tier;
        this.player = playerInv.player;
        layoutPlayerSlots(playerInv);
        layoutBaseSlots();
    }

    private void layoutPlayerSlots(Inventory playerInv) {
        for (int x = 0; x < 9; x++) {
            addSlot(new Slot(playerInv, x, 8 + x * 18, 142));
        }
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 9; x++) {
                addSlot(new Slot(playerInv, 9 + x + y * 9, 8 + x * 18, 84 + y * 18));
            }
        }
    }

    private void layoutBaseSlots() {
        if (base == null) return;
        IItemHandler inv = base.getInventory();

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                addSlot(new AmmoSlot(inv, x + y * 3, 8 + x * 18, 17 + y * 18));
            }
        }

        if (tier >= 2) {
            addSlot(new AddonSlot(inv, 9, 72, 18));
            addSlot(new AddonSlot(inv, 10, 92, 18));
            addSlot(new UpgradeSlot(inv, 11, 72, 52));
        }

        if (tier >= 5) {
            addSlot(new UpgradeSlot(inv, 12, 92, 52));
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return base != null && player.distanceToSqr(base.getBlockPos().getX(), base.getBlockPos().getY(), base.getBlockPos().getZ()) < 64;
    }

    @Override
    public void broadcastChanges() {
        super.broadcastChanges();
        if (base != null && player instanceof ServerPlayer serverPlayer) {
            ModNetwork.sendToPlayer(new MessageTurretBaseSync(base), serverPlayer);
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            itemstack = stack.copy();

            int playerSlots = 36;
            int baseSlots = tier >= 5 ? 13 : tier >= 2 ? 12 : 9;
            int baseStart = playerSlots;
            int baseEnd = playerSlots + baseSlots;

            if (index >= playerSlots) {
                if (!this.moveItemStackTo(stack, 0, playerSlots, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (stack.getItem() instanceof AddonItem && tier >= 2) {
                    if (!this.moveItemStackTo(stack, baseStart + 9, baseStart + 11, false)) {
                        if (!this.moveItemStackTo(stack, baseStart, baseStart + 9, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                } else if (stack.getItem() instanceof UpgradeItem && tier >= 2) {
                    int upgradeStart = baseStart + 11;
                    int upgradeEnd = tier >= 5 ? baseStart + 13 : baseStart + 12;
                    if (!this.moveItemStackTo(stack, upgradeStart, upgradeEnd, false)) {
                        if (!this.moveItemStackTo(stack, baseStart, baseStart + 9, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                } else {
                    if (!this.moveItemStackTo(stack, baseStart, baseStart + 9, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }

        return itemstack;
    }

    public BlockEntityTurretBase getBase() {
        return base;
    }

    public int getTier() {
        return tier;
    }

    public BlockPos getPos() {
        return base != null ? base.getBlockPos() : BlockPos.ZERO;
    }
}
