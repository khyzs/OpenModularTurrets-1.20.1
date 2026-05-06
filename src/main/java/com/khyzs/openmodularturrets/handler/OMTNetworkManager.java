package com.khyzs.openmodularturrets.handler;

import com.khyzs.openmodularturrets.api.network.OMTNetwork;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Mod.EventBusSubscriber
public class OMTNetworkManager {
    private static final OMTNetworkManager INSTANCE = new OMTNetworkManager();
    private final List<OMTNetwork> networks = new CopyOnWriteArrayList<>();

    private OMTNetworkManager() {
    }

    public static OMTNetworkManager getInstance() {
        return INSTANCE;
    }

    public void registerNetwork(OMTNetwork network) {
        if (!networks.contains(network)) {
            networks.add(network);
        }
    }

    public void removeNetwork(OMTNetwork network) {
        networks.remove(network);
    }

    public List<OMTNetwork> getNetworks() {
        return networks;
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.LevelTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.level.isClientSide) {
            for (OMTNetwork network : INSTANCE.networks) {
                if (network.getLevel() == event.level) {
                    network.tick();
                }
            }
        }
    }

    @SubscribeEvent
    public static void onWorldSave(LevelEvent.Save event) {
        for (OMTNetwork network : INSTANCE.networks) {
            if (network.getLevel() == event.getLevel()) {
                network.saveToDisk();
            }
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(LevelEvent.Load event) {
        // 网络会在设备放置时自动创建和注册
    }

    @SubscribeEvent
    public static void onWorldUnload(LevelEvent.Unload event) {
        INSTANCE.networks.removeIf(network -> network.getLevel() == event.getLevel());
    }
}
