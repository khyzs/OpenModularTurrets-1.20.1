package com.khyzs.openmodularturrets.client;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.gui.screen.ExpanderInvScreen;
import com.khyzs.openmodularturrets.client.gui.screen.TurretBaseScreen;
import com.khyzs.openmodularturrets.client.render.*;
import com.khyzs.openmodularturrets.client.render.turret.*;
import com.khyzs.openmodularturrets.init.ModBlockEntities;
import com.khyzs.openmodularturrets.init.ModBlocks;
import com.khyzs.openmodularturrets.init.ModEntities;
import com.khyzs.openmodularturrets.init.ModMenuTypes;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenuTypes.TURRET_BASE.get(), TurretBaseScreen::new);
            MenuScreens.register(ModMenuTypes.EXPANDER_INV.get(), ExpanderInvScreen::new);
        });
    }

    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.Block event) {
        CamoBlockColor camoColor = new CamoBlockColor();
        event.getBlockColors().register(camoColor,
                ModBlocks.TURRET_BASE_TIER_1.get(),
                ModBlocks.TURRET_BASE_TIER_2.get(),
                ModBlocks.TURRET_BASE_TIER_3.get(),
                ModBlocks.TURRET_BASE_TIER_4.get(),
                ModBlocks.TURRET_BASE_TIER_5.get()
        );
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.LASER_TURRET.get(), LaserTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.MACHINE_GUN_TURRET.get(), MachineGunTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.INCENDIARY_TURRET.get(), IncendiaryTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.ROCKET_TURRET.get(), RocketTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.GRENADE_TURRET.get(), GrenadeTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.RAIL_GUN_TURRET.get(), RailGunTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.DISPOSABLE_TURRET.get(), DisposableTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.POTATO_CANNON_TURRET.get(), PotatoCannonTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.RELATIVISTIC_TURRET.get(), RelativisticTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.TELEPORTER_TURRET.get(), TeleporterTurretRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.ENERGY_TURRET.get(), EnergyTurretRenderer::new);

        event.registerBlockEntityRenderer(ModBlockEntities.LEVER.get(), LeverRenderer::new);

        event.registerEntityRenderer(ModEntities.LASER_PROJECTILE.get(), LaserProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.ROCKET_PROJECTILE.get(), RocketProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.BULLET_PROJECTILE.get(), TurretProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.BLAZING_CLAY_PROJECTILE.get(), TurretProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.DISPOSABLE_PROJECTILE.get(), DisposableProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.FERRO_SLUG_PROJECTILE.get(), TurretProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.GRENADE_PROJECTILE.get(), TurretProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.POTATO_PROJECTILE.get(), PotatoProjectileRenderer::new);
        event.registerEntityRenderer(ModEntities.ENERGY_PROJECTILE.get(), EnergyProjectileRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        AbstractTurretHeadRenderer.registerLayerDefinitions(event);
        event.registerLayerDefinition(LeverModel.LAYER_LOCATION, LeverModel::createBodyLayer);
        event.registerLayerDefinition(EnergyTurretModel.LAYER_LOCATION, EnergyTurretModel::createBodyLayer);
    }
}
