package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class GrenadeProjectile extends TurretProjectile {
    public GrenadeProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
    }

    public GrenadeProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                             ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(ModEntities.GRENADE_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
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

        if (ModConfig.SERVER.canGrenadesDestroyBlocks.get()) {
            level().explode(this, getX(), getY(), getZ(), 2.0F, Level.ExplosionInteraction.BLOCK);
        } else {
            level().explode(this, getX(), getY(), getZ(), 0.1F, Level.ExplosionInteraction.NONE);
        }

        if (level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            AABB area = new AABB(getX() - 3, getY() - 3, getZ() - 3, getX() + 3, getY() + 3, getZ() + 3);
            List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, area);
            for (LivingEntity mob : targets) {
                if (mob instanceof net.minecraft.world.entity.player.Player player) {
                    if (!canDamagePlayer(player)) continue;
                } else if (!canDamageEntity(mob)) continue;

                int finalDamage = damage;
                if (isAmped) {
                    finalDamage += (int) (mob.getHealth() * getDamageAmpBonus() * ampLevel);
                }

                TurretDamageSource.applyDamageWithFakePlayer(serverLevel, mob, finalDamage * 0.9F, turretBase, false);
                TurretDamageSource.applyDamageWithFakePlayer(serverLevel, mob, finalDamage * 0.1F, turretBase, true);
                mob.hurtTime = 0;
            }
        }
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.grenadeTurret.damageAmpBonus.get();
    }
}
