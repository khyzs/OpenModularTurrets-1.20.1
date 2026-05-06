package com.khyzs.openmodularturrets.datagen;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.init.ModBlocks;
import com.khyzs.openmodularturrets.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.Tags;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {
    private static final Ingredient INGOT_IRON = Ingredient.of(Tags.Items.INGOTS_IRON);
    private static final Ingredient INGOT_GOLD = Ingredient.of(Tags.Items.INGOTS_GOLD);
    private static final Ingredient DUST_REDSTONE = Ingredient.of(Tags.Items.DUSTS_REDSTONE);
    private static final Ingredient GLASS = Ingredient.of(Tags.Items.GLASS);

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
        registerTurretBaseRecipes(writer);
        registerIntermediateRecipes(writer);
        registerAmmoRecipes(writer);
        registerUpgradeRecipes(writer);
        registerAddonRecipes(writer);
        registerTurretHeadRecipes(writer);
        registerExpanderRecipes(writer);
        registerLeverRecipe(writer);
        registerBaseAddonRecipes(writer);
    }

    private void registerTurretBaseRecipes(Consumer<FinishedRecipe> writer) {
        registerBaseRecipe(writer, ModBlocks.TURRET_BASE_TIER_1.get(), INGOT_IRON, ModItems.SENSOR_TIER_1.get(), ModItems.CHAMBER_TIER_1.get(), "base_t1");
        registerBaseRecipe(writer, ModBlocks.TURRET_BASE_TIER_2.get(), INGOT_GOLD, ModItems.SENSOR_TIER_2.get(), ModItems.CHAMBER_TIER_2.get(), "base_t2");
        registerBaseRecipe(writer, ModBlocks.TURRET_BASE_TIER_3.get(), Ingredient.of(Items.DIAMOND), ModItems.SENSOR_TIER_3.get(), ModItems.CHAMBER_TIER_3.get(), "base_t3");
        registerBaseRecipe(writer, ModBlocks.TURRET_BASE_TIER_4.get(), Ingredient.of(Items.EMERALD), ModItems.SENSOR_TIER_4.get(), ModItems.CHAMBER_TIER_4.get(), "base_t4");
        registerBaseRecipe(writer, ModBlocks.TURRET_BASE_TIER_5.get(), Ingredient.of(Items.NETHERITE_INGOT), ModItems.SENSOR_TIER_5.get(), ModItems.CHAMBER_TIER_5.get(), "base_t5");
    }

    private void registerBaseRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, ItemLike sensor, ItemLike chamber, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("ISI").pattern("SCS").pattern("IOI")
                .define('I', ingot).define('S', sensor).define('C', chamber).define('O', ModItems.IO_BUS.get())
                .unlockedBy("has_sensor", has(sensor))
                .save(writer, Reference.MOD_ID + ":" + name);
    }

    private void registerIntermediateRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.IO_BUS.get())
                .pattern("RIR").pattern("RGR").pattern("RIR")
                .define('R', DUST_REDSTONE).define('I', INGOT_IRON).define('G', GLASS)
                .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE)).save(writer);

        registerSensorRecipe(writer, ModItems.SENSOR_TIER_1.get(), INGOT_IRON, null, "sensor_t1");
        registerSensorRecipe(writer, ModItems.SENSOR_TIER_2.get(), INGOT_GOLD, null, "sensor_t2");
        registerSensorRecipe(writer, ModItems.SENSOR_TIER_3.get(), INGOT_GOLD, Items.DIAMOND, "sensor_t3");
        registerSensorRecipe(writer, ModItems.SENSOR_TIER_4.get(), Ingredient.of(Items.DIAMOND), Items.EMERALD, "sensor_t4");
        registerSensorRecipe(writer, ModItems.SENSOR_TIER_5.get(), Ingredient.of(Items.EMERALD), Items.NETHERITE_INGOT, "sensor_t5");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CHAMBER_TIER_1.get())
                .pattern("IRI").pattern("R R").pattern("IRI")
                .define('I', INGOT_IRON).define('R', DUST_REDSTONE)
                .unlockedBy("has_io_bus", has(ModItems.IO_BUS.get())).save(writer);

        registerChamberRecipe(writer, ModItems.CHAMBER_TIER_2.get(), INGOT_GOLD, "chamber_t2");
        registerChamberRecipe(writer, ModItems.CHAMBER_TIER_3.get(), Ingredient.of(Items.DIAMOND), "chamber_t3");
        registerChamberRecipe(writer, ModItems.CHAMBER_TIER_4.get(), Ingredient.of(Items.EMERALD), "chamber_t4");
        registerChamberRecipe(writer, ModItems.CHAMBER_TIER_5.get(), Ingredient.of(Items.NETHERITE_INGOT), "chamber_t5");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.BARREL_TIER_1.get())
                .pattern("I I").pattern("I I").pattern("IRI")
                .define('I', INGOT_IRON).define('R', DUST_REDSTONE)
                .unlockedBy("has_chamber", has(ModItems.CHAMBER_TIER_1.get())).save(writer);

        registerBarrelRecipe(writer, ModItems.BARREL_TIER_2.get(), INGOT_GOLD, "barrel_t2");
        registerBarrelRecipe(writer, ModItems.BARREL_TIER_3.get(), Ingredient.of(Items.DIAMOND), "barrel_t3");
        registerBarrelRecipe(writer, ModItems.BARREL_TIER_4.get(), Ingredient.of(Items.EMERALD), "barrel_t4");
        registerBarrelRecipe(writer, ModItems.BARREL_TIER_5.get(), Ingredient.of(Items.NETHERITE_INGOT), "barrel_t5");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MEMORY_CARD.get())
                .pattern(" R ").pattern("IGI").pattern(" I ")
                .define('R', DUST_REDSTONE).define('I', INGOT_IRON).define('G', GLASS)
                .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE)).save(writer);
    }

    private void registerSensorRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, @Nullable ItemLike centerItem, String name) {
        if (centerItem != null) {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                    .pattern(" R ").pattern("RCR").pattern(" I ")
                    .define('R', DUST_REDSTONE).define('C', centerItem).define('I', ingot)
                    .unlockedBy("has_item", has(centerItem))
                    .save(writer, Reference.MOD_ID + ":" + name);
        } else {
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                    .pattern(" R ").pattern("RIR").pattern(" I ")
                    .define('R', DUST_REDSTONE).define('I', ingot)
                    .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE))
                    .save(writer, Reference.MOD_ID + ":" + name);
        }
    }

    private void registerChamberRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("IRI").pattern("R R").pattern("IRI")
                .define('I', ingot).define('R', DUST_REDSTONE)
                .unlockedBy("has_io_bus", has(ModItems.IO_BUS.get()))
                .save(writer, Reference.MOD_ID + ":" + name);
    }

    private void registerBarrelRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("I I").pattern("I I").pattern("IRI")
                .define('I', ingot).define('R', DUST_REDSTONE)
                .unlockedBy("has_chamber", has(ModItems.CHAMBER_TIER_1.get()))
                .save(writer, Reference.MOD_ID + ":" + name);
    }

    private void registerAmmoRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMMO_BULLET.get(), 8)
                .pattern(" I ").pattern("IGI").pattern(" I ")
                .define('I', INGOT_IRON).define('G', Items.GUNPOWDER)
                .unlockedBy("has_gunpowder", has(Items.GUNPOWDER)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMMO_GRENADE.get(), 4)
                .pattern("IGI").pattern("GTG").pattern("IGI")
                .define('I', INGOT_IRON).define('G', Items.GUNPOWDER).define('T', Items.TNT)
                .unlockedBy("has_tnt", has(Items.TNT)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMMO_ROCKET.get(), 4)
                .pattern(" I ").pattern("GTG").pattern(" I ")
                .define('I', INGOT_IRON).define('G', Items.GUNPOWDER).define('T', Items.TNT)
                .unlockedBy("has_tnt", has(Items.TNT)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMMO_FERRO_SLUG.get(), 4)
                .pattern(" I ").pattern("IFI").pattern(" I ")
                .define('I', INGOT_IRON).define('F', Items.BLAZE_ROD)
                .unlockedBy("has_blaze_rod", has(Items.BLAZE_ROD)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AMMO_BLAZING_CLAY.get(), 4)
                .pattern("BCB").pattern("CGC").pattern("BCB")
                .define('B', Items.BLAZE_POWDER).define('C', Items.CLAY_BALL).define('G', Items.GUNPOWDER)
                .unlockedBy("has_blaze_powder", has(Items.BLAZE_POWDER)).save(writer);
    }

    private void registerUpgradeRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_ACCURACY.get())
                .pattern("RQR").pattern("QDQ").pattern("RQR")
                .define('R', DUST_REDSTONE).define('Q', Items.QUARTZ).define('D', Items.DIAMOND)
                .unlockedBy("has_quartz", has(Items.QUARTZ)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_EFFICIENCY.get())
                .pattern("RGR").pattern("GDG").pattern("RGR")
                .define('R', DUST_REDSTONE).define('G', Items.GOLD_INGOT).define('D', Items.DIAMOND)
                .unlockedBy("has_gold", has(Items.GOLD_INGOT)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_FIRE_RATE.get())
                .pattern("RBR").pattern("BDB").pattern("RBR")
                .define('R', DUST_REDSTONE).define('B', Items.BLAZE_POWDER).define('D', Items.DIAMOND)
                .unlockedBy("has_blaze", has(Items.BLAZE_POWDER)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_RANGE.get())
                .pattern("RER").pattern("EDE").pattern("RER")
                .define('R', DUST_REDSTONE).define('E', Items.ENDER_PEARL).define('D', Items.DIAMOND)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.UPGRADE_SCATTER_SHOT.get())
                .pattern("RIR").pattern("IDI").pattern("RIR")
                .define('R', DUST_REDSTONE).define('I', INGOT_IRON).define('D', Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(writer);
    }

    private void registerAddonRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_SOLAR_PANEL.get())
                .pattern("GGG").pattern("QLQ").pattern("III")
                .define('G', GLASS).define('Q', Items.QUARTZ).define('L', Items.BLUE_DYE).define('I', INGOT_IRON)
                .unlockedBy("has_quartz", has(Items.QUARTZ)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_REDSTONE_REACTOR.get())
                .pattern("IRI").pattern("RFR").pattern("IRI")
                .define('I', INGOT_IRON).define('R', DUST_REDSTONE).define('F', Items.BLAST_FURNACE)
                .unlockedBy("has_blast_furnace", has(Items.BLAST_FURNACE)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_DAMAGE_AMP.get())
                .pattern("IBI").pattern("BDB").pattern("IBI")
                .define('I', INGOT_IRON).define('B', Items.BLAZE_POWDER).define('D', Items.DIAMOND)
                .unlockedBy("has_blaze", has(Items.BLAZE_POWDER)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_CONCEALER.get())
                .pattern("IEI").pattern("EPE").pattern("IEI")
                .define('I', INGOT_IRON).define('E', Items.ENDER_PEARL).define('P', Items.GLASS_PANE)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_RECYCLER.get())
                .pattern("IHI").pattern("HCH").pattern("IHI")
                .define('I', INGOT_IRON).define('H', Items.HOPPER).define('C', Items.CHEST)
                .unlockedBy("has_hopper", has(Items.HOPPER)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_FAKE_DROPS.get())
                .pattern("IEI").pattern("ESE").pattern("IEI")
                .define('I', INGOT_IRON).define('E', Items.EMERALD).define('S', Items.NETHER_STAR)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_POTENTIA.get())
                .pattern("IPI").pattern("PGP").pattern("IPI")
                .define('I', INGOT_GOLD).define('P', Items.BLAZE_POWDER).define('G', Items.GHAST_TEAR)
                .unlockedBy("has_ghast_tear", has(Items.GHAST_TEAR)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ADDON_SERIAL_PORT.get())
                .pattern("IRI").pattern("ROR").pattern("IRI")
                .define('I', INGOT_IRON).define('R', DUST_REDSTONE).define('O', ModItems.IO_BUS.get())
                .unlockedBy("has_io_bus", has(ModItems.IO_BUS.get())).save(writer);
    }

    private void registerTurretHeadRecipes(Consumer<FinishedRecipe> writer) {
        registerTurretHeadRecipe(writer, ModBlocks.DISPOSABLE_TURRET.get(), INGOT_IRON, ModItems.BARREL_TIER_1.get(), ModItems.CHAMBER_TIER_1.get(), "disposable_turret");
        registerTurretHeadRecipe(writer, ModBlocks.POTATO_CANNON_TURRET.get(), INGOT_IRON, ModItems.BARREL_TIER_1.get(), ModItems.CHAMBER_TIER_2.get(), "potato_turret");
        registerTurretHeadRecipe(writer, ModBlocks.MACHINE_GUN_TURRET.get(), INGOT_IRON, ModItems.BARREL_TIER_2.get(), ModItems.CHAMBER_TIER_2.get(), "machine_gun_turret");
        registerTurretHeadRecipe(writer, ModBlocks.INCENDIARY_TURRET.get(), INGOT_GOLD, ModItems.BARREL_TIER_2.get(), ModItems.CHAMBER_TIER_3.get(), "incendiary_turret");
        registerTurretHeadRecipe(writer, ModBlocks.GRENADE_TURRET.get(), INGOT_GOLD, ModItems.BARREL_TIER_3.get(), ModItems.CHAMBER_TIER_3.get(), "grenade_turret");
        registerTurretHeadRecipe(writer, ModBlocks.LASER_TURRET.get(), Ingredient.of(Items.DIAMOND), ModItems.BARREL_TIER_3.get(), ModItems.CHAMBER_TIER_4.get(), "laser_turret");
        registerTurretHeadRecipe(writer, ModBlocks.ROCKET_TURRET.get(), Ingredient.of(Items.DIAMOND), ModItems.BARREL_TIER_4.get(), ModItems.CHAMBER_TIER_4.get(), "rocket_turret");
        registerTurretHeadRecipe(writer, ModBlocks.RELATIVISTIC_TURRET.get(), Ingredient.of(Items.EMERALD), ModItems.BARREL_TIER_4.get(), ModItems.CHAMBER_TIER_5.get(), "relativistic_turret");
        registerTurretHeadRecipe(writer, ModBlocks.TELEPORTER_TURRET.get(), Ingredient.of(Items.EMERALD), ModItems.BARREL_TIER_5.get(), ModItems.CHAMBER_TIER_5.get(), "teleporter_turret");
        registerTurretHeadRecipe(writer, ModBlocks.RAIL_GUN_TURRET.get(), Ingredient.of(Items.NETHERITE_INGOT), ModItems.BARREL_TIER_5.get(), ModItems.CHAMBER_TIER_5.get(), "rail_gun_turret");
    }

    private void registerTurretHeadRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, ItemLike barrel, ItemLike chamber, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("IBI").pattern("SCS").pattern("IOI")
                .define('I', ingot).define('B', barrel).define('S', ModItems.SENSOR_TIER_1.get()).define('C', chamber).define('O', ModItems.IO_BUS.get())
                .unlockedBy("has_barrel", has(barrel))
                .save(writer);
    }

    private void registerExpanderRecipes(Consumer<FinishedRecipe> writer) {
        registerInvExpanderRecipe(writer, ModBlocks.EXPANDER_INV_TIER_1.get(), INGOT_IRON, Items.CHEST, "expander_inv_t1");
        registerInvExpanderRecipe(writer, ModBlocks.EXPANDER_INV_TIER_2.get(), INGOT_GOLD, Items.CHEST, "expander_inv_t2");
        registerInvExpanderRecipe(writer, ModBlocks.EXPANDER_INV_TIER_3.get(), Ingredient.of(Items.DIAMOND), Items.CHEST, "expander_inv_t3");
        registerInvExpanderRecipe(writer, ModBlocks.EXPANDER_INV_TIER_4.get(), Ingredient.of(Items.EMERALD), Items.CHEST, "expander_inv_t4");
        registerInvExpanderRecipe(writer, ModBlocks.EXPANDER_INV_TIER_5.get(), Ingredient.of(Items.NETHERITE_INGOT), Items.CHEST, "expander_inv_t5");

        registerPowerExpanderRecipe(writer, ModBlocks.EXPANDER_POWER_TIER_1.get(), INGOT_IRON, Items.REDSTONE_BLOCK, "expander_power_t1");
        registerPowerExpanderRecipe(writer, ModBlocks.EXPANDER_POWER_TIER_2.get(), INGOT_GOLD, Items.REDSTONE_BLOCK, "expander_power_t2");
        registerPowerExpanderRecipe(writer, ModBlocks.EXPANDER_POWER_TIER_3.get(), Ingredient.of(Items.DIAMOND), Items.REDSTONE_BLOCK, "expander_power_t3");
        registerPowerExpanderRecipe(writer, ModBlocks.EXPANDER_POWER_TIER_4.get(), Ingredient.of(Items.EMERALD), Items.REDSTONE_BLOCK, "expander_power_t4");
        registerPowerExpanderRecipe(writer, ModBlocks.EXPANDER_POWER_TIER_5.get(), Ingredient.of(Items.NETHERITE_INGOT), Items.REDSTONE_BLOCK, "expander_power_t5");
    }

    private void registerInvExpanderRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, ItemLike center, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("IRI").pattern("RCR").pattern("IRI")
                .define('I', ingot).define('R', DUST_REDSTONE).define('C', center)
                .unlockedBy("has_chest", has(center))
                .save(writer, Reference.MOD_ID + ":" + name);
    }

    private void registerPowerExpanderRecipe(Consumer<FinishedRecipe> writer, ItemLike output, Ingredient ingot, ItemLike center, String name) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("IRI").pattern("RBR").pattern("IRI")
                .define('I', ingot).define('R', DUST_REDSTONE).define('B', center)
                .unlockedBy("has_redstone_block", has(center))
                .save(writer, Reference.MOD_ID + ":" + name);
    }

    private void registerLeverRecipe(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.LEVER.get())
                .pattern(" I ").pattern("ISI").pattern(" R ")
                .define('I', INGOT_IRON).define('S', Items.STICK).define('R', DUST_REDSTONE)
                .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE)).save(writer);
    }

    private void registerBaseAddonRecipes(Consumer<FinishedRecipe> writer) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BASE_ADDON_LOOT_DELETER.get())
                .pattern("IEI").pattern("ECE").pattern("IEI")
                .define('I', INGOT_IRON).define('E', Items.ENDER_PEARL).define('C', Items.CHEST)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL)).save(writer);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.BASE_ADDON_POTENTIA.get())
                .pattern("IPI").pattern("PGP").pattern("IPI")
                .define('I', INGOT_GOLD).define('P', Items.BLAZE_POWDER).define('G', Items.GHAST_TEAR)
                .unlockedBy("has_ghast_tear", has(Items.GHAST_TEAR)).save(writer);
    }
}
