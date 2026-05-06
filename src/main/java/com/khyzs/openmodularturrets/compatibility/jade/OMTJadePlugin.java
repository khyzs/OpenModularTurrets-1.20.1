package com.khyzs.openmodularturrets.compatibility.jade;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import com.khyzs.openmodularturrets.blocks.turretheads.BlockAbstractTurretHead;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class OMTJadePlugin implements IWailaPlugin {
    public static final ResourceLocation TURRET_BASE = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "turret_base");
    public static final ResourceLocation TURRET_HEAD = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "turret_head");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(TurretBaseProvider.INSTANCE, BlockEntityTurretBase.class);
        registration.registerBlockDataProvider(TurretHeadProvider.INSTANCE, BlockEntityTurretHead.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(TurretBaseProvider.INSTANCE, BlockTurretBase.class);
        registration.registerBlockComponent(TurretHeadProvider.INSTANCE, BlockAbstractTurretHead.class);
    }
}
