package com.khyzs.openmodularturrets.entity.projectile;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.OMTFakePlayer;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.khyzs.openmodularturrets.config.ModConfig;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.registries.DeferredRegister;
import org.jetbrains.annotations.Nullable;

public final class TurretDamageSource {

    @SuppressWarnings("unchecked")
    private static final ResourceKey<Registry<DamageType>> DAMAGE_TYPE_REGISTRY_KEY =
            (ResourceKey<Registry<DamageType>>) (ResourceKey<?>) DeferredRegister.create(
                    ResourceLocation.fromNamespaceAndPath("minecraft", "damage_type"), Reference.MOD_ID).getRegistryKey();

    public static final ResourceKey<DamageType> TURRET = ResourceKey.create(
            DAMAGE_TYPE_REGISTRY_KEY,
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "turret")
    );
    public static final ResourceKey<DamageType> TURRET_ARMOR_BYPASS = ResourceKey.create(
            DAMAGE_TYPE_REGISTRY_KEY,
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "turret_armor_bypass")
    );

    private TurretDamageSource() {
    }

    public static DamageSource normal(ServerLevel level, @Nullable BlockEntityTurretBase base,
                                      @Nullable Entity projectile, @Nullable Entity owner) {
        Entity cause = resolveCause(level, base, owner);
        return new DamageSource(level.registryAccess().registryOrThrow(DAMAGE_TYPE_REGISTRY_KEY).getHolderOrThrow(TURRET), projectile, cause);
    }

    public static DamageSource armorBypass(ServerLevel level, @Nullable BlockEntityTurretBase base,
                                           @Nullable Entity projectile, @Nullable Entity owner) {
        Entity cause = resolveCause(level, base, owner);
        return new DamageSource(level.registryAccess().registryOrThrow(DAMAGE_TYPE_REGISTRY_KEY).getHolderOrThrow(TURRET_ARMOR_BYPASS), projectile, cause);
    }

    private static Entity resolveCause(ServerLevel level, @Nullable BlockEntityTurretBase base, @Nullable Entity owner) {
        if (base != null) {
            int fakeDrops = TurretHeadUtil.getFakeDropsLevel(base);
            if (fakeDrops >= 0) {
                FakePlayer fakePlayer = OMTFakePlayer.getFakePlayer(level);
                OMTFakePlayer.setupFakePlayerForKill(fakePlayer, fakeDrops);
                return fakePlayer;
            }
        }
        return owner;
    }

    public static boolean isTurretDamage(DamageSource source) {
        return source.typeHolder().is(TURRET) || source.typeHolder().is(TURRET_ARMOR_BYPASS);
    }

    public static boolean isArmorBypass(DamageSource source) {
        return source.typeHolder().is(TURRET_ARMOR_BYPASS);
    }

    @Nullable
    public static BlockEntityTurretBase getBaseFromSource(DamageSource source) {
        Entity direct = source.getDirectEntity();
        if (direct instanceof TurretProjectile projectile) {
            return projectile.getTurretBase();
        }
        Entity cause = source.getEntity();
        if (cause instanceof TurretProjectile projectile) {
            return projectile.getTurretBase();
        }
        return null;
    }

    public static void applyDamageWithFakePlayer(ServerLevel level, LivingEntity target, float damage,
                                                  @Nullable BlockEntityTurretBase base, boolean armorBypass) {
        if (base != null) {
            int fakeDrops = TurretHeadUtil.getFakeDropsLevel(base);
            boolean dropLoot = ModConfig.COMMON.doTurretKillsDropMobLoot.get();

            if (fakeDrops >= 0 && dropLoot) {
                FakePlayer fakePlayer = OMTFakePlayer.getFakePlayer(level);
                OMTFakePlayer.setupFakePlayerForKill(fakePlayer, fakeDrops);
                target.hurt(level.damageSources().playerAttack(fakePlayer), damage);
            } else {
                DamageSource ds = armorBypass ? armorBypass(level, base, null, null) : normal(level, base, null, null);
                target.hurt(ds, damage);
            }
        } else {
            DamageSource ds = armorBypass ? armorBypass(level, null, null, null) : normal(level, null, null, null);
            target.hurt(ds, damage);
        }
    }
}
