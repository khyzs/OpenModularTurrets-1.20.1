package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class FerroSlugProjectile extends TurretProjectile {
    public FerroSlugProjectile(EntityType<?> type, Level level) {
        super((EntityType) type, level);
        this.armorBypass = true;
    }

    public FerroSlugProjectile(Level level, BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                               ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(ModEntities.FERRO_SLUG_PROJECTILE.get(), level, pos, gravity, damage, isAmped, ampLevel, ammo, base, fakeDrops, dropLoot);
        this.armorBypass = true;
    }

    @Override
    protected void onHitBlock(BlockPos pos) {
        super.onHitBlock(pos);
        if (!level().isClientSide && ModConfig.SERVER.canRailgunDestroyBlocks.get()) {
            level().destroyBlock(pos, true);
        }
    }

    @Override
    protected double getDamageAmpBonus() {
        return ModConfig.SERVER.railGunTurret.damageAmpBonus.get();
    }
}
