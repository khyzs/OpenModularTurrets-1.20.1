package com.khyzs.openmodularturrets.item;

import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AddonItem extends Item implements TurretHeadUtil.IAddonItem {
    private final AddonType addonType;

    public AddonItem(AddonType addonType, Properties props) {
        super(props);
        this.addonType = addonType;
    }

    public AddonType getAddonType() {
        return addonType;
    }

    @Override
    public TurretHeadUtil.AddonType getTurretAddonType() {
        return switch (addonType) {
            case CONCEALER -> TurretHeadUtil.AddonType.CONCEALER;
            case DAMAGE_AMP -> TurretHeadUtil.AddonType.DAMAGE_AMP;
            case POTENTIA -> TurretHeadUtil.AddonType.POTENTIA;
            case RECYCLER -> TurretHeadUtil.AddonType.RECYCLER;
            case REDSTONE_REACTOR -> TurretHeadUtil.AddonType.REDSTONE_REACTOR;
            case SERIAL_PORT -> TurretHeadUtil.AddonType.SERIAL_PORT;
            case SOLAR_PANEL -> TurretHeadUtil.AddonType.SOLAR_PANEL;
            case FAKE_DROPS -> TurretHeadUtil.AddonType.FAKE_DROPS;
        };
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.label")
                    .withStyle(ChatFormatting.RED));
            tooltip.add(Component.empty());

            switch (addonType) {
                case CONCEALER -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.concealer.1"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.concealer.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case DAMAGE_AMP -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.amp.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.amp.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.amp.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case POTENTIA -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.potentia.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.potentia.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.potentia.c"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.potentia.d"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.potentia.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case RECYCLER -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.recycler.1"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.recycler.2"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.recycler.3"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.recycler.4"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.recycler.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case REDSTONE_REACTOR -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.redstone.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.redstone.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.redstone.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case SERIAL_PORT -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.serial.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.serial.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.serial.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case SOLAR_PANEL -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.solar.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.solar.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.solar.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
                case FAKE_DROPS -> {
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.fakedrops.a"));
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.fakedrops.b"));
                    tooltip.add(Component.empty());
                    tooltip.add(Component.translatable("tooltip.openmodularturrets:addon.fakedrops.flavour")
                            .withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        }
    }

    public enum AddonType {
        CONCEALER,
        DAMAGE_AMP,
        POTENTIA,
        RECYCLER,
        REDSTONE_REACTOR,
        SERIAL_PORT,
        SOLAR_PANEL,
        FAKE_DROPS;

        public String getSerializedName() {
            return name().toLowerCase();
        }
    }
}
