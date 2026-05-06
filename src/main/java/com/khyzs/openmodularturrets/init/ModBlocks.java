package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.blocks.BlockBaseAddon;
import com.khyzs.openmodularturrets.blocks.BlockExpander;
import com.khyzs.openmodularturrets.blocks.BlockLever;
import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import com.khyzs.openmodularturrets.blocks.turretheads.BlockTurretHeadBlock;
import com.khyzs.openmodularturrets.items.ItemBlockBaseAddon;
import com.khyzs.openmodularturrets.items.ItemBlockExpander;
import com.khyzs.openmodularturrets.items.ItemBlockLever;
import com.khyzs.openmodularturrets.items.ItemBlockTurretBase;
import com.khyzs.openmodularturrets.items.ItemBlockTurretHead;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;

import java.util.Locale;
import java.util.function.Supplier;

public class ModBlocks {
    private static final Registrate REGISTRATE = ModRegistries.get();

    public static final RegistryEntry<BlockTurretBase> TURRET_BASE_TIER_1 = registerTurretBase("turret_base_tier_one", 1);
    public static final RegistryEntry<BlockTurretBase> TURRET_BASE_TIER_2 = registerTurretBase("turret_base_tier_two", 2);
    public static final RegistryEntry<BlockTurretBase> TURRET_BASE_TIER_3 = registerTurretBase("turret_base_tier_three", 3);
    public static final RegistryEntry<BlockTurretBase> TURRET_BASE_TIER_4 = registerTurretBase("turret_base_tier_four", 4);
    public static final RegistryEntry<BlockTurretBase> TURRET_BASE_TIER_5 = registerTurretBase("turret_base_tier_five", 5);

