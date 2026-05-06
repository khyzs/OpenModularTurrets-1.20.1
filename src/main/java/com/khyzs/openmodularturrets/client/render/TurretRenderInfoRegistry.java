package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.init.ModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.Map;

/**
 * 炮塔头部物品→渲染信息映射
 * 用于TurretHeadItemRenderer在物品栏中渲染3D模型
 */
public final class TurretRenderInfoRegistry {
    private static final Map<ResourceLocation, TurretRenderInfo> MAP = new HashMap<>();

    static {
        register("laser_turret", TurretHeadModel.TurretType.LASER);
        register("machine_gun_turret", TurretHeadModel.TurretType.MACHINE_GUN);
        register("incendiary_turret", TurretHeadModel.TurretType.INCENDIARY);
        register("rocket_turret", TurretHeadModel.TurretType.ROCKET);
        register("grenade_turret", TurretHeadModel.TurretType.GRENADE);
        register("rail_gun_turret", TurretHeadModel.TurretType.RAIL_GUN);
        register("disposable_item_turret", TurretHeadModel.TurretType.DISPOSABLE);
        register("potato_cannon_turret", TurretHeadModel.TurretType.POTATO_CANNON);
        register("relativistic_turret", TurretHeadModel.TurretType.RELATIVISTIC);
        register("teleporter_turret", TurretHeadModel.TurretType.TELEPORTER);
        register("energy_turret", TurretHeadModel.TurretType.ENERGY);
    }

    private static void register(String name, TurretHeadModel.TurretType type) {
        MAP.put(Reference.rl(name), new TurretRenderInfo(
                Reference.rl("textures/block/" + name + ".png"), type));
    }

    public static TurretRenderInfo getRenderInfo(ItemStack stack) {
        if (stack.isEmpty()) return null;
        ResourceLocation key = ForgeRegistries.ITEMS.getKey(stack.getItem());
        return key != null ? MAP.get(key) : null;
    }

    private TurretRenderInfoRegistry() {
    }

    public record TurretRenderInfo(ResourceLocation texture, TurretHeadModel.TurretType type) {
    }
}
