package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.entity.projectile.PotatoProjectile;
import com.khyzs.openmodularturrets.util.MathUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class BlockEntityPotatoCannonTurret extends BlockEntityTurretHead {
    public BlockEntityPotatoCannonTurret(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.turretTier = 1;
    }

    @Override
    public int getTurretRange() {
        return ModConfig.SERVER.potatoCannonTurret.range.get();
    }

    @Override
    public int getTurretPowerUsage() {
        return ModConfig.SERVER.potatoCannonTurret.powerUsage.get();
    }

    @Override
    public int getTurretFireRate() {
        return ModConfig.SERVER.potatoCannonTurret.fireRateCooldown.get();
    }

    @Override
    public double getTurretAccuracy() {
        return ModConfig.SERVER.potatoCannonTurret.accuracy.get() / 10.0;
    }

    @Override
    public double getTurretDamageAmpBonus() {
        return ModConfig.SERVER.potatoCannonTurret.damageAmpBonus.get();
    }

    @Override
    protected boolean requiresAmmo() {
        return ModConfig.SERVER.potatoCannonTurret.requiresAmmo.get();
    }

    @Override
    protected boolean requiresSpecificAmmo() {
        return true;
    }

    @Override
    protected float getProjectileGravity() {
        return 0.03F;
    }

    @Override
    public ItemStack getAmmo() {
        return new ItemStack(Items.POTATO);
    }

    @Nullable
    @Override
    protected SoundEvent getLaunchSoundEffect() {
        return ModSounds.POTATO_FIRE.get();
    }

    @Override
    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
        if (level == null) return;
        int damage = ModConfig.SERVER.potatoCannonTurret.damage.get();
        boolean isAmped = TurretHeadUtil.hasDamageAmpAddon(base);
        int ampLevel = TurretHeadUtil.getAmpLevel(base);
        int fakeDrops = base != null ? TurretHeadUtil.getFakeDropsLevel(base) : -1;
        boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

        PotatoProjectile projectile = new PotatoProjectile(level, getBlockPos(), getProjectileGravity(), damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);

        projectile.shootLegacy(x, y, z, speedFactor, accuracy);

        level.addFreshEntity(projectile);
    }

    @Override
    protected void onForceShot(double accuracy, ItemStack ammo) {
        if (level == null || base == null) return;
        int damage = ModConfig.SERVER.potatoCannonTurret.damage.get();
        boolean isAmped = TurretHeadUtil.hasDamageAmpAddon(base);
        int ampLevel = TurretHeadUtil.getAmpLevel(base);
        int fakeDrops = TurretHeadUtil.getFakeDropsLevel(base);
        boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

        PotatoProjectile projectile = new PotatoProjectile(level, getBlockPos(), getProjectileGravity(), damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);

        Vec3 velocity = MathUtil.getVelocityVectorFromYawPitch(this.yaw, this.pitch, 1.6F);
        double motionX = velocity.x + level.random.nextGaussian() * 0.007499999832361937D * accuracy;
        double motionY = velocity.y + level.random.nextGaussian() * 0.007499999832361937D * accuracy;
        double motionZ = velocity.z + level.random.nextGaussian() * 0.007499999832361937D * accuracy;
        projectile.setDeltaMovement(motionX, motionY, motionZ);
        projectile.setYRot(this.yaw);
        projectile.setXRot(this.pitch);
        projectile.yRotO = this.yaw;
        projectile.xRotO = this.pitch;

        level.addFreshEntity(projectile);
    }
}
