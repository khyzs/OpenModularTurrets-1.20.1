package com.khyzs.openmodularturrets.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ServerConfig {
    public final TurretBaseConfig baseTierOne;
    public final TurretBaseConfig baseTierTwo;
    public final TurretBaseConfig baseTierThree;
    public final TurretBaseConfig baseTierFour;
    public final TurretBaseConfig baseTierFive;

    public final TurretConfig disposableTurret;
    public final TurretConfig potatoCannonTurret;
    public final TurretConfig machineGunTurret;
    public final TurretConfig incendiaryTurret;
    public final TurretConfig grenadeTurret;
    public final TurretConfig relativisticTurret;
    public final TurretConfig rocketTurret;
    public final TurretConfig teleporterTurret;
    public final TurretConfig laserTurret;
    public final TurretConfig railGunTurret;
    public final TurretConfig energyTurret;

    public final ForgeConfigSpec.IntValue rangeUpgradeBoost;
    public final ForgeConfigSpec.DoubleValue fireRateUpgradeBoostPercentage;
    public final ForgeConfigSpec.DoubleValue accuracyUpgradeBoost;
    public final ForgeConfigSpec.DoubleValue efficiencyUpgradeBoostPercentage;

    public final ForgeConfigSpec.IntValue solarPanelAddonGen;
    public final ForgeConfigSpec.IntValue redstoneReactorAddonGen;
    public final ForgeConfigSpec.IntValue potentiaAddonCapacity;
    public final ForgeConfigSpec.IntValue potentiaToRFRatio;

    public final ForgeConfigSpec.IntValue expanderPowerTierOneCapacity;
    public final ForgeConfigSpec.IntValue expanderPowerTierTwoCapacity;
    public final ForgeConfigSpec.IntValue expanderPowerTierThreeCapacity;
    public final ForgeConfigSpec.IntValue expanderPowerTierFourCapacity;
    public final ForgeConfigSpec.IntValue expanderPowerTierFiveCapacity;

    public final ForgeConfigSpec.IntValue recyclerNegateChance;
    public final ForgeConfigSpec.IntValue recyclerAddChance;

    public final ForgeConfigSpec.BooleanValue canRocketsDestroyBlocks;
    public final ForgeConfigSpec.BooleanValue canGrenadesDestroyBlocks;
    public final ForgeConfigSpec.BooleanValue canRailgunDestroyBlocks;
    public final ForgeConfigSpec.BooleanValue canRocketsHurtEnderDragon;
    public final ForgeConfigSpec.BooleanValue canRocketsHome;

    public final ForgeConfigSpec.IntValue turretTargetSearchTicks;
    public final ForgeConfigSpec.DoubleValue turretSoundVolume;

    public final ForgeConfigSpec.BooleanValue useWhitelistForAmmo;
    public final ForgeConfigSpec.ConfigValue<String> stringAmmoAllowList;
    public final ForgeConfigSpec.ConfigValue<String> stringMobBlackList;

    ServerConfig(ForgeConfigSpec.Builder builder) {
        builder.comment("Turret Base Settings").push("turret_base");
        baseTierOne = new TurretBaseConfig(builder, "tier_one", 500, 50, 5, 20);
        baseTierTwo = new TurretBaseConfig(builder, "tier_two", 50000, 100, 10, 30);
        baseTierThree = new TurretBaseConfig(builder, "tier_three", 500000, 500, 20, 50);
        baseTierFour = new TurretBaseConfig(builder, "tier_four", 5000000, 2000, 50, 80);
        baseTierFive = new TurretBaseConfig(builder, "tier_five", 50000000, 10000, 100, 120);
        builder.pop();

        builder.comment("Turret Settings").push("turrets");
        disposableTurret = new TurretConfig(builder, "disposable", 10, 25, 2, 50, 2, 0.05D, true);
        potatoCannonTurret = new TurretConfig(builder, "potato_cannon", 15, 35, 3, 30, 10, 0.05D, true);
        machineGunTurret = new TurretConfig(builder, "machine_gun", 18, 8, 2, 30, 100, 0.06D, true);
        incendiaryTurret = new TurretConfig(builder, "incendiary", 12, 25, 2, 30, 250, 0.05D, true);
        grenadeTurret = new TurretConfig(builder, "grenade", 20, 40, 8, 30, 3000, 0.08D, true);
        relativisticTurret = new TurretConfig(builder, "relativistic", 20, 100, 0, 0, 5000, 0.0D, false);
        rocketTurret = new TurretConfig(builder, "rocket", 30, 30, 10, 10, 5000, 0.08D, true);
        teleporterTurret = new TurretConfig(builder, "teleporter", 20, 100, 0, 0, 15000, 0.0D, false);
        laserTurret = new TurretConfig(builder, "laser", 25, 10, 2, 10, 10000, 0.06D, false);
        railGunTurret = new TurretConfig(builder, "rail_gun", 30, 100, 25, 0, 25000, 0.10D, true);
        energyTurret = new TurretConfig(builder, "energy", 15, 40, 0, 0, 50, 0.0D, false);
        builder.pop();

        builder.comment("Upgrade Settings").push("upgrades");
        rangeUpgradeBoost = builder
                .comment("Range boost per upgrade (blocks)")
                .defineInRange("rangeUpgradeBoost", 2, 1, 20);
        fireRateUpgradeBoostPercentage = builder
                .comment("Fire rate boost percentage per upgrade")
                .defineInRange("fireRateUpgradeBoostPercentage", 0.10D, 0.01D, 0.50D);
        accuracyUpgradeBoost = builder
                .comment("Accuracy boost per upgrade")
                .defineInRange("accuracyUpgradeBoost", 0.2D, 0.01D, 1.0D);
        efficiencyUpgradeBoostPercentage = builder
                .comment("Efficiency boost percentage per upgrade")
                .defineInRange("efficiencyUpgradeBoostPercentage", 0.08D, 0.01D, 0.50D);
        builder.pop();

        builder.comment("Addon Settings").push("addons");
        solarPanelAddonGen = builder
                .comment("RF/t generated by solar panel addon")
                .defineInRange("solarPanelAddonGen", 10, 1, 1000);
        redstoneReactorAddonGen = builder
                .comment("RF/t generated by redstone reactor addon")
                .defineInRange("redstoneReactorAddonGen", 1550, 100, 100000);
        potentiaAddonCapacity = builder
                .comment("Potentia addon capacity (mB)")
                .defineInRange("potentiaAddonCapacity", 16000, 1000, 1000000);
        potentiaToRFRatio = builder
                .comment("RF per mB of potentia")
                .defineInRange("potentiaToRFRatio", 20, 1, 1000);
        recyclerNegateChance = builder
                .comment("Chance (%) for recycler to negate ammo consumption")
                .defineInRange("recyclerNegateChance", 25, 0, 100);
        recyclerAddChance = builder
                .comment("Chance (%) for recycler to add extra ammo")
                .defineInRange("recyclerAddChance", 5, 0, 50);
        builder.pop();

        builder.comment("Expander Settings").push("expanders");
        expanderPowerTierOneCapacity = builder
                .comment("Power expander tier 1 capacity (RF)")
                .defineInRange("expanderPowerTierOneCapacity", 50000, 1000, Integer.MAX_VALUE);
        expanderPowerTierTwoCapacity = builder
                .comment("Power expander tier 2 capacity (RF)")
                .defineInRange("expanderPowerTierTwoCapacity", 500000, 1000, Integer.MAX_VALUE);
        expanderPowerTierThreeCapacity = builder
                .comment("Power expander tier 3 capacity (RF)")
                .defineInRange("expanderPowerTierThreeCapacity", 5000000, 1000, Integer.MAX_VALUE);
        expanderPowerTierFourCapacity = builder
                .comment("Power expander tier 4 capacity (RF)")
                .defineInRange("expanderPowerTierFourCapacity", 50000000, 1000, Integer.MAX_VALUE);
        expanderPowerTierFiveCapacity = builder
                .comment("Power expander tier 5 capacity (RF)")
                .defineInRange("expanderPowerTierFiveCapacity", 500000000, 1000, Integer.MAX_VALUE);
        builder.pop();

        builder.comment("Destruction Settings").push("destruction");
        canRocketsDestroyBlocks = builder
                .comment("Whether rockets can destroy blocks")
                .define("canRocketsDestroyBlocks", false);
        canGrenadesDestroyBlocks = builder
                .comment("Whether grenades can destroy blocks")
                .define("canGrenadesDestroyBlocks", false);
        canRailgunDestroyBlocks = builder
                .comment("Whether railgun shots can destroy blocks")
                .define("canRailgunDestroyBlocks", false);
        canRocketsHurtEnderDragon = builder
                .comment("Whether rockets can hurt the Ender Dragon")
                .define("canRocketsHurtEnderDragon", true);
        canRocketsHome = builder
                .comment("Whether rockets home in on their target")
                .define("canRocketsHome", true);
        builder.pop();

        builder.comment("General Turret Settings").push("general_turret");
        turretTargetSearchTicks = builder
                .comment("Ticks between target search attempts")
                .defineInRange("turretTargetSearchTicks", 5, 1, 100);
        turretSoundVolume = builder
                .comment("Turret sound volume (0.0 - 1.0)")
                .defineInRange("turretSoundVolume", 1.0D, 0.0D, 1.0D);
        builder.pop();

        builder.comment("Ammo & Targeting Lists").push("lists");
        useWhitelistForAmmo = builder
                .comment("Use whitelist mode for disposable turret ammo (false = blacklist)")
                .define("useWhitelistForAmmo", false);
        stringAmmoAllowList = builder
                .comment("List of item IDs allowed/disallowed for disposable turret (comma separated)")
                .define("stringAmmoAllowList", "");
        stringMobBlackList = builder
                .comment("List of entity type IDs that turrets will never target (comma separated)")
                .define("stringMobBlackList", "minecraft:armor_stand,minecraft:item_frame");
        builder.pop();
    }

    public static final class TurretBaseConfig {
        public final ForgeConfigSpec.IntValue maxCharge;
        public final ForgeConfigSpec.IntValue maxIo;
        public final ForgeConfigSpec.IntValue blastResistance;
        public final ForgeConfigSpec.IntValue hardness;

        public TurretBaseConfig(ForgeConfigSpec.Builder builder, String tier, int defaultCharge, int defaultIo, int defaultBlast, int defaultHardness) {
            builder.push(tier);
            maxCharge = builder.comment("Max energy capacity (RF)").defineInRange("maxCharge", defaultCharge, 100, Integer.MAX_VALUE);
            maxIo = builder.comment("Max energy I/O (RF/t)").defineInRange("maxIo", defaultIo, 10, Integer.MAX_VALUE);
            blastResistance = builder.comment("Blast resistance").defineInRange("blastResistance", defaultBlast, 0, Integer.MAX_VALUE);
            hardness = builder.comment("Block hardness").defineInRange("hardness", defaultHardness, 0, Integer.MAX_VALUE);
            builder.pop();
        }
    }

    public static final class TurretConfig {
        public final ForgeConfigSpec.IntValue range;
        public final ForgeConfigSpec.IntValue fireRateCooldown;
        public final ForgeConfigSpec.IntValue damage;
        public final ForgeConfigSpec.IntValue accuracy;
        public final ForgeConfigSpec.IntValue powerUsage;
        public final ForgeConfigSpec.DoubleValue damageAmpBonus;
        public final ForgeConfigSpec.BooleanValue enabled;
        public final ForgeConfigSpec.BooleanValue requiresAmmo;

        public TurretConfig(ForgeConfigSpec.Builder builder, String name, int defaultRange, int defaultRof, int defaultDamage, int defaultAccuracy, int defaultPower, double defaultAmpBonus, boolean defaultRequiresAmmo) {
            builder.push(name);
            enabled = builder.comment("Enable this turret").define("enabled", true);
            range = builder.comment("Turret range (blocks)").defineInRange("range", defaultRange, 1, 100);
            fireRateCooldown = builder.comment("Fire rate cooldown (ticks between shots)").defineInRange("fireRateCooldown", defaultRof, 1, 200);
            damage = builder.comment("Damage per shot").defineInRange("damage", defaultDamage, 0, 1000);
            accuracy = builder.comment("Accuracy (0 = perfect, higher = less accurate)").defineInRange("accuracy", defaultAccuracy, 0, 100);
            powerUsage = builder.comment("Energy usage per shot (RF)").defineInRange("powerUsage", defaultPower, 0, Integer.MAX_VALUE);
            damageAmpBonus = builder.comment("Damage amp bonus per addon").defineInRange("damageAmpBonus", defaultAmpBonus, 0.0D, 1.0D);
            requiresAmmo = builder.comment("Whether this turret requires ammo items").define("requiresAmmo", defaultRequiresAmmo);
            builder.pop();
        }
    }
}
