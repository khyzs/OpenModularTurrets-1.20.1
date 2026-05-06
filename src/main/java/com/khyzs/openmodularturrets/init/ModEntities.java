package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.entity.projectile.*;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.EntityEntry;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    private static final Registrate REGISTRATE = ModRegistries.get();

    public static final EntityEntry<BulletProjectile> BULLET_PROJECTILE = REGISTRATE
            .<BulletProjectile>entity("bullet_projectile", BulletProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<BlazingClayProjectile> BLAZING_CLAY_PROJECTILE = REGISTRATE
            .<BlazingClayProjectile>entity("blazing_clay_projectile", BlazingClayProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<DisposableTurretProjectile> DISPOSABLE_PROJECTILE = REGISTRATE
            .<DisposableTurretProjectile>entity("disposable_projectile", DisposableTurretProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<FerroSlugProjectile> FERRO_SLUG_PROJECTILE = REGISTRATE
            .<FerroSlugProjectile>entity("ferro_slug_projectile", FerroSlugProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<GrenadeProjectile> GRENADE_PROJECTILE = REGISTRATE
            .<GrenadeProjectile>entity("grenade_projectile", GrenadeProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.35F, 0.35F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<LaserProjectile> LASER_PROJECTILE = REGISTRATE
            .<LaserProjectile>entity("laser_projectile", LaserProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.15F, 0.15F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<PotatoProjectile> POTATO_PROJECTILE = REGISTRATE
            .<PotatoProjectile>entity("potato_projectile", PotatoProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<RocketProjectile> ROCKET_PROJECTILE = REGISTRATE
            .<RocketProjectile>entity("rocket_projectile", RocketProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.35F, 0.35F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static final EntityEntry<EnergyProjectile> ENERGY_PROJECTILE = REGISTRATE
            .<EnergyProjectile>entity("energy_projectile", EnergyProjectile::new, MobCategory.MISC)
            .properties(builder -> builder.sized(0.25F, 0.25F).clientTrackingRange(64).updateInterval(1).noSave())
            .register();

    public static void register() {
    }
}
