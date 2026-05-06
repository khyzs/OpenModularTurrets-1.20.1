package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class DisposableTurretProjectile extends TurretProjectile {
    @Nullable
    private ItemEntity itemBound;
    private boolean spawned = false;

    public DisposableTurretProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
    }

    public DisposableTurretProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                                      ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(ModEntities.DISPOSABLE_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
    }

    @Override
    public void tick() {
        super.tick();
        if (!spawned && !level().isClientSide && !ammo.isEmpty()) {
            itemBound = new ItemEntity(level(), getX(), getY() - 0.2F, getZ(), ammo.copy());
            itemBound.setDeltaMovement(getDeltaMovement().add(0, gravity, 0));
            itemBound.setPickUpDelay(10000);
            level().addFreshEntity(itemBound);
            spawned = true;
        }
        if (itemBound != null && itemBound.isAlive()) {
            itemBound.setPos(getX(), getY() - 0.2F, getZ());
            itemBound.setDeltaMovement(getDeltaMovement().add(0, gravity, 0));
        }
    }

    @Override
    protected void onHitBlock(BlockPos pos) {
        super.onHitBlock(pos);
        removeBoundItem();
    }

    @Override
    protected void onHitTarget(net.minecraft.world.entity.Entity target) {
        removeBoundItem();
    }

    @Override
    public void remove(Entity.RemovalReason reason) {
        removeBoundItem();
        super.remove(reason);
    }

    private void removeBoundItem() {
        if (itemBound != null && itemBound.isAlive()) {
            itemBound.discard();
        }
    }

    @Nullable
    public ItemEntity getItemBound() {
        return itemBound;
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.disposableTurret.damageAmpBonus.get();
    }
}
