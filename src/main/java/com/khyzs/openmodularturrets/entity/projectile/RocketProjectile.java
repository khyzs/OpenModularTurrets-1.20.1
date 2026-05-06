package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RocketProjectile extends TurretProjectile {
    @Nullable
    private net.minecraft.world.entity.Entity homingTarget;

    public RocketProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
    }

    public RocketProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                            ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot,
                            @Nullable net.minecraft.world.entity.Entity target) {
        super(ModEntities.ROCKET_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
        this.homingTarget = target;
    }

    @Override
    public void tick() {
        if (!level().isClientSide && ModConfig.SERVER.canRocketsHome.get()) {
            if (homingTarget != null && !homingTarget.isRemoved()) {
                double dx = homingTarget.getX() - getX();
                double dy = homingTarget.getY() + homingTarget.getBbHeight() * 0.5 - getY();
                double dz = homingTarget.getZ() - getZ();
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist > 0.1) {
                    double speed = getDeltaMovement().length();
                    setDeltaMovement(
                            getDeltaMovement().add(dx / dist * speed * 0.05, dy / dist * speed * 0.05, dz / dist * speed * 0.05)
                    );
                }
            } else if (homingTarget != null) {
                this.discard();
                return;
            }
        }
        super.tick();
    }

    @Override
    protected void onHitTarget(net.minecraft.world.entity.Entity target) {
        doExplosion();
    }

    @Override
    protected void onHitBlock(BlockPos pos) {
        super.onHitBlock(pos);
        doExplosion();
    }

    private void doExplosion() {
        if (level().isClientSide) return;

        boolean destroyBlocks = ModConfig.SERVER.canRocketsDestroyBlocks.get();
        float power = destroyBlocks ? 2.3F : 0.1F;
        level().explode(this, getX(), getY(), getZ(), power,
                destroyBlocks ? Level.ExplosionInteraction.BLOCK : Level.ExplosionInteraction.NONE);

        if (level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            AABB area = new AABB(getX() - 5, getY() - 5, getZ() - 5, getX() + 5, getY() + 5, getZ() + 5);
            List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, area);
            for (LivingEntity mob : targets) {
                if (mob instanceof Player player) {
                    if (!canDamagePlayer(player)) continue;
                } else if (!canDamageEntity(mob)) continue;

                int finalDamage = damage;
                if (isAmped) {
                    finalDamage += (int) (mob.getHealth() * getDamageAmpBonus() * ampLevel);
                }

                if (mob instanceof EnderDragon && ModConfig.SERVER.canRocketsHurtEnderDragon.get()) {
                    mob.setHealth(mob.getHealth() - finalDamage);
                    mob.hurtTime = 0;
                } else {
                    TurretDamageSource.applyDamageWithFakePlayer(serverLevel, mob, finalDamage, turretBase, false);
                    mob.hurtTime = 0;
                }
            }
        }
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.rocketTurret.damageAmpBonus.get();
    }
}
