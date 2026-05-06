package com.khyzs.openmodularturrets;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.init.ModItems;
import com.khyzs.openmodularturrets.init.ModMenuTypes;
import com.khyzs.openmodularturrets.init.ModRegistries;
import com.khyzs.openmodularturrets.init.ModSounds;
import com.khyzs.openmodularturrets.item.ModCreativeTabs;
import com.khyzs.openmodularturrets.network.ModNetwork;
import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Reference.MOD_ID)
public class OpenModularTurrets {
    private static final Logger LOGGER = LogUtils.getLogger();

    public OpenModularTurrets(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        context.registerConfig(Type.COMMON, ModConfig.COMMON_SPEC);
        context.registerConfig(Type.SERVER, ModConfig.SERVER_SPEC);

        ModRegistries.register();
        ModItems.register();
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModMenuTypes.MENU_TYPES.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("OpenModularTurrets constructed");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModNetwork.register();
        });
        LOGGER.info("OpenModularTurrets common setup complete");
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("OpenModularTurrets server starting");
    }
}
