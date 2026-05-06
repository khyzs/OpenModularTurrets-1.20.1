package com.khyzs.openmodularturrets.item;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.init.ModBlocks;
import com.khyzs.openmodularturrets.init.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(ResourceLocation.fromNamespaceAndPath("minecraft", "creative_mode_tab"), Reference.MOD_ID);

    public static final net.minecraftforge.registries.RegistryObject<CreativeModeTab> TAB =
            CREATIVE_MODE_TABS.register("openmodularturrets", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + Reference.MOD_ID))
                    .icon(() -> new ItemStack(ModItems.AMMO_ROCKET.get()))
                    .displayItems((params, output) -> {
                        output.accept(new ItemStack(ModBlocks.TURRET_BASE_TIER_1.get()));
                        output.accept(new ItemStack(ModBlocks.TURRET_BASE_TIER_2.get()));
                        output.accept(new ItemStack(ModBlocks.TURRET_BASE_TIER_3.get()));
                        output.accept(new ItemStack(ModBlocks.TURRET_BASE_TIER_4.get()));
                        output.accept(new ItemStack(ModBlocks.TURRET_BASE_TIER_5.get()));

                        output.accept(new ItemStack(ModBlocks.DISPOSABLE_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.POTATO_CANNON_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.MACHINE_GUN_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.INCENDIARY_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.GRENADE_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.RELATIVISTIC_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.ROCKET_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.TELEPORTER_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.LASER_TURRET.get()));
                        output.accept(new ItemStack(ModBlocks.RAIL_GUN_TURRET.get()));

                        output.accept(new ItemStack(ModBlocks.LEVER.get()));

                        output.accept(new ItemStack(ModBlocks.EXPANDER_INV_TIER_1.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_INV_TIER_2.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_INV_TIER_3.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_INV_TIER_4.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_INV_TIER_5.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_POWER_TIER_1.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_POWER_TIER_2.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_POWER_TIER_3.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_POWER_TIER_4.get()));
                        output.accept(new ItemStack(ModBlocks.EXPANDER_POWER_TIER_5.get()));

                        output.accept(new ItemStack(ModBlocks.BASE_ADDON_LOOT_DELETER.get()));
                        output.accept(new ItemStack(ModBlocks.BASE_ADDON_POTENTIA.get()));

                        output.accept(new ItemStack(ModItems.AMMO_BLAZING_CLAY.get()));
                        output.accept(new ItemStack(ModItems.AMMO_BULLET.get()));
                        output.accept(new ItemStack(ModItems.AMMO_FERRO_SLUG.get()));
                        output.accept(new ItemStack(ModItems.AMMO_GRENADE.get()));
                        output.accept(new ItemStack(ModItems.AMMO_ROCKET.get()));

                        output.accept(new ItemStack(ModItems.THROWABLE_BULLET.get()));
                        output.accept(new ItemStack(ModItems.THROWABLE_GRENADE.get()));

                        output.accept(new ItemStack(ModItems.UPGRADE_ACCURACY.get()));
                        output.accept(new ItemStack(ModItems.UPGRADE_EFFICIENCY.get()));
                        output.accept(new ItemStack(ModItems.UPGRADE_FIRE_RATE.get()));
                        output.accept(new ItemStack(ModItems.UPGRADE_RANGE.get()));
                        output.accept(new ItemStack(ModItems.UPGRADE_SCATTER_SHOT.get()));

                        output.accept(new ItemStack(ModItems.ADDON_CONCEALER.get()));
                        output.accept(new ItemStack(ModItems.ADDON_DAMAGE_AMP.get()));
                        output.accept(new ItemStack(ModItems.ADDON_FAKE_DROPS.get()));
                        output.accept(new ItemStack(ModItems.ADDON_POTENTIA.get()));
                        output.accept(new ItemStack(ModItems.ADDON_RECYCLER.get()));
                        output.accept(new ItemStack(ModItems.ADDON_REDSTONE_REACTOR.get()));
                        output.accept(new ItemStack(ModItems.ADDON_SERIAL_PORT.get()));
                        output.accept(new ItemStack(ModItems.ADDON_SOLAR_PANEL.get()));

                        output.accept(new ItemStack(ModItems.SENSOR_TIER_1.get()));
                        output.accept(new ItemStack(ModItems.SENSOR_TIER_2.get()));
                        output.accept(new ItemStack(ModItems.SENSOR_TIER_3.get()));
                        output.accept(new ItemStack(ModItems.SENSOR_TIER_4.get()));
                        output.accept(new ItemStack(ModItems.SENSOR_TIER_5.get()));
                        output.accept(new ItemStack(ModItems.CHAMBER_TIER_1.get()));
                        output.accept(new ItemStack(ModItems.CHAMBER_TIER_2.get()));
                        output.accept(new ItemStack(ModItems.CHAMBER_TIER_3.get()));
                        output.accept(new ItemStack(ModItems.CHAMBER_TIER_4.get()));
                        output.accept(new ItemStack(ModItems.CHAMBER_TIER_5.get()));
                        output.accept(new ItemStack(ModItems.BARREL_TIER_1.get()));
                        output.accept(new ItemStack(ModItems.BARREL_TIER_2.get()));
                        output.accept(new ItemStack(ModItems.BARREL_TIER_3.get()));
                        output.accept(new ItemStack(ModItems.BARREL_TIER_4.get()));
                        output.accept(new ItemStack(ModItems.BARREL_TIER_5.get()));
                        output.accept(new ItemStack(ModItems.IO_BUS.get()));
                        output.accept(new ItemStack(ModItems.MEMORY_CARD.get()));
                    })
                    .build());

    public static void register() {
    }
}
