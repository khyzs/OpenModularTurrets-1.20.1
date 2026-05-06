package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModItems;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.entity.projectile.RocketProjectile;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class BlockEntityRocketTurret extends BlockEntityTurretHead {
    public BlockEntityRocketTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 4;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.rocketTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.rocketTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.rocketTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return ModConfig.SERVER.rocketTurret.accuracy.get() / 10.0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return ModConfig.SERVER.rocketTurret.damageAmpBonus.get();
    }

    @Override
    protected boolean requiresAmmo() {
        return ModConfig.SERVER.rocketTurret.requiresAmmo.get();
    }

    @Override
    protected boolean requiresSpecificAmmo() {
        return true;
    }

    @Override
    protected float getProjectileGravity() {
        return 0.00F;
    }

    @Override
    public ItemStack getAmmo() {
        return new ItemStack(ModItems.AMMO_ROCKET.get());
    }

    @Nullable
    @Override
    protected SoundEvent getLaunchSoundEffect() {
        return ModSounds.ROCKET_FIRE.get();
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
        if (level == null) return;
        int damage = ModConfig.SERVER.rocketTurret.damage.get();
        boolean isAmped = TurretHeadUtil.hasDamageAmpAddon(base);
        int ampLevel = TurretHeadUtil.getAmpLevel(base);
        int fakeDrops = base != null ? TurretHeadUtil.getFakeDropsLevel(base) : -1;
        boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

        RocketProjectile projectile = new RocketProjectile(level, getBlockPos(), getProjectileGravity(), damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot, target);
        projectile.shootLegacy(x, y, z, speedFactor, accuracy);
        level.addFreshEntity(projectile);
    }
}
