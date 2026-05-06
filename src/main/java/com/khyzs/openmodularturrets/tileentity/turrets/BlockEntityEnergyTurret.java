package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.entity.projectile.EnergyProjectile;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

/**
 * 能量充能炮塔
 *
 * 功能: 搜索范围内的其他炮塔基座,发射能量弹射物为其充能
 * 特性: 双倍能量转换 - 消耗基座X点能量,弹射物携带2X点能量
 * 等级: 1 (可放在任何等级基座上)
 */
public class BlockEntityEnergyTurret extends BlockEntityTurretHead {
    // 能量转换倍率: 消耗1份能量,弹射物携带2份
    private static final int ENERGY_MULTIPLIER = 2;

    public BlockEntityEnergyTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 1;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.energyTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.energyTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.energyTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return 0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return 0;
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
        return ModSounds.ENERGY_FIRE.get();
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
        if (level == null || base == null) return;
        int powerUsage = getPowerRequiredForNextShot();
        int energyPayload = powerUsage * ENERGY_MULTIPLIER;

        EnergyProjectile projectile = new EnergyProjectile(level, getBlockPos(),
                getProjectileGravity(), energyPayload, base);
        projectile.shootLegacy(x, y, z, speedFactor, 0);
        level.addFreshEntity(projectile);
    }

    @Override
    protected void onForceShot(double accuracy, ItemStack ammo) {
        if (level == null || base == null) return;
        int powerUsage = getPowerRequiredForNextShot();
        int energyPayload = powerUsage * ENERGY_MULTIPLIER;

        EnergyProjectile projectile = new EnergyProjectile(level, getBlockPos(),
                getProjectileGravity(), energyPayload, base);
        projectile.shootLegacy(0, -0.1, 0, 1.6F, 0);
        level.addFreshEntity(projectile);
    }

    /**
     * 能量炮塔不攻击实体,而是搜索范围内需要充能的其他基座
     * 复用targetingChecks框架,但目标选择逻辑完全不同
     */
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

        //搜索需要充能的基座
        BlockPos targetBasePos = findEnergyNeedyBase();
        if (targetBasePos == null) {
            //无目标时不射击
            ticks++;
            return;
        }

        // 瞄准目标基座(复刻TurretHeadUtil.getAimYaw/getAimPitch逻辑)
        double dX = targetBasePos.getX() + 0.5 - (pos.getX() + 0.5);
        double dZ = targetBasePos.getZ() + 0.5 - (pos.getZ() + 0.5);
        double dY = targetBasePos.getY() + 0.5 - (pos.getY() + 0.5);
        yaw = (float) Math.atan2(dZ, dX);
        if (yaw < 0) yaw += 2 * Math.PI;
        yaw = yaw / (float) Math.PI * 180F;
        float targetPitch = (float) Math.atan2(Math.sqrt(dZ * dZ + dX * dX), dY);
        if (targetPitch < 0) targetPitch += 2 * Math.PI;
        pitch = targetPitch / (float) Math.PI * 180F;

        int effectiveFireRate = Math.max(1, (int) (getTurretFireRate() * (1 - TurretHeadUtil.getFireRateUpgrades(base))));
        if (ticks < effectiveFireRate) {
            ticks++;
            return;
        }

        ItemStack ammo = ItemStack.EMPTY;
        doTargetedShotToPos(targetBasePos, ammo);
        ticks = 0;
    }

    /**
     * 搜索范围内能量未满的其他炮塔基座
     */
    @Nullable
    private BlockPos findEnergyNeedyBase() {
        if (level == null || base == null) return null;
        int range = Math.min(getTurretRange() + TurretHeadUtil.getRangeUpgrades(base), base.getCurrentMaxRange());
        BlockPos origin = getBlockPos();

        BlockPos nearest = null;
        double nearestDist = Double.MAX_VALUE;

        for (int x = -range; x <= range; x++) {
            for (int y = -range; y <= range; y++) {
                for (int z = -range; z <= range; z++) {
                    BlockPos checkPos = origin.offset(x, y, z);
                    if (checkPos.equals(origin)) continue;
                    if (level.getBlockEntity(checkPos) instanceof BlockEntityTurretBase otherBase) {
                        // 跳过自身基座
                        if (base.equals(otherBase)) continue;
                        // 跳过能量已满的基座
                        if (otherBase.getEnergyStorage() == null) continue;
                        if (otherBase.getEnergyStorage().getEnergyStored() >= otherBase.getEnergyStorage().getMaxEnergyStored()) continue;

                        double dist = origin.distSqr(checkPos);
                        if (dist < nearestDist) {
                            nearestDist = dist;
                            nearest = checkPos;
                        }
                    }
                }
            }
        }
        return nearest;
    }

    /**
     * 向指定位置发射能量弹射物
     */
    private void doTargetedShotToPos(BlockPos targetPos, ItemStack ammo) {
        if (level == null || base == null || base.getEnergyStorage() == null) return;

        double dx = targetPos.getX() + 0.5 - (getBlockPos().getX() + 0.5);
        double dy = targetPos.getY() + 0.5 - (getBlockPos().getY() + 0.5);
        double dz = targetPos.getZ() + 0.5 - (getBlockPos().getZ() + 0.5);
        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);

        float speed = 1.6F;
        double normX = dx / dist;
        double normY = dy / dist;
        double normZ = dz / dist;

        onShootProjectile(normX * speed, normY * speed, normZ * speed, speed, 0, ammo);

        base.getEnergyStorage().extractEnergy(getPowerRequiredForNextShot(), false);

        SoundEvent sound = getLaunchSoundEffect();
        if (sound != null && level != null) {
            level.playSound(null, getBlockPos(), sound, net.minecraft.sounds.SoundSource.BLOCKS,
                    ModConfig.SERVER.turretSoundVolume.get().floatValue(), 0.5F + level.random.nextFloat() * 0.5F);
        }
    }
}
