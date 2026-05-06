package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BlazingClayProjectile extends TurretProjectile {
    public BlazingClayProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
    }

    public BlazingClayProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                                 ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(ModEntities.BLAZING_CLAY_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
    }

    @Override
    protected void onHitTarget(net.minecraft.world.entity.Entity target) {
        target.setSecondsOnFire(5);
        if (!level().isClientSide && level() instanceof net.minecraft.server.level.ServerLevel serverLevel) {
            AABB area = new AABB(getX() - 5, getY() - 5, getZ() - 5, getX() + 5, getY() + 5, getZ() + 5);
            List<LivingEntity> targets = level().getEntitiesOfClass(LivingEntity.class, area);
            for (LivingEntity mob : targets) {
                if (mob == target) continue;
                if (mob instanceof net.minecraft.world.entity.player.Player player) {
                    if (!canDamagePlayer(player)) continue;
                } else if (!canDamageEntity(mob)) continue;
                mob.setSecondsOnFire(5);
                TurretDamageSource.applyDamageWithFakePlayer(serverLevel, mob, damage * 0.5F, turretBase, false);
            }
        }
    }

    @Override
    protected void onHitBlock(BlockPos pos) {
        super.onHitBlock(pos);
        if (level().getBlockState(pos).isAir() && level().getBlockState(pos.below()).isSolidRender(level(), pos.below())) {
            level().setBlockAndUpdate(pos, net.minecraft.world.level.block.Blocks.FIRE.defaultBlockState());
        }
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.incendiaryTurret.damageAmpBonus.get();
    }
}
