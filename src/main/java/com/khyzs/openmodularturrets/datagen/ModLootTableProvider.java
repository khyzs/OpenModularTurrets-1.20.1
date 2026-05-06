package com.khyzs.openmodularturrets.datagen;

import com.khyzs.openmodularturrets.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public class ModLootTableProvider extends LootTableProvider {
    public ModLootTableProvider(PackOutput output) {
        super(output, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK)
        ));
    }

    private static class ModBlockLoot extends BlockLootSubProvider {
        protected ModBlockLoot() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            dropSelf(ModBlocks.TURRET_BASE_TIER_1.get());
            dropSelf(ModBlocks.TURRET_BASE_TIER_2.get());
            dropSelf(ModBlocks.TURRET_BASE_TIER_3.get());
            dropSelf(ModBlocks.TURRET_BASE_TIER_4.get());
            dropSelf(ModBlocks.TURRET_BASE_TIER_5.get());
            dropSelf(ModBlocks.LASER_TURRET.get());
            dropSelf(ModBlocks.MACHINE_GUN_TURRET.get());
            dropSelf(ModBlocks.INCENDIARY_TURRET.get());
            dropSelf(ModBlocks.ROCKET_TURRET.get());
            dropSelf(ModBlocks.GRENADE_TURRET.get());
            dropSelf(ModBlocks.RAIL_GUN_TURRET.get());
            dropSelf(ModBlocks.DISPOSABLE_TURRET.get());
            dropSelf(ModBlocks.POTATO_CANNON_TURRET.get());
            dropSelf(ModBlocks.RELATIVISTIC_TURRET.get());
            dropSelf(ModBlocks.TELEPORTER_TURRET.get());
            dropSelf(ModBlocks.LEVER.get());
            dropSelf(ModBlocks.EXPANDER_INV_TIER_1.get());
            dropSelf(ModBlocks.EXPANDER_INV_TIER_2.get());
            dropSelf(ModBlocks.EXPANDER_INV_TIER_3.get());
            dropSelf(ModBlocks.EXPANDER_INV_TIER_4.get());
            dropSelf(ModBlocks.EXPANDER_INV_TIER_5.get());
            dropSelf(ModBlocks.EXPANDER_POWER_TIER_1.get());
            dropSelf(ModBlocks.EXPANDER_POWER_TIER_2.get());
            dropSelf(ModBlocks.EXPANDER_POWER_TIER_3.get());
            dropSelf(ModBlocks.EXPANDER_POWER_TIER_4.get());
            dropSelf(ModBlocks.EXPANDER_POWER_TIER_5.get());
            dropSelf(ModBlocks.BASE_ADDON_LOOT_DELETER.get());
            dropSelf(ModBlocks.BASE_ADDON_POTENTIA.get());
        }

        @Override
        protected @NotNull Iterable<Block> getKnownBlocks() {
            return ModBlocks.getKnownBlocks();
        }
    }
}
