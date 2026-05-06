package com.khyzs.openmodularturrets.handler;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.entity.projectile.TurretDamageSource;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Iterator;

@Mod.EventBusSubscriber(modid = com.khyzs.openmodularturrets.Reference.MOD_ID)
public final class TurretEventHandler {
    private TurretEventHandler() {
    }

    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        DamageSource source = event.getSource();
        if (!TurretDamageSource.isTurretDamage(source)) return;

        boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

        if (ModConfig.COMMON.doLootAddonsOverrideMobLootSetting.get()) {
            BlockEntityTurretBase base = TurretDamageSource.getBaseFromSource(source);
            if (base != null) {
                int fakeDrops = TurretHeadUtil.getFakeDropsLevel(base);
                if (fakeDrops >= 0) {
                    dropLoot = true;
                }
                if (TurretHeadUtil.baseHasNoLootDeleter(base)) {
                    dropLoot = false;
                }
            }
        }

        if (!dropLoot) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        DamageSource source = event.getSource();
        if (!TurretDamageSource.isTurretDamage(source)) return;

        BlockEntityTurretBase base = TurretDamageSource.getBaseFromSource(source);
        if (base == null) return;

        base.increaseKillCounter();
        if (event.getEntity() instanceof Player) {
            base.increasePlayerKillCounter();
        }
    }
}
