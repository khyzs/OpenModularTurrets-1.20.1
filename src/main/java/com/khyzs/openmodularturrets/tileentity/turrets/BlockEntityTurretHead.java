package com.khyzs.openmodularturrets.tileentity.turrets;

import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonTileEntity;
import com.khyzs.openmodularturrets.blocks.turretheads.BlockAbstractTurretHead;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.tileentity.BlockEntityBase;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.MathUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public abstract class BlockEntityTurretHead extends BlockEntityBase implements ITurretBaseAddonTileEntity {
    protected int ticks;
    protected int targetingTicks;
    public float pitch;
    public float yaw;
    public float baseFitRotationX;
    public float baseFitRotationZ;
    protected int turretTier;
    @Nullable
    protected BlockEntityTurretBase base;
    private boolean hasSetSide = false;
    @Nullable
    private Direction turretBaseFacing;
    @Nullable
    public Entity target = null;
    public float rotationAnimation = 0.00F;
    public boolean shouldConceal = false;
    private boolean playedDeploy = false;
    protected boolean autoFire = false;
    private int ticksWithoutTarget;
    private double targetLastX = 0;
    private double targetLastY = 0;
    private double targetLastZ = 0;
    private double targetSpeedX = 0;
    private double targetSpeedY = 0;
    private double targetSpeedZ = 0;

    protected BlockEntityTurretHead(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        nbt.putFloat("pitch", pitch);
        nbt.putFloat("yaw", yaw);
        nbt.putInt("ticksBeforeFire", ticks);
        nbt.putBoolean("shouldConceal", shouldConceal);
        nbt.putBoolean("autoFire", autoFire);
        nbt.putFloat("baseFitRotationX", baseFitRotationX);
        nbt.putFloat("baseFitRotationZ", baseFitRotationZ);
        if (turretBaseFacing != null) {
            nbt.putInt("turretBaseFacing", turretBaseFacing.get3DDataValue());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.pitch = nbt.getFloat("pitch");
        this.yaw = nbt.getFloat("yaw");
        this.shouldConceal = nbt.getBoolean("shouldConceal");
        this.autoFire = nbt.getBoolean("autoFire");
        this.baseFitRotationX = nbt.getFloat("baseFitRotationX");
        this.baseFitRotationZ = nbt.getFloat("baseFitRotationZ");
        if (nbt.contains("turretBaseFacing")) {
            this.turretBaseFacing = Direction.from3DDataValue(nbt.getInt("turretBaseFacing"));
            this.hasSetSide = true;
        }
    }

    @Nullable
    public BlockEntityTurretBase getBase() {
        return base;
    }

    protected boolean setSide() {
        if (level == null) return false;
        if (hasSetSide && !level.isLoaded(getBlockPos().relative(turretBaseFacing))) {
            return false;
        }
        if (hasSetSide) return true;

        BlockPos pos = getBlockPos();
        if (trySetSide(pos.east(), Direction.EAST)) { baseFitRotationX = 1.56F; baseFitRotationZ = 1.565F; return true; }
        if (trySetSide(pos.west(), Direction.WEST)) { baseFitRotationX = 1.56F; baseFitRotationZ = 4.705F; return true; }
        if (trySetSide(pos.south(), Direction.SOUTH)) { baseFitRotationX = 1.56F; baseFitRotationZ = 3.145F; return true; }
        if (trySetSide(pos.north(), Direction.NORTH)) { baseFitRotationX = 1.56F; baseFitRotationZ = 0F; return true; }
        if (trySetSide(pos.above(), Direction.UP)) { baseFitRotationX = 3.145F; baseFitRotationZ = 0F; return true; }
        if (trySetSide(pos.below(), Direction.DOWN)) { baseFitRotationX = 0F; baseFitRotationZ = 0F; return true; }
        return false;
    }

    private boolean trySetSide(BlockPos neighbor, Direction facing) {
        if (level == null) return false;
        if (level.isLoaded(neighbor) && level.getBlockEntity(neighbor) instanceof BlockEntityTurretBase) {
            this.turretBaseFacing = facing;
            this.hasSetSide = true;
            return true;
        }
        return false;
    }

    @Nullable
    public Direction getTurretBaseFacing() {
        return turretBaseFacing;
    }

    protected BlockEntityTurretBase getBaseFromWorld() {
        return TurretHeadUtil.getTurretBase(level, getBlockPos());
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityTurretHead head) {
        head.doServerTick(level, pos, state);
    }

    protected void doServerTick(Level level, BlockPos pos, BlockState state) {
        if (level.isClientSide) return;
        if (!setSide()) return;
        base = getBaseFromWorld();

        if (!(level.getBlockState(pos).getBlock() instanceof BlockAbstractTurretHead)) return;

        if (ticks % 5 == 0) {
            level.sendBlockUpdated(pos, state, state, 3);
        }
        ticks++;

        if (base == null || base.getTier() < turretTier) {
            level.destroyBlock(pos, true);
            return;
        }

        if (!base.isActive()) return;

        TurretHeadUtil.updateSolarPanelAddon(base);
        concealmentChecks();

        int powerRequired = getPowerRequiredForNextShot();
        if (base.getEnergyStorage() != null && base.getEnergyStorage().getEnergyStored() < powerRequired) {
            return;
        }

        if (target instanceof ServerPlayer serverTarget) {
            targetSpeedX = serverTarget.getX() - targetLastX;
            targetSpeedY = serverTarget.getY() - targetLastY;
            targetSpeedZ = serverTarget.getZ() - targetLastZ;
            targetLastX = serverTarget.getX();
            targetLastY = serverTarget.getY();
            targetLastZ = serverTarget.getZ();
        }

        int searchTicks = ModConfig.SERVER.turretTargetSearchTicks.get();
        if (target == null && targetingTicks < searchTicks) {
            targetingTicks++;
        } else {
            targetingChecks();
            if (target != null) {
                yaw = TurretHeadUtil.getAimYaw(target, getBlockPos());
                pitch = TurretHeadUtil.getAimPitch(target, getBlockPos());
            }
            targetingTicks = 0;
        }

        if (target != null || autoFire) {
            int effectiveFireRate = Math.max(1, (int) (getTurretFireRate() * (1 - TurretHeadUtil.getFireRateUpgrades(base))));
            if (ticks < effectiveFireRate) return;

            ItemStack ammo = getAmmoStack();
            if (ammo.isEmpty() && requiresAmmo()) return;

            if (target != null) {
                doTargetedShot(target, ammo);
            } else if (autoFire) {
                doBlindShot(ammo);
            }
            ticks = 0;
        }
    }

    protected int getPowerRequiredForNextShot() {
        float efficiency = 1 - TurretHeadUtil.getEfficiencyUpgrades(base);
        float scatter = 1 + TurretHeadUtil.getScattershotUpgrades(base);
        return Math.round(this.getTurretPowerUsage() * efficiency * scatter);
    }

    protected void targetingChecks() {
        if (level == null) return;
        if (this.target == null || this.target.isRemoved() || this.target instanceof LivingEntity living && living.isDeadOrDying()) {
            this.target = getTarget();
        }

        if (this.target != null) {
            if (this.target instanceof ServerPlayer player) {
                if (com.khyzs.openmodularturrets.api.permission.PlayerUtil.isPlayerTrusted(player, base)
                        || player.isCreative() || !base.isAttacksPlayers()) {
                    this.target = null;
                    return;
                }
            }

            if (this.target instanceof LivingEntity living && !TurretHeadUtil.canTurretSeeTarget(this, living)) {
                this.target = null;
                return;
            }

            if (chebyshevDistance(target, base)) {
                this.target = null;
            }
        }
    }

    @Nullable
    protected Entity getTarget() {
        if (level == null || base == null) return null;
        int range = Math.min(getTurretRange() + TurretHeadUtil.getRangeUpgrades(base), base.getCurrentMaxRange());
        return TurretHeadUtil.getTarget(base, level, getBlockPos(), range, this);
    }

    private boolean chebyshevDistance(Entity target, BlockEntityTurretBase base) {
        double dx = Math.abs(target.getX() - getBlockPos().getX());
        double dy = Math.abs(target.getY() - getBlockPos().getY());
        double dz = Math.abs(target.getZ() - getBlockPos().getZ());
        return Math.max(Math.max(dx, dy), dz) > base.getCurrentMaxRange();
    }

    private void doTargetedShot(Entity target, ItemStack ammo) {
        double speedX = target instanceof ServerPlayer ? targetSpeedX : target.getX() - target.xOld;
        double speedY = target instanceof ServerPlayer ? targetSpeedY : target.getY() - target.yOld;
        double speedZ = target instanceof ServerPlayer ? targetSpeedZ : target.getZ() - target.zOld;

        double d0 = target.getX() - (getBlockPos().getX() + 0.5);
        double d1 = target.getY() + target.getBbHeight() * 0.5F - (getBlockPos().getY() + 0.5);
        double d2 = target.getZ() - (getBlockPos().getZ() + 0.5);
        double dist = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
        double inaccuracy = this.getTurretAccuracy() * (1 - TurretHeadUtil.getAccuraccyUpgrades(base))
                * (1 + TurretHeadUtil.getScattershotUpgrades(base));

        double time = dist / (this.getProjectileGravity() == 0.00F ? 3.0 : 1.6);
        double adjustedX = d0 + speedX * time;
        double adjustedY = d1 + speedY * time;
        double adjustedZ = d2 + speedZ * time;

        double dist2 = Math.sqrt(adjustedX * adjustedX + adjustedY * adjustedY + adjustedZ * adjustedZ);
        float speedFactor = (float) (dist2 / dist);

        shootProjectile(adjustedX, adjustedY - 0.1F, adjustedZ, 3.0F * speedFactor, (float) inaccuracy, ammo);
    }

    private void doBlindShot(ItemStack ammo) {
        float speed = this.getProjectileGravity() == 0.00F ? 3.0F : 1.6F;
        Vec3 velocity = MathUtil.getVelocityVectorFromYawPitch(this.yaw, this.pitch, speed);
        double accuracy = this.getTurretAccuracy() * (1 - TurretHeadUtil.getAccuraccyUpgrades(base))
                * (1 + TurretHeadUtil.getScattershotUpgrades(base));

        shootProjectile(velocity.x, velocity.y, velocity.z, speed, (float) accuracy, ammo);
    }

    private void shootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
        if (level == null || base == null || base.getEnergyStorage() == null) return;
        base.getEnergyStorage().extractEnergy(getPowerRequiredForNextShot(), false);

        int scatterCount = TurretHeadUtil.getScattershotUpgrades(base);
        for (int i = 0; i <= scatterCount; i++) {
            onShootProjectile(x, y, z, speedFactor, (float) accuracy, ammo);
        }

        SoundEvent sound = getLaunchSoundEffect();
        if (sound != null && level != null) {
            level.playSound(null, getBlockPos(), sound, SoundSource.BLOCKS,
                    ModConfig.SERVER.turretSoundVolume.get().floatValue(), new Random().nextFloat() + 0.5F);
        }
    }

    protected void onShootProjectile(double x, double y, double z, float speedFactor, float accuracy, ItemStack ammo) {
    }

    public boolean forceShot() {
        if (base == null) return false;
        int effectiveFireRate = Math.max(1, (int) (this.getTurretFireRate() * (1 - TurretHeadUtil.getFireRateUpgrades(base))));
        if (ticks < effectiveFireRate) return false;

        ItemStack ammo = getAmmoStack();
        if (ammo.isEmpty() && requiresAmmo()) return false;

        if (base.getEnergyStorage() != null) {
            base.getEnergyStorage().extractEnergy(getPowerRequiredForNextShot(), false);
        }

        double accuracy = this.getTurretAccuracy() * (1 - TurretHeadUtil.getAccuraccyUpgrades(base))
                * (1 + TurretHeadUtil.getScattershotUpgrades(base));
        int scatterCount = TurretHeadUtil.getScattershotUpgrades(base);
        for (int i = 0; i <= scatterCount; i++) {
            onForceShot(accuracy, ammo);
        }

        SoundEvent sound = getLaunchSoundEffect();
        if (sound != null && level != null) {
            level.playSound(null, getBlockPos(), sound, SoundSource.BLOCKS,
                    ModConfig.SERVER.turretSoundVolume.get().floatValue(), new Random().nextFloat() + 0.5F);
        }
        ticks = 0;
        return true;
    }

    protected void onForceShot(double accuracy, ItemStack ammo) {
        //子类可覆写此方法来强制发射弹射物
    }

    private ItemStack getAmmoStack() {
        if (base == null || level == null) return ItemStack.EMPTY;
        if (!requiresAmmo()) return ItemStack.EMPTY;

        int scatterCount = TurretHeadUtil.getScattershotUpgrades(base);
        if (requiresSpecificAmmo()) {
            for (int i = 0; i <= scatterCount; i++) {
                ItemStack ammo = TurretHeadUtil.getSpecificItemStackItemFromBase(base, getAmmo());
                if (ammo.isEmpty()) {
                    ammo = TurretHeadUtil.getSpecificItemFromInvExpanders(level, getAmmo(), base);
                }
                if (!ammo.isEmpty()) return ammo;
            }
        } else {
            for (int i = 0; i <= scatterCount; i++) {
                ItemStack ammo = TurretHeadUtil.getDisposableAmmoFromBase(base);
                if (ammo.isEmpty()) {
                    ammo = TurretHeadUtil.getDisposableAmmoFromInvExpander(level, base);
                }
                if (!ammo.isEmpty()) return ammo;
            }
        }
        return ItemStack.EMPTY;
    }

    void concealmentChecks() {
        if (level == null) return;
        BlockState currentState = level.getBlockState(getBlockPos());

        if (base != null && base.shouldConcealTurrets) {
            if (!shouldConceal && (target == null || !(target instanceof LivingEntity living) || !TurretHeadUtil.canTurretSeeTarget(this, living)) && ticksWithoutTarget >= 40) {
                ticksWithoutTarget = 0;
                shouldConceal = true;
                playedDeploy = false;
                if (currentState.hasProperty(BlockAbstractTurretHead.CONCEALED)) {
                    level.setBlock(getBlockPos(), currentState.setValue(BlockAbstractTurretHead.CONCEALED, true), 3);
                }
            } else {
                ticksWithoutTarget++;
            }

            if (base != null && target != null) {
                ticksWithoutTarget = 0;
                shouldConceal = false;

                if (!playedDeploy) {
                    playedDeploy = true;
                    if (currentState.hasProperty(BlockAbstractTurretHead.CONCEALED)) {
                        level.setBlock(getBlockPos(), currentState.setValue(BlockAbstractTurretHead.CONCEALED, false), 3);
                    }
                }
            }
        } else {
            this.shouldConceal = false;
            if (currentState.hasProperty(BlockAbstractTurretHead.CONCEALED)) {
                level.setBlock(getBlockPos(), currentState.setValue(BlockAbstractTurretHead.CONCEALED, false), 3);
            }
        }
    }

    public void updateRotationAnimation() {
        if (rotationAnimation >= 360F) rotationAnimation = 0F;
        rotationAnimation += 0.03F;
    }

    public float getYaw() { return yaw; }
    public void setYaw(float yaw) { this.yaw = yaw; }
    public float getPitch() { return pitch; }
    public void setPitch(float pitch) { this.pitch = pitch; }
    public boolean isAutoFire() { return autoFire; }
    public void setAutoFire(boolean autoFire) { this.autoFire = autoFire; }
    public abstract int getTurretRange();
    public abstract int getTurretPowerUsage();
    public abstract int getTurretFireRate();
    public abstract double getTurretAccuracy();
    public abstract double getTurretDamageAmpBonus();
    protected abstract boolean requiresAmmo();
    protected abstract boolean requiresSpecificAmmo();
    protected abstract float getProjectileGravity();
    public abstract ItemStack getAmmo();
    @Nullable
    protected abstract SoundEvent getLaunchSoundEffect();
}
