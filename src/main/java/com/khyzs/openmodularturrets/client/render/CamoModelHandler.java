package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

@Mod.EventBusSubscriber(modid = com.khyzs.openmodularturrets.Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CamoModelHandler {

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        Map<ResourceLocation, BakedModel> models = event.getModels();
        for (Map.Entry<ResourceLocation, BakedModel> entry : models.entrySet()) {
            ResourceLocation loc = entry.getKey();
            String path = loc.getPath();
            if (path.startsWith("turret_base_tier_") && loc.getNamespace().equals(com.khyzs.openmodularturrets.Reference.MOD_ID)) {
                BakedModel original = entry.getValue();
                models.put(loc, new CamoBakedModel(original));
            }
        }
    }
}
