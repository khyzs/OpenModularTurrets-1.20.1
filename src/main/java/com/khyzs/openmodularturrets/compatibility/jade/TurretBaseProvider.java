package com.khyzs.openmodularturrets.compatibility.jade;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum TurretBaseProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (data.contains("mode")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:mode")
                    .append(": §a" + EnumMachineMode.values()[data.getInt("mode")].name()));
        }
        if (data.contains("active")) {
            boolean active = data.getBoolean("active");
            tooltip.add(Component.translatable("tooltip.openmodularturrets:active")
                    .append(": " + (active ? "§a✔" : "§c✘")));
        }
        if (data.contains("owner")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:owner")
                    .append(": §f" + data.getString("owner")));
        }
        if (data.contains("storedRF") && data.contains("maxRF")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:rf_storage")
                    .append(": §f" + data.getInt("storedRF") + "/" + data.getInt("maxRF")));
        }
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof BlockEntityTurretBase base) {
            data.putInt("mode", base.getMode().ordinal());
            data.putBoolean("active", base.getStoredEnergy() > 0);
            if (base.getOwner() != null) {
                data.putString("owner", base.getOwner().getName());
            }
            if (base.getEnergyStorage() != null) {
                data.putInt("storedRF", base.getEnergyStorage().getEnergyStored());
                data.putInt("maxRF", base.getEnergyStorage().getMaxEnergyStored());
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return OMTJadePlugin.TURRET_BASE;
    }
}
