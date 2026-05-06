package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.entity.projectile.LaserProjectile;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BlockEntityLaserTurret extends BlockEntityTurretHead {
    public BlockEntityLaserTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 5;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.laserTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.laserTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.laserTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return ModConfig.SERVER.laserTurret.accuracy.get() / 10.0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return ModConfig.SERVER.laserTurret.damageAmpBonus.get();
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
        return ModSounds.LASER_FIRE.get();
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
        if (level == null) return;
        int damage = ModConfig.SERVER.laserTurret.damage.get();
        boolean isAmped = TurretHeadUtil.hasDamageAmpAddon(base);
        int ampLevel = TurretHeadUtil.getAmpLevel(base);
        int fakeDrops = base != null ? TurretHeadUtil.getFakeDropsLevel(base) : -1;
        boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

        LaserProjectile projectile = new LaserProjectile(level, getBlockPos(), getProjectileGravity(), damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
        projectile.shootLegacy(x, y, z, speedFactor, accuracy);
        level.addFreshEntity(projectile);
    }
}
