package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.item.*;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.ItemEntry;

public class ModItems {
    private static final Registrate REGISTRATE = ModRegistries.get();

    // 弹药物品
    public static final ItemEntry<AmmoItem> AMMO_BLAZING_CLAY = REGISTRATE
            .item(Reference.Items.AMMO_BLAZING_CLAY, props -> new AmmoItem(AmmoItem.AmmoType.BLAZING_CLAY, props))
            .register();

    public static final ItemEntry<AmmoItem> AMMO_BULLET = REGISTRATE
            .item(Reference.Items.AMMO_BULLET, props -> new AmmoItem(AmmoItem.AmmoType.BULLET, props))
            .register();

    public static final ItemEntry<AmmoItem> AMMO_FERRO_SLUG = REGISTRATE
            .item(Reference.Items.AMMO_FERRO_SLUG, props -> new AmmoItem(AmmoItem.AmmoType.FERRO_SLUG, props))
            .register();

    public static final ItemEntry<AmmoItem> AMMO_GRENADE = REGISTRATE
            .item(Reference.Items.AMMO_GRENADE, props -> new AmmoItem(AmmoItem.AmmoType.GRENADE, props))
            .register();

    public static final ItemEntry<AmmoItem> AMMO_ROCKET = REGISTRATE
            .item(Reference.Items.AMMO_ROCKET, props -> new AmmoItem(AmmoItem.AmmoType.ROCKET, props))
            .register();

    // 升级物品
    public static final ItemEntry<UpgradeItem> UPGRADE_ACCURACY = REGISTRATE
            .item(Reference.Items.UPGRADE_ACCURACY, props -> new UpgradeItem(UpgradeItem.UpgradeType.ACCURACY, props))
            .register();

    public static final ItemEntry<UpgradeItem> UPGRADE_EFFICIENCY = REGISTRATE
            .item(Reference.Items.UPGRADE_EFFICIENCY, props -> new UpgradeItem(UpgradeItem.UpgradeType.EFFICIENCY, props))
            .register();

    public static final ItemEntry<UpgradeItem> UPGRADE_FIRE_RATE = REGISTRATE
            .item(Reference.Items.UPGRADE_FIRE_RATE, props -> new UpgradeItem(UpgradeItem.UpgradeType.FIRE_RATE, props))
            .register();

    public static final ItemEntry<UpgradeItem> UPGRADE_RANGE = REGISTRATE
            .item(Reference.Items.UPGRADE_RANGE, props -> new UpgradeItem(UpgradeItem.UpgradeType.RANGE, props))
            .register();

    public static final ItemEntry<UpgradeItem> UPGRADE_SCATTER_SHOT = REGISTRATE
            .item(Reference.Items.UPGRADE_SCATTER_SHOT, props -> new UpgradeItem(UpgradeItem.UpgradeType.SCATTER_SHOT, props))
            .register();

