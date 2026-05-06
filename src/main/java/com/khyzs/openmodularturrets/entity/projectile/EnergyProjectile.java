package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * 能量弹射物
 *
 * 不造成伤害,命中炮塔基座时为其充能
 * energyPayload: 携带的能量值(由发射时消耗量×2计算)
 */
public class EnergyProjectile extends TurretProjectile {
    private int energyPayload;

    public EnergyProjectile(EntityType<? extends net.minecraft.world.entity.projectile.ThrowableProjectile> type, Level level) {
        super(type, level);
        this.energyPayload = 0;
    }

    public EnergyProjectile(Level level, BlockPos pos, float gravity, int energyPayload,
                            @Nullable BlockEntityTurretBase base) {
        super(ModEntities.ENERGY_PROJECTILE.get(), level, pos, gravity, 0, false, 0,
                ItemStack.EMPTY, base, -1, false);
        this.energyPayload = energyPayload;
    }

    @Override
    protected double getDamageAmpBonus() {
        return 0;
    }

    //能量弹射物不造成实体伤害,命中实体时直接消失
    @Override
    protected void onHitEntity(EntityHitResult result) {
        this.discard();
    }

    //命中方块时检查是否为炮塔基座,是则充能
    @Override
    protected void onHitBlock(BlockPos pos) {
        if (!level().isClientSide && level().getBlockEntity(pos) instanceof BlockEntityTurretBase targetBase) {
            if (targetBase.getEnergyStorage() != null && energyPayload > 0) {
                targetBase.getEnergyStorage().receiveEnergy(energyPayload, false);
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putInt("energyPayload", energyPayload);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        this.energyPayload = nbt.getInt("energyPayload");
    }
}
