package com.khyzs.openmodularturrets.compatibility.jade;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum TurretHeadProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag data = accessor.getServerData();
        if (data.contains("active")) {
            boolean active = data.getBoolean("active");
            tooltip.add(Component.translatable("tooltip.openmodularturrets:active")
                    .append(": " + (active ? "§a✔" : "§c✘")));
        }
        if (data.contains("owner")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:owner")
                    .append(": §f" + data.getString("owner")));
        }
        if (data.contains("ammoLevel")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:ammo")
                    .append(": §f" + data.getInt("ammoLevel")));
        }
        if (data.contains("damageAmp")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:damage_amp")
                    .append(": §f" + String.format("%.2f", data.getFloat("damageAmp")) + "%"));
        }
        if (data.contains("accuracy")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:accuracy")
                    .append(": §f" + String.format("%.2f", data.getFloat("accuracy")) + "%"));
        }
        if (data.contains("fireRate")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:fire_rate")
                    .append(": §f" + String.format("%.2f", data.getFloat("fireRate")) + "/s"));
        }
        if (data.contains("baseRF") && data.contains("baseMaxRF")) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:rf_storage")
                    .append(": §f" + data.getInt("baseRF") + "/" + data.getInt("baseMaxRF")));
        }
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof BlockEntityTurretHead head) {
            data.putBoolean("active", !head.shouldConceal);
            if (head.getBase() != null) {
                BlockEntityTurretBase base = head.getBase();
                if (base.getOwner() != null) {
                    data.putString("owner", base.getOwner().getName());
                }
                // 弹药等级
                data.putInt("ammoLevel", TurretHeadUtil.getAmmoLevel(head, base));
                // 伤害增幅-turretDamageAmpBonus * 100 * ampLevel
                float damageAmp = (float) (head.getTurretDamageAmpBonus() * 100 * TurretHeadUtil.getAmpLevel(base));
                data.putFloat("damageAmp", damageAmp);
                // 精度-min(100, (100 - accuracy*10) * (1 + accuracyUpgrades))
                float accuracy = Math.min(100F, (float) ((100 - head.getTurretAccuracy() * 10) * (1.0 + TurretHeadUtil.getAccuraccyUpgrades(base))));
                data.putFloat("accuracy", accuracy);
                // 射速-20 / (fireRate * (1 - fireRateUpgrades)) shots/sec
                float fireRate = 20F / Math.max(1, head.getTurretFireRate() * (1 - TurretHeadUtil.getFireRateUpgrades(base)));
                data.putFloat("fireRate", fireRate);
                // 基座RF
                if (base.getEnergyStorage() != null) {
                    data.putInt("baseRF", base.getEnergyStorage().getEnergyStored());
                    data.putInt("baseMaxRF", base.getEnergyStorage().getMaxEnergyStored());
                }
            }
        }
    }

    @Override
    public ResourceLocation getUid() {
        return OMTJadePlugin.TURRET_HEAD;
    }
}