    // 附加组件物品
    public static final ItemEntry<AddonItem> ADDON_CONCEALER = REGISTRATE
            .item(Reference.Items.ADDON_CONCEALER, props -> new AddonItem(AddonItem.AddonType.CONCEALER, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_DAMAGE_AMP = REGISTRATE
            .item(Reference.Items.ADDON_DAMAGE_AMP, props -> new AddonItem(AddonItem.AddonType.DAMAGE_AMP, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_FAKE_DROPS = REGISTRATE
            .item(Reference.Items.ADDON_FAKE_DROPS, props -> new AddonItem(AddonItem.AddonType.FAKE_DROPS, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_POTENTIA = REGISTRATE
            .item(Reference.Items.ADDON_POTENTIA, props -> new AddonItem(AddonItem.AddonType.POTENTIA, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_RECYCLER = REGISTRATE
            .item(Reference.Items.ADDON_RECYCLER, props -> new AddonItem(AddonItem.AddonType.RECYCLER, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_REDSTONE_REACTOR = REGISTRATE
            .item(Reference.Items.ADDON_REDSTONE_REACTOR, props -> new AddonItem(AddonItem.AddonType.REDSTONE_REACTOR, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_SERIAL_PORT = REGISTRATE
            .item(Reference.Items.ADDON_SERIAL_PORT, props -> new AddonItem(AddonItem.AddonType.SERIAL_PORT, props))
            .register();

    public static final ItemEntry<AddonItem> ADDON_SOLAR_PANEL = REGISTRATE
            .item(Reference.Items.ADDON_SOLAR_PANEL, props -> new AddonItem(AddonItem.AddonType.SOLAR_PANEL, props))
            .register();

    // 中间产物 - 传感器
    public static final ItemEntry<IntermediateItem> SENSOR_TIER_1 = REGISTRATE
            .item("sensor_tier_one", props -> new IntermediateItem(IntermediateItem.IntermediateType.SENSOR, 1, props))
            .register();

    public static final ItemEntry<IntermediateItem> SENSOR_TIER_2 = REGISTRATE
            .item("sensor_tier_two", props -> new IntermediateItem(IntermediateItem.IntermediateType.SENSOR, 2, props))
            .register();

    public static final ItemEntry<IntermediateItem> SENSOR_TIER_3 = REGISTRATE
            .item("sensor_tier_three", props -> new IntermediateItem(IntermediateItem.IntermediateType.SENSOR, 3, props))
            .register();

    public static final ItemEntry<IntermediateItem> SENSOR_TIER_4 = REGISTRATE
            .item("sensor_tier_four", props -> new IntermediateItem(IntermediateItem.IntermediateType.SENSOR, 4, props))
            .register();

    public static final ItemEntry<IntermediateItem> SENSOR_TIER_5 = REGISTRATE
            .item("sensor_tier_five", props -> new IntermediateItem(IntermediateItem.IntermediateType.SENSOR, 5, props))
            .register();

    // 中间产物 - 弹膛
    public static final ItemEntry<IntermediateItem> CHAMBER_TIER_1 = REGISTRATE
            .item("chamber_tier_one", props -> new IntermediateItem(IntermediateItem.IntermediateType.CHAMBER, 1, props))
            .register();

    public static final ItemEntry<IntermediateItem> CHAMBER_TIER_2 = REGISTRATE
            .item("chamber_tier_two", props -> new IntermediateItem(IntermediateItem.IntermediateType.CHAMBER, 2, props))
            .register();

    public static final ItemEntry<IntermediateItem> CHAMBER_TIER_3 = REGISTRATE
            .item("chamber_tier_three", props -> new IntermediateItem(IntermediateItem.IntermediateType.CHAMBER, 3, props))
            .register();

    public static final ItemEntry<IntermediateItem> CHAMBER_TIER_4 = REGISTRATE
            .item("chamber_tier_four", props -> new IntermediateItem(IntermediateItem.IntermediateType.CHAMBER, 4, props))
            .register();

    public static final ItemEntry<IntermediateItem> CHAMBER_TIER_5 = REGISTRATE
            .item("chamber_tier_five", props -> new IntermediateItem(IntermediateItem.IntermediateType.CHAMBER, 5, props))
            .register();

    // 中间产物 - 炮管
    public static final ItemEntry<IntermediateItem> BARREL_TIER_1 = REGISTRATE
            .item("barrel_tier_one", props -> new IntermediateItem(IntermediateItem.IntermediateType.BARREL, 1, props))
            .register();

    public static final ItemEntry<IntermediateItem> BARREL_TIER_2 = REGISTRATE
            .item("barrel_tier_two", props -> new IntermediateItem(IntermediateItem.IntermediateType.BARREL, 2, props))
            .register();

    public static final ItemEntry<IntermediateItem> BARREL_TIER_3 = REGISTRATE
            .item("barrel_tier_three", props -> new IntermediateItem(IntermediateItem.IntermediateType.BARREL, 3, props))
            .register();

    public static final ItemEntry<IntermediateItem> BARREL_TIER_4 = REGISTRATE
            .item("barrel_tier_four", props -> new IntermediateItem(IntermediateItem.IntermediateType.BARREL, 4, props))
            .register();

    public static final ItemEntry<IntermediateItem> BARREL_TIER_5 = REGISTRATE
            .item("barrel_tier_five", props -> new IntermediateItem(IntermediateItem.IntermediateType.BARREL, 5, props))
            .register();

    // 中间产物 - IO总线
    public static final ItemEntry<IntermediateItem> IO_BUS = REGISTRATE
            .item("io_bus", props -> new IntermediateItem(IntermediateItem.IntermediateType.IO_BUS, 0, props))
            .register();

    // 可使用物品 - 记忆卡
    public static final ItemEntry<MemoryCardItem> MEMORY_CARD = REGISTRATE
            .item(Reference.Items.MEMORY_CARD, MemoryCardItem::new)
            .register();

    // 可投掷物品
    public static final ItemEntry<ThrowableBulletItem> THROWABLE_BULLET = REGISTRATE
            .item("throwable_bullet", ThrowableBulletItem::new)
            .register();

    public static final ItemEntry<ThrowableGrenadeItem> THROWABLE_GRENADE = REGISTRATE
            .item("throwable_grenade", ThrowableGrenadeItem::new)
            .register();

    public static void register() {
    }
}
