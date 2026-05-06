package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.OMTFakePlayer;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.FakePlayer;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class TurretProjectile extends ThrowableProjectile {
    protected float gravity;
    protected boolean isAmped;
    protected int ampLevel;
    protected ItemStack ammo = ItemStack.EMPTY;

    public ItemStack getAmmoItem() { return ammo; }
    @Nullable
    protected BlockEntityTurretBase turretBase;
    protected int fakeDrops;
    protected boolean dropLoot;
    protected int damage;
    protected boolean armorBypass;
    private int lifetime = 0;

    protected TurretProjectile(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
    }

    public TurretProjectile(EntityType<? extends ThrowableProjectile> type, Level level,
                            BlockPos pos, float gravity, int damage, boolean isAmped, int ampLevel,
                            ItemStack ammo, @Nullable BlockEntityTurretBase base, int fakeDrops, boolean dropLoot) {
        super(type, level);
        this.setPos(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F);
        this.gravity = gravity;
        this.damage = damage;
        this.isAmped = isAmped;
        this.ampLevel = ampLevel;
        this.ammo = ammo;
        this.turretBase = base;
        this.fakeDrops = fakeDrops;
        this.dropLoot = dropLoot;
    }

    @Override
    protected float getGravity() {
        return gravity;
    }

    // 完全覆写tick(),复刻旧版TurretProjectile.onUpdate()的手动运动和碰撞逻辑
    // 不调用super.tick(),因为ThrowableProjectile的默认运动对高速弹射物碰撞检测不可靠
    @Override
    public void tick() {
        this.baseTick();
        lifetime++;
        if (lifetime > 80) {
            this.discard();
            return;
        }

        if (level().isClientSide) return;

        Vec3 motion = this.getDeltaMovement();
        Vec3 currentPos = this.position();
        Vec3 nextPos = currentPos.add(motion);

        BlockHitResult blockHit = level().clip(new ClipContext(currentPos, nextPos,
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));

        AABB searchBox = this.getBoundingBox().expandTowards(motion.x * 1.2, motion.y * 1.2, motion.z * 1.2);
        List<Entity> entities = level().getEntities(this, searchBox, this::canHitEntity);

        Entity hitEntity = null;
        for (Entity entity : entities) {
            if (entity.canBeHitByProjectile()) {
                hitEntity = entity;
                break;
            }
        }

        if (hitEntity != null) {
            onHitEntityDirect(hitEntity);
            return;
        }

        if (blockHit != null && blockHit.getType() != BlockHitResult.Type.MISS) {
            BlockPos hitPos = blockHit.getBlockPos();
            net.minecraft.world.level.block.state.BlockState hitBlock = level().getBlockState(hitPos);
            if (hitBlock.getBlock() instanceof com.khyzs.openmodularturrets.blocks.turretheads.BlockAbstractTurretHead) {
                // 穿过炮塔头部方块
            } else if (!hitBlock.isSolidRender(level(), hitPos)) {
                // 穿过非固体方块
            } else {
                onHitBlock(hitPos);
                this.discard();
                return;
            }
        }

        this.setPos(currentPos.x + motion.x, currentPos.y + motion.y, currentPos.z + motion.z);

        this.setDeltaMovement(motion.scale(0.99));

        if (this.isInWater()) {
            this.setDeltaMovement(this.getDeltaMovement().scale(0.8));
        }

        if (!this.isNoGravity()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0, -gravity, 0));
        }
    }


    private void onHitEntityDirect(Entity target) {
        if (level().isClientSide) return;
        if (!(target instanceof LivingEntity livingTarget)) {
            this.discard();
            return;
        }

        if (target instanceof Player player) {
            if (!canDamagePlayer(player)) {
                this.discard();
                return;
            }
        } else if (!canDamageEntity(target)) {
            this.discard();
            return;
        }

        int finalDamage = damage;
        if (isAmped) {
            finalDamage += (int) (livingTarget.getHealth() * getDamageAmpBonus() * ampLevel);
        }

        if (level() instanceof ServerLevel serverLevel) {
            float healthBefore = livingTarget.getHealth();

            livingTarget.invulnerableTime = 0;

            boolean hurt;
            if (turretBase != null) {
                int fd = TurretHeadUtil.getFakeDropsLevel(turretBase);
                boolean dl = ModConfig.COMMON.doTurretKillsDropMobLoot.get();
                if (fd >= 0 && dl) {
                    FakePlayer fakePlayer = OMTFakePlayer.getFakePlayer(serverLevel);
                    OMTFakePlayer.setupFakePlayerForKill(fakePlayer, fd);
                    hurt = livingTarget.hurt(serverLevel.damageSources().playerAttack(fakePlayer), finalDamage);
                } else {
                    DamageSource ds = armorBypass
                            ? TurretDamageSource.armorBypass(serverLevel, turretBase, this, null)
                            : TurretDamageSource.normal(serverLevel, turretBase, this, null);
                    hurt = livingTarget.hurt(ds, finalDamage);
                }
            } else {
                DamageSource ds = armorBypass
                        ? TurretDamageSource.armorBypass(serverLevel, null, this, null)
                        : TurretDamageSource.normal(serverLevel, null, this, null);
                hurt = livingTarget.hurt(ds, finalDamage);
            }

            //伤害后再次重置无敌帧
            //确保同一目标被多个炮塔命中时,后续伤害也能生效
            livingTarget.invulnerableTime = 0;

            if (hurt && turretBase != null && livingTarget.isDeadOrDying() && healthBefore > 0) {
                turretBase.increaseKillCounter();
                if (livingTarget instanceof Player) {
                    turretBase.increasePlayerKillCounter();
                }
            }
        }

        onHitTarget(target);
        this.discard();
    }

    protected boolean canDamagePlayer(Player player) {
        if (player == null || level().isClientSide) return true;
        if (!ModConfig.COMMON.turretDamageTrustedPlayers.get()) {
            if (turretBase != null && PlayerUtil.isPlayerTrusted(player, turretBase)) {
                return false;
            }
        }
        return turretBase == null || !PlayerUtil.isPlayerOwner(player, turretBase);
    }

    protected boolean canDamageEntity(Entity entity) {
        if (entity == null || level().isClientSide || entity instanceof TurretProjectile) return false;
        if (entity instanceof OwnableEntity ownable) {
            LivingEntity owner = ownable.getOwner();
            if (owner instanceof Player player && turretBase != null) {
                return !PlayerUtil.isPlayerOwner(player, turretBase) && !PlayerUtil.isPlayerTrusted(player, turretBase);
            }
        }
        return true;
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return entity.canBeHitByProjectile() && !(entity instanceof TurretProjectile) && !(entity instanceof net.minecraft.world.entity.item.ItemEntity);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        onHitEntityDirect(result.getEntity());
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        BlockPos hitPos = result.getBlockPos();
        net.minecraft.world.level.block.state.BlockState hitBlock = level().getBlockState(hitPos);

        if (hitBlock.getBlock() instanceof com.khyzs.openmodularturrets.blocks.turretheads.BlockAbstractTurretHead) {
            return;
        }
        if (!hitBlock.isSolidRender(level(), hitPos)) {
            return;
        }

        onHitBlock(hitPos);
        this.discard();
    }

    protected void onHitTarget(Entity target) {
    }

    protected void onHitBlock(BlockPos pos) {
    }

    protected abstract double getDamageAmpBonus();

    @Override
    @Nullable
    public Entity getOwner() {
        if (turretBase != null && level() instanceof ServerLevel serverLevel) {
            int fd = TurretHeadUtil.getFakeDropsLevel(turretBase);
            if (fd >= 0) {
                return OMTFakePlayer.getFakePlayer(serverLevel);
            }
        }
        return null;
    }

    @Nullable
    public BlockEntityTurretBase getTurretBase() {
        return turretBase;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putFloat("gravity", gravity);
        nbt.putInt("damage", damage);
        nbt.putBoolean("isAmped", isAmped);
        nbt.putInt("ampLevel", ampLevel);
        nbt.putInt("fakeDrops", fakeDrops);
        nbt.putBoolean("dropLoot", dropLoot);
        nbt.putBoolean("armorBypass", armorBypass);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        this.gravity = nbt.getFloat("gravity");
        this.damage = nbt.getInt("damage");
        this.isAmped = nbt.getBoolean("isAmped");
        this.ampLevel = nbt.getInt("ampLevel");
        this.fakeDrops = nbt.getInt("fakeDrops");
        this.dropLoot = nbt.getBoolean("dropLoot");
        this.armorBypass = nbt.getBoolean("armorBypass");
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }

    // 复刻旧版1.12 EntityThrowable.shoot(): 散布不受速度缩放
    public void shootLegacy(double x, double y, double z, float velocity, float inaccuracy) {
        float f = net.minecraft.util.Mth.sqrt((float) (x * x + y * y + z * z));
        if (f < 0.0001F) return;
        double motionX = (x / f) * velocity + (this.random.nextGaussian() * 0.007499999832361937D * inaccuracy);
        double motionY = (y / f) * velocity + (this.random.nextGaussian() * 0.007499999832361937D * inaccuracy);
        double motionZ = (z / f) * velocity + (this.random.nextGaussian() * 0.007499999832361937D * inaccuracy);
        this.setDeltaMovement(motionX, motionY, motionZ);
        float hDist = net.minecraft.util.Mth.sqrt((float) (motionX * motionX + motionZ * motionZ));
        this.setYRot((float) (Math.atan2(motionX, motionZ) * (180.0D / Math.PI)));
        this.setXRot((float) (Math.atan2(motionY, hDist) * (180.0D / Math.PI)));
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
    }

    @Override
    protected void defineSynchedData() {
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

    public void setArmorBypass(boolean armorBypass) {
        this.armorBypass = armorBypass;
    }
}
