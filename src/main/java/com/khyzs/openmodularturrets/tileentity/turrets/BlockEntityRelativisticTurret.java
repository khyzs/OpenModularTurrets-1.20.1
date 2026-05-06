package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BlockEntityRelativisticTurret extends BlockEntityTurretHead {
    public BlockEntityRelativisticTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 3;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.relativisticTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.relativisticTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.relativisticTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return ModConfig.SERVER.relativisticTurret.accuracy.get() / 10.0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return ModConfig.SERVER.relativisticTurret.damageAmpBonus.get();
    }

    @Override
    protected boolean requiresAmmo() {
        return false;
    }

    @Override
    protected boolean requiresSpecificAmmo() {
        return false;
    }

    @Override
    protected float getProjectileGravity() {
        return 0.00F;
    }

    @Override
    public ItemStack getAmmo() {
        return ItemStack.EMPTY;
    }

    @Nullable
    @Override
    protected SoundEvent getLaunchSoundEffect() {
        return ModSounds.RELATIVISTIC_FIRE.get();
    }

    @Override
    @Nullable
    protected Entity getTarget() {
        if (level == null || base == null) return null;
        int range = Math.min(getTurretRange() + TurretHeadUtil.getRangeUpgrades(base), base.getCurrentMaxRange());
        return TurretHeadUtil.getTargetWithoutSlowEffect(base, level, getBlockPos(), range, this);
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
    }

    @Override
    protected void onForceShot(double accuracy, ItemStack ammo) {
    }

    @Override
    protected void doServerTick(Level level, BlockPos pos, BlockState state) {
        if (!setSide()) return;
        base = getBaseFromWorld();

        if (level.isClientSide) {
            updateRotationAnimation();
            return;
        }

        if (base == null || base.getTier() < turretTier) {
            level.destroyBlock(pos, true);
            return;
        }

        if (!base.isActive()) return;

        TurretHeadUtil.updateSolarPanelAddon(base);
        concealmentChecks();

        int powerRequired = getPowerRequiredForNextShot();
        if (base.getEnergyStorage() != null && base.getEnergyStorage().getEnergyStored() < powerRequired) {
            return;
        }

        int searchTicks = ModConfig.COMMON.turretTargetSearchTicks.get();
        if (target == null && targetingTicks < searchTicks) {
            targetingTicks++;
        } else {
            targetingChecks();
            if (target != null) {
                yaw = TurretHeadUtil.getAimYaw(target, getBlockPos());
                pitch = TurretHeadUtil.getAimPitch(target, getBlockPos());
            }
            targetingTicks = 0;
        }

        if (target instanceof LivingEntity living && !living.isDeadOrDying()) {
            int effectiveFireRate = Math.max(1, (int) (getTurretFireRate() * (1 - TurretHeadUtil.getFireRateUpgrades(base))));
            if (ticks >= effectiveFireRate) {
                if (base.getEnergyStorage() != null) {
                    base.getEnergyStorage().extractEnergy(powerRequired, false);
                }
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 5, false, false));
                living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 5, false, false));
                ticks = 0;
            }
        }
        ticks++;
    }
}
