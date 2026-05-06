package com.khyzs.openmodularturrets.items;

import com.khyzs.openmodularturrets.client.render.TurretHeadItemRenderer;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.config.ServerConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.util.NonNullLazy;
import org.jetbrains.annotations.Nullable;

import java.text.DecimalFormat;
import java.util.List;
import java.util.function.Consumer;

public class ItemBlockTurretHead extends BlockItem {
    private static final NonNullLazy<TurretHeadItemRenderer> RENDERER = NonNullLazy.of(TurretHeadItemRenderer::new);
    private static final DecimalFormat ROF_FORMAT = new DecimalFormat("0.0");

    public ItemBlockTurretHead(net.minecraft.world.level.block.Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return RENDERER.get();
            }
        });
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
        } else {
            ServerConfig.TurretConfig cfg = getTurretConfig();
            if (cfg == null) return;

            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.info_label")
                    .withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.range",
                    Component.literal(String.valueOf(cfg.range.get())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.accuracy",
                    Component.literal(getAccuracyLabel(cfg.accuracy.get())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.ammo",
                    Component.translatable(getAmmoKey()).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.tier_required",
                    Component.literal(String.valueOf(getRequiredTier())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.damage_label")
                    .withStyle(ChatFormatting.DARK_PURPLE));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.damage",
                    Component.literal(String.valueOf(cfg.damage.get() / 2.0F)).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.aoe",
                    Component.literal(String.valueOf(getAoe())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.fire_rate",
                    Component.literal(ROF_FORMAT.format(20.0F / cfg.fireRateCooldown.get())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:turret.energy",
                    Component.literal(String.valueOf(cfg.powerUsage.get())).withStyle(ChatFormatting.WHITE))
                    .withStyle(ChatFormatting.GRAY));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable(getFlavourKey())
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    private ServerConfig.TurretConfig getTurretConfig() {
        String name = getDescriptionId().replace("block.openmodularturrets.", "");
        ServerConfig cfg = ModConfig.SERVER;
        return switch (name) {
            case "disposable_turret" -> cfg.disposableTurret;
            case "potato_cannon_turret" -> cfg.potatoCannonTurret;
            case "gun_turret" -> cfg.machineGunTurret;
            case "incendiary_turret" -> cfg.incendiaryTurret;
            case "grenade_turret" -> cfg.grenadeTurret;
            case "relativistic_turret" -> cfg.relativisticTurret;
            case "rocket_turret" -> cfg.rocketTurret;
            case "teleporter_turret" -> cfg.teleporterTurret;
            case "laser_turret" -> cfg.laserTurret;
            case "rail_gun_turret" -> cfg.railGunTurret;
            default -> null;
        };
    }

    private int getRequiredTier() {
        String name = getDescriptionId().replace("block.openmodularturrets.", "");
        return switch (name) {
            case "disposable_turret", "potato_cannon_turret" -> 1;
            case "gun_turret", "incendiary_turret" -> 2;
            case "grenade_turret", "relativistic_turret" -> 3;
            case "rocket_turret", "teleporter_turret" -> 4;
            case "laser_turret", "rail_gun_turret" -> 5;
            default -> 1;
        };
    }

    private String getAccuracyLabel(int accuracy) {
        if (accuracy == 0) return "exact";
        if (accuracy <= 5) return "high";
        if (accuracy <= 15) return "medium";
        return "low";
    }

    private int getAoe() {
        String name = getDescriptionId().replace("block.openmodularturrets.", "");
        return switch (name) {
            case "incendiary_turret", "rocket_turret" -> 5;
            case "grenade_turret" -> 3;
            default -> 0;
        };
    }

    private String getAmmoKey() {
        String name = getDescriptionId().replace("block.openmodularturrets.", "");
        return switch (name) {
            case "disposable_turret" -> "tooltip.openmodularturrets:ammo.disposable";
            case "potato_cannon_turret" -> "tooltip.openmodularturrets:ammo.potato";
            case "gun_turret" -> "tooltip.openmodularturrets:ammo.bullet";
            case "incendiary_turret" -> "tooltip.openmodularturrets:ammo.incendiary";
            case "grenade_turret" -> "tooltip.openmodularturrets:ammo.grenade";
            case "rocket_turret" -> "tooltip.openmodularturrets:ammo.rocket";
            case "relativistic_turret", "teleporter_turret", "laser_turret" -> "tooltip.openmodularturrets:ammo.energy";
            case "rail_gun_turret" -> "tooltip.openmodularturrets:ammo.railgun";
            default -> "tooltip.openmodularturrets:ammo.unknown";
        };
    }

    private String getFlavourKey() {
        String name = getDescriptionId().replace("block.openmodularturrets.", "");
        return "tooltip.openmodularturrets:flavour." + name;
    }
}