    public static final RegistryEntry<BlockTurretHeadBlock> DISPOSABLE_TURRET = registerTurretHead(Reference.Blocks.DISPOSABLE_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> POTATO_CANNON_TURRET = registerTurretHead(Reference.Blocks.POTATO_CANNON_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> MACHINE_GUN_TURRET = registerTurretHead(Reference.Blocks.GUN_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> INCENDIARY_TURRET = registerTurretHead(Reference.Blocks.INCENDIARY_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> GRENADE_TURRET = registerTurretHead(Reference.Blocks.GRENADE_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> RELATIVISTIC_TURRET = registerTurretHead(Reference.Blocks.RELATIVISTIC_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> ROCKET_TURRET = registerTurretHead(Reference.Blocks.ROCKET_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> TELEPORTER_TURRET = registerTurretHead(Reference.Blocks.TELEPORTER_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> LASER_TURRET = registerTurretHead(Reference.Blocks.LASER_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> RAIL_GUN_TURRET = registerTurretHead(Reference.Blocks.RAIL_GUN_TURRET);
    public static final RegistryEntry<BlockTurretHeadBlock> ENERGY_TURRET = registerTurretHead(Reference.Blocks.ENERGY_TURRET);

    public static final RegistryEntry<BlockLever> LEVER = registerLever();
    public static final RegistryEntry<BlockExpander> EXPANDER_INV_TIER_1 = registerExpander("expander_inv_tier_one", false, 1);
    public static final RegistryEntry<BlockExpander> EXPANDER_INV_TIER_2 = registerExpander("expander_inv_tier_two", false, 2);
    public static final RegistryEntry<BlockExpander> EXPANDER_INV_TIER_3 = registerExpander("expander_inv_tier_three", false, 3);
    public static final RegistryEntry<BlockExpander> EXPANDER_INV_TIER_4 = registerExpander("expander_inv_tier_four", false, 4);
    public static final RegistryEntry<BlockExpander> EXPANDER_INV_TIER_5 = registerExpander("expander_inv_tier_five", false, 5);
    public static final RegistryEntry<BlockExpander> EXPANDER_POWER_TIER_1 = registerExpander("expander_power_tier_one", true, 1);
    public static final RegistryEntry<BlockExpander> EXPANDER_POWER_TIER_2 = registerExpander("expander_power_tier_two", true, 2);
    public static final RegistryEntry<BlockExpander> EXPANDER_POWER_TIER_3 = registerExpander("expander_power_tier_three", true, 3);
    public static final RegistryEntry<BlockExpander> EXPANDER_POWER_TIER_4 = registerExpander("expander_power_tier_four", true, 4);
    public static final RegistryEntry<BlockExpander> EXPANDER_POWER_TIER_5 = registerExpander("expander_power_tier_five", true, 5);
    public static final RegistryEntry<BlockBaseAddon> BASE_ADDON_LOOT_DELETER = registerBaseAddon("base_addon_loot_deleter", 0);
    public static final RegistryEntry<BlockBaseAddon> BASE_ADDON_POTENTIA = registerBaseAddon("base_addon_potentia", 1);

    private static RegistryEntry<BlockTurretBase> registerTurretBase(String name, int tier) {
        return REGISTRATE
                .block(name, props -> new BlockTurretBase(tier, props))
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(p -> p.strength(20.0F, 5.0F)
                        .sound(SoundType.STONE)
                        .mapColor(MapColor.STONE)
                        .noOcclusion())
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.getEntry(),
                        prov.models().cubeAll(name, prov.modLoc("block/" + name))))
                .item(ItemBlockTurretBase::new)
                .model((ctx, prov) -> prov.withExistingParent(ctx.getName(),
                        prov.modLoc("block/" + name)))
                .build()
                .register();
    }

    private static RegistryEntry<BlockTurretHeadBlock> registerTurretHead(String name) {
        return registerTurretHead(name, () -> getBlockEntityTypeForName(name));
    }

    private static RegistryEntry<BlockTurretHeadBlock> registerTurretHead(String name, Supplier<BlockEntityType<?>> entityTypeSupplier) {
        return REGISTRATE
                .block(name, props -> new BlockTurretHeadBlock(entityTypeSupplier, props))
                .initialProperties(() -> Blocks.GLASS)
                .properties(p -> p.strength(-1.0F, 6000000.0F)
                        .sound(SoundType.STONE)
                        .noOcclusion())
                .blockstate((ctx, prov) -> {
                    prov.models().getBuilder(name)
                            .parent(new net.minecraftforge.client.model.generators.ModelFile.UncheckedModelFile(prov.mcLoc("builtin/entity")))
                            .texture("particle", prov.modLoc("block/" + name));
                    prov.simpleBlock(ctx.getEntry(), prov.models().getBuilder(name));
                })
                .item(ItemBlockTurretHead::new)
                .model((ctx, prov) -> prov.withExistingParent(ctx.getName(), "minecraft:builtin/entity"))
                .build()
                .register();
    }

    private static BlockEntityType<?> getBlockEntityTypeForName(String name) {
        return switch (name) {
            case Reference.Blocks.DISPOSABLE_TURRET -> ModBlockEntities.DISPOSABLE_TURRET.get();
            case Reference.Blocks.POTATO_CANNON_TURRET -> ModBlockEntities.POTATO_CANNON_TURRET.get();
            case Reference.Blocks.GUN_TURRET -> ModBlockEntities.MACHINE_GUN_TURRET.get();
            case Reference.Blocks.INCENDIARY_TURRET -> ModBlockEntities.INCENDIARY_TURRET.get();
            case Reference.Blocks.GRENADE_TURRET -> ModBlockEntities.GRENADE_TURRET.get();
            case Reference.Blocks.RELATIVISTIC_TURRET -> ModBlockEntities.RELATIVISTIC_TURRET.get();
            case Reference.Blocks.ROCKET_TURRET -> ModBlockEntities.ROCKET_TURRET.get();
            case Reference.Blocks.TELEPORTER_TURRET -> ModBlockEntities.TELEPORTER_TURRET.get();
            case Reference.Blocks.LASER_TURRET -> ModBlockEntities.LASER_TURRET.get();
            case Reference.Blocks.RAIL_GUN_TURRET -> ModBlockEntities.RAIL_GUN_TURRET.get();
            case Reference.Blocks.ENERGY_TURRET -> ModBlockEntities.ENERGY_TURRET.get();
            default -> throw new IllegalArgumentException("Unknown turret head: " + name);
        };
    }

    private static RegistryEntry<BlockLever> registerLever() {
        return REGISTRATE
                .block(Reference.Blocks.LEVER, BlockLever::new)
                .initialProperties(() -> Blocks.GLASS)
                .properties(p -> p.strength(2.0F, 15.0F)
                        .sound(SoundType.STONE)
                        .noOcclusion())
                .blockstate((ctx, prov) -> {
                    prov.models().getBuilder("lever_block")
                            .parent(new net.minecraftforge.client.model.generators.ModelFile.UncheckedModelFile(prov.mcLoc("builtin/entity")))
                            .texture("particle", prov.modLoc("block/lever_block"));
                    prov.simpleBlock(ctx.getEntry(), prov.models().getBuilder("lever_block"));
                })
                .item(ItemBlockLever::new)
                .model((ctx, prov) -> prov.withExistingParent(ctx.getName(), prov.mcLoc("builtin/entity")))
                .build()
                .register();
    }

    private static RegistryEntry<BlockExpander> registerExpander(String name, boolean power, int tier) {
        return REGISTRATE
                .block(name, props -> new BlockExpander(power, tier, props))
                .initialProperties(() -> Blocks.GLASS)
                .properties(p -> p.strength(3.0F, 3.0F)
                        .sound(SoundType.STONE)
                        .noOcclusion())
                .blockstate((ctx, prov) -> {
                    ResourceLocation baseModel = prov.modLoc("block/expander");
                    prov.models().getBuilder(name)
                            .parent(new net.minecraftforge.client.model.generators.ModelFile.UncheckedModelFile(baseModel))
                            .texture("top", prov.modLoc("block/" + name + "_top"))
                            .texture("side", prov.modLoc("block/" + name + "_side"));
                    registerFacingVariants(name, prov, prov.modLoc("block/" + name), BlockExpander.TIER, BlockExpander.POWER);
                })
                .item(ItemBlockExpander::new)
                .model((ctx, prov) -> prov.withExistingParent(ctx.getName(),
                        prov.modLoc("block/" + name)))
                .build()
                .register();
    }

    private static RegistryEntry<BlockBaseAddon> registerBaseAddon(String name, int variant) {
        return REGISTRATE
                .block(name, props -> new BlockBaseAddon(variant, props))
                .initialProperties(() -> Blocks.GLASS)
                .properties(p -> p.strength(3.0F, 3.0F)
                        .sound(SoundType.STONE)
                        .noOcclusion())
                .blockstate((ctx, prov) -> {
                    ResourceLocation baseModel = prov.modLoc("block/expander");
                    var builder = prov.models().getBuilder(name)
                            .parent(new net.minecraftforge.client.model.generators.ModelFile.UncheckedModelFile(baseModel));
                    if (name.equals("base_addon_potentia")) {
                        builder.texture("top", prov.modLoc("block/" + name))
                               .texture("side", prov.modLoc("block/" + name));
                    } else {
                        builder.texture("top", prov.modLoc("block/" + name + "_top"))
                               .texture("side", prov.modLoc("block/" + name + "_side"));
                    }
                    registerFacingVariants(name, prov, prov.modLoc("block/" + name), BlockBaseAddon.VARIANT);
                })
                .item(ItemBlockBaseAddon::new)
                .model((ctx, prov) -> prov.withExistingParent(ctx.getName(),
                        prov.modLoc("block/" + name)))
                .build()
                .register();
    }

    private static void registerFacingVariants(String name, RegistrateBlockstateProvider prov,
                                                 ResourceLocation modelLoc,
                                                 net.minecraft.world.level.block.state.properties.Property<?>... ignored) {
        Block block = net.minecraftforge.registries.ForgeRegistries.BLOCKS.getValue(com.khyzs.openmodularturrets.Reference.rl(name));
        prov.getVariantBuilder(block).forAllStatesExcept(state -> {
            Direction facing = state.getValue(BlockExpander.FACING);
            int xRot = 0, yRot = 0;
            switch (facing) {
                case DOWN -> xRot = 90;
                case UP -> xRot = -90;
                case NORTH -> {}
                case SOUTH -> yRot = 180;
                case WEST -> yRot = 270;
                case EAST -> yRot = 90;
            }
            return new net.minecraftforge.client.model.generators.ConfiguredModel[]
                    {new net.minecraftforge.client.model.generators.ConfiguredModel(
                            prov.models().getExistingFile(modelLoc), xRot, yRot, false)};
        }, ignored);
    }

    public static void register() {
    }

    public static Iterable<net.minecraft.world.level.block.Block> getKnownBlocks() {
        return java.util.List.of(
                TURRET_BASE_TIER_1.get(), TURRET_BASE_TIER_2.get(), TURRET_BASE_TIER_3.get(),
                TURRET_BASE_TIER_4.get(), TURRET_BASE_TIER_5.get(),
                LASER_TURRET.get(), MACHINE_GUN_TURRET.get(), INCENDIARY_TURRET.get(),
                ROCKET_TURRET.get(), GRENADE_TURRET.get(), RAIL_GUN_TURRET.get(),
                DISPOSABLE_TURRET.get(), POTATO_CANNON_TURRET.get(),
                RELATIVISTIC_TURRET.get(), TELEPORTER_TURRET.get(),
                ENERGY_TURRET.get(),
                LEVER.get(),
                EXPANDER_INV_TIER_1.get(), EXPANDER_INV_TIER_2.get(), EXPANDER_INV_TIER_3.get(),
                EXPANDER_INV_TIER_4.get(), EXPANDER_INV_TIER_5.get(),
                EXPANDER_POWER_TIER_1.get(), EXPANDER_POWER_TIER_2.get(), EXPANDER_POWER_TIER_3.get(),
                EXPANDER_POWER_TIER_4.get(), EXPANDER_POWER_TIER_5.get(),
                BASE_ADDON_LOOT_DELETER.get(), BASE_ADDON_POTENTIA.get()
        );
    }
}
