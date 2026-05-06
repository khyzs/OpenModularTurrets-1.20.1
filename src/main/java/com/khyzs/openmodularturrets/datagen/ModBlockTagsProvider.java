package com.khyzs.openmodularturrets.datagen;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.init.ModBlocks;
import com.khyzs.openmodularturrets.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Reference.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TURRET_BASE_TIER_1.get())
                .add(ModBlocks.TURRET_BASE_TIER_2.get())
                .add(ModBlocks.TURRET_BASE_TIER_3.get())
                .add(ModBlocks.TURRET_BASE_TIER_4.get())
                .add(ModBlocks.TURRET_BASE_TIER_5.get())
                .add(ModBlocks.LASER_TURRET.get())
                .add(ModBlocks.MACHINE_GUN_TURRET.get())
                .add(ModBlocks.INCENDIARY_TURRET.get())
                .add(ModBlocks.ROCKET_TURRET.get())
                .add(ModBlocks.GRENADE_TURRET.get())
                .add(ModBlocks.RAIL_GUN_TURRET.get())
                .add(ModBlocks.DISPOSABLE_TURRET.get())
                .add(ModBlocks.POTATO_CANNON_TURRET.get())
                .add(ModBlocks.RELATIVISTIC_TURRET.get())
                .add(ModBlocks.TELEPORTER_TURRET.get());
    }
}
