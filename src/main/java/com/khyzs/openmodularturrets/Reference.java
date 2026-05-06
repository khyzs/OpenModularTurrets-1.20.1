package com.khyzs.openmodularturrets;

import net.minecraft.resources.ResourceLocation;

public final class Reference {
    public static final String MOD_ID = "openmodularturrets";

    private Reference() {
    }

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static class Blocks {
        public static final String TURRET_BASE = "turret_base";
        public static final String DISPOSABLE_TURRET = "disposable_item_turret";
        public static final String ROCKET_TURRET = "rocket_turret";
        public static final String GUN_TURRET = "machine_gun_turret";
        public static final String GRENADE_TURRET = "grenade_turret";
        public static final String LASER_TURRET = "laser_turret";
        public static final String POTATO_CANNON_TURRET = "potato_cannon_turret";
        public static final String INCENDIARY_TURRET = "incendiary_turret";
        public static final String RELATIVISTIC_TURRET = "relativistic_turret";
        public static final String TELEPORTER_TURRET = "teleporter_turret";
        public static final String RAIL_GUN_TURRET = "rail_gun_turret";
        public static final String ENERGY_TURRET = "energy_turret";
        public static final String LEVER = "lever_block";
        public static final String EXPANDER = "expander";
        public static final String BASE_ADDON = "base_addon";

        private Blocks() {
        }
    }

    public static class Items {
        public static final String AMMO_BULLET = "ammo_bullet";
        public static final String AMMO_GRENADE = "ammo_grenade";
        public static final String AMMO_ROCKET = "ammo_rocket";
        public static final String AMMO_FERRO_SLUG = "ammo_ferro_slug";
        public static final String AMMO_BLAZING_CLAY = "ammo_blazing_clay";
        public static final String MEMORY_CARD = "memory_card";
        public static final String UPGRADE_FIRE_RATE = "upgrade_fire_rate";
        public static final String UPGRADE_EFFICIENCY = "upgrade_efficiency";
        public static final String UPGRADE_RANGE = "upgrade_range";
        public static final String UPGRADE_ACCURACY = "upgrade_accuracy";
        public static final String UPGRADE_SCATTER_SHOT = "upgrade_scatter_shot";
        public static final String ADDON_REDSTONE_REACTOR = "addon_redstone_reactor";
        public static final String ADDON_DAMAGE_AMP = "addon_damage_amp";
        public static final String ADDON_SOLAR_PANEL = "addon_solar_panel";
        public static final String ADDON_POTENTIA = "addon_potentia";
        public static final String ADDON_SERIAL_PORT = "addon_serial_port";
        public static final String ADDON_RECYCLER = "addon_recycler";
        public static final String ADDON_CONCEALER = "addon_concealer";
        public static final String ADDON_FAKE_DROPS = "addon_fake_drops";
        public static final String INTERMEDIATE_TIERED = "intermediate_tiered";
        public static final String INTERMEDIATE_REGULAR = "intermediate_regular";

        private Items() {
        }
    }

    public static class Textures {
        public static final String GUI_TURRET_BASE_T1 = "textures/gui/turret_base_tier_one.png";
        public static final String GUI_TURRET_BASE_T2 = "textures/gui/turret_base_tier_two.png";
        public static final String GUI_TURRET_BASE_T3 = "textures/gui/turret_base_tier_three.png";
        public static final String GUI_TURRET_BASE_T4 = "textures/gui/turret_base_tier_four.png";
        public static final String GUI_TURRET_BASE_T5 = "textures/gui/turret_base_tier_five.png";
        public static final String GUI_CONFIGURE = "textures/gui/configure.png";

        private Textures() {
        }
    }
}
