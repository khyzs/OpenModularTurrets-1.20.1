package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.tileentity.BlockEntityBaseAddon;
import com.khyzs.openmodularturrets.tileentity.BlockEntityExpander;
import com.khyzs.openmodularturrets.tileentity.BlockEntityLever;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.*;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class ModBlockEntities {
    private static final Registrate REGISTRATE = ModRegistries.get();

    public static final BlockEntityEntry<BlockEntityTurretBase> TURRET_BASE = REGISTRATE
            .blockEntity(Reference.Blocks.TURRET_BASE, BlockEntityTurretBase::new)
            .validBlock(() -> ModBlocks.TURRET_BASE_TIER_1.get())
            .validBlock(() -> ModBlocks.TURRET_BASE_TIER_2.get())
            .validBlock(() -> ModBlocks.TURRET_BASE_TIER_3.get())
            .validBlock(() -> ModBlocks.TURRET_BASE_TIER_4.get())
            .validBlock(() -> ModBlocks.TURRET_BASE_TIER_5.get())
            .register();

    public static final BlockEntityEntry<BlockEntityDisposableTurret> DISPOSABLE_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.DISPOSABLE_TURRET, BlockEntityDisposableTurret::new)
            .validBlock(() -> ModBlocks.DISPOSABLE_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityPotatoCannonTurret> POTATO_CANNON_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.POTATO_CANNON_TURRET, BlockEntityPotatoCannonTurret::new)
            .validBlock(() -> ModBlocks.POTATO_CANNON_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityGunTurret> MACHINE_GUN_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.GUN_TURRET, BlockEntityGunTurret::new)
            .validBlock(() -> ModBlocks.MACHINE_GUN_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityIncendiaryTurret> INCENDIARY_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.INCENDIARY_TURRET, BlockEntityIncendiaryTurret::new)
            .validBlock(() -> ModBlocks.INCENDIARY_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityGrenadeTurret> GRENADE_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.GRENADE_TURRET, BlockEntityGrenadeTurret::new)
            .validBlock(() -> ModBlocks.GRENADE_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityRelativisticTurret> RELATIVISTIC_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.RELATIVISTIC_TURRET, BlockEntityRelativisticTurret::new)
            .validBlock(() -> ModBlocks.RELATIVISTIC_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityRocketTurret> ROCKET_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.ROCKET_TURRET, BlockEntityRocketTurret::new)
            .validBlock(() -> ModBlocks.ROCKET_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityTeleporterTurret> TELEPORTER_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.TELEPORTER_TURRET, BlockEntityTeleporterTurret::new)
            .validBlock(() -> ModBlocks.TELEPORTER_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityLaserTurret> LASER_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.LASER_TURRET, BlockEntityLaserTurret::new)
            .validBlock(() -> ModBlocks.LASER_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityRailGunTurret> RAIL_GUN_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.RAIL_GUN_TURRET, BlockEntityRailGunTurret::new)
            .validBlock(() -> ModBlocks.RAIL_GUN_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityEnergyTurret> ENERGY_TURRET = REGISTRATE
            .blockEntity(Reference.Blocks.ENERGY_TURRET, BlockEntityEnergyTurret::new)
            .validBlock(() -> ModBlocks.ENERGY_TURRET.get())
            .register();

    public static final BlockEntityEntry<BlockEntityLever> LEVER = REGISTRATE
            .blockEntity("lever", BlockEntityLever::new)
            .validBlock(() -> ModBlocks.LEVER.get())
            .register();

    public static final BlockEntityEntry<BlockEntityExpander> EXPANDER = REGISTRATE
            .blockEntity(Reference.Blocks.EXPANDER, BlockEntityExpander::new)
            .validBlock(() -> ModBlocks.EXPANDER_INV_TIER_1.get())
            .validBlock(() -> ModBlocks.EXPANDER_INV_TIER_2.get())
            .validBlock(() -> ModBlocks.EXPANDER_INV_TIER_3.get())
            .validBlock(() -> ModBlocks.EXPANDER_INV_TIER_4.get())
            .validBlock(() -> ModBlocks.EXPANDER_INV_TIER_5.get())
            .validBlock(() -> ModBlocks.EXPANDER_POWER_TIER_1.get())
            .validBlock(() -> ModBlocks.EXPANDER_POWER_TIER_2.get())
            .validBlock(() -> ModBlocks.EXPANDER_POWER_TIER_3.get())
            .validBlock(() -> ModBlocks.EXPANDER_POWER_TIER_4.get())
            .validBlock(() -> ModBlocks.EXPANDER_POWER_TIER_5.get())
            .register();

    public static final BlockEntityEntry<BlockEntityBaseAddon> BASE_ADDON = REGISTRATE
            .blockEntity(Reference.Blocks.BASE_ADDON, BlockEntityBaseAddon::new)
            .validBlock(() -> ModBlocks.BASE_ADDON_LOOT_DELETER.get())
            .validBlock(() -> ModBlocks.BASE_ADDON_POTENTIA.get())
            .register();

    public static void register() {
    }
}
