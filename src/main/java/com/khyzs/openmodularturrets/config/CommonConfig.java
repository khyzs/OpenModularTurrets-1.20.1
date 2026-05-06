package com.khyzs.openmodularturrets.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class CommonConfig {
    public final ForgeConfigSpec.BooleanValue turretBreakable;
    public final ForgeConfigSpec.BooleanValue turretDamageTrustedPlayers;
    public final ForgeConfigSpec.BooleanValue globalCanTargetPlayers;
    public final ForgeConfigSpec.BooleanValue globalCanTargetNeutrals;
    public final ForgeConfigSpec.BooleanValue globalCanTargetMobs;
    public final ForgeConfigSpec.BooleanValue doTurretKillsDropMobLoot;
    public final ForgeConfigSpec.BooleanValue doLootAddonsOverrideMobLootSetting;
    public final ForgeConfigSpec.BooleanValue allowBaseCamo;
    public final ForgeConfigSpec.BooleanValue turretAlarmSound;
    public final ForgeConfigSpec.BooleanValue turretWarnMessage;

    public final ForgeConfigSpec.IntValue turretTargetSearchTicks;
    public final ForgeConfigSpec.IntValue turretWarningDistance;

    public final ForgeConfigSpec.DoubleValue turretSoundVolume;

    CommonConfig(ForgeConfigSpec.Builder builder) {
        builder.comment("General Settings").push("general");

        turretBreakable = builder
                .comment("Whether turrets can be broken by players")
                .define("turretBreakable", false);

        turretDamageTrustedPlayers = builder
                .comment("Whether turrets can damage trusted players")
                .define("turretDamageTrustedPlayers", false);

        globalCanTargetPlayers = builder
                .comment("Whether turrets can target players globally")
                .define("globalCanTargetPlayers", true);

        globalCanTargetNeutrals = builder
                .comment("Whether turrets can target neutral mobs globally")
                .define("globalCanTargetNeutrals", false);

        globalCanTargetMobs = builder
                .comment("Whether turrets can target hostile mobs globally")
                .define("globalCanTargetMobs", true);

        doTurretKillsDropMobLoot = builder
                .comment("Whether mobs killed by turrets drop loot")
                .define("doTurretKillsDropMobLoot", true);

        doLootAddonsOverrideMobLootSetting = builder
                .comment("Whether loot addons override the mob loot drop setting")
                .define("doLootAddonsOverrideMobLootSetting", true);

        allowBaseCamo = builder
                .comment("Whether turret bases can be camouflaged")
                .define("allowBaseCamo", true);

        turretAlarmSound = builder
                .comment("Whether turrets play alarm sounds when targeting")
                .define("turretAlarmSound", true);

        turretWarnMessage = builder
                .comment("Whether turrets send warning messages to players")
                .define("turretWarnMessage", true);

        turretTargetSearchTicks = builder
                .comment("How often (in ticks) turrets search for targets")
                .defineInRange("turretTargetSearchTicks", 5, 1, 100);

        turretWarningDistance = builder
                .comment("Distance at which turrets warn players")
                .defineInRange("turretWarningDistance", 10, 1, 50);

        turretSoundVolume = builder
                .comment("Volume of turret sounds (0.0 - 1.0)")
                .defineInRange("turretSoundVolume", 0.5D, 0.0D, 1.0D);

        builder.pop();
    }
}
