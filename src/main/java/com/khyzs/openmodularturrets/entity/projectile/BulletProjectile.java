package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class BulletProjectile extends TurretProjectile {
    public BulletProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
    }

    public BulletProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                            ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(ModEntities.BULLET_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.machineGunTurret.damageAmpBonus.get();
    }
}
