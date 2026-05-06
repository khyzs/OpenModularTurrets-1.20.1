package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BlockEntityTeleporterTurret extends BlockEntityTurretHead {
    // 传送粒子触发标志，通过getUpdateTag同步到客户端
    private volatile boolean shouldSpawnTeleportParticles = false;

    public BlockEntityTeleporterTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 4;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.teleporterTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.teleporterTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.teleporterTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return ModConfig.SERVER.teleporterTurret.accuracy.get() / 10.0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return ModConfig.SERVER.teleporterTurret.damageAmpBonus.get();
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
        return ModSounds.TELEPORT_FIRE.get();
    }

    @Override
    @Nullable
    protected Entity getTarget() {
        if (level == null || base == null) return null;
        int range = Math.min(getTurretRange() + TurretHeadUtil.getRangeUpgrades(base), base.getCurrentMaxRange());
        return TurretHeadUtil.getTargetWithMinimumRange(base, level, getBlockPos(), range, this);
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
    }

    @Override
    protected void onForceShot(double accuracy, ItemStack ammo) {
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.putBoolean("teleportParticles", shouldSpawnTeleportParticles);
        return tag;
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        if (nbt.contains("teleportParticles")) {
            shouldSpawnTeleportParticles = nbt.getBoolean("teleportParticles");
        }
    }

    /**
     * 客户端消费传送粒子标志，消费后自动重置
     */
    public boolean consumeTeleportParticles() {
        if (shouldSpawnTeleportParticles) {
            shouldSpawnTeleportParticles = false;
            return true;
        }
        return false;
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
                Vec3 teleportPos = new Vec3(pos.getX() + 0.5F, pos.getY() + 1.0F, pos.getZ() + 0.5F);
                living.teleportTo(teleportPos.x, teleportPos.y, teleportPos.z);
                //触发传送粒子效果
                shouldSpawnTeleportParticles = true;
                ticks = 0;
            }
        }
        ticks++;
    }
}
