package com.khyzs.openmodularturrets.item;

import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.config.ServerConfig;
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

public class UpgradeItem extends Item implements TurretHeadUtil.IUpgradeItem {
    private final UpgradeType upgradeType;

    public UpgradeItem(UpgradeType upgradeType, Properties props) {
        super(props);
        this.upgradeType = upgradeType;
    }

    public UpgradeType getUpgradeType() {
        return upgradeType;
    }

    @Override
    public TurretHeadUtil.UpgradeType getTurretUpgradeType() {
        return switch (upgradeType) {
            case ACCURACY -> TurretHeadUtil.UpgradeType.ACCURACY;
            case EFFICIENCY -> TurretHeadUtil.UpgradeType.EFFICIENCY;
            case FIRE_RATE -> TurretHeadUtil.UpgradeType.FIRE_RATE;
            case RANGE -> TurretHeadUtil.UpgradeType.RANGE;
            case SCATTER_SHOT -> TurretHeadUtil.UpgradeType.SCATTER_SHOT;
        };
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.label")
                .withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.empty());

        switch (upgradeType) {
            case ACCURACY -> {
                tooltip.add(Component.literal("+ " + (ModConfig.SERVER.accuracyUpgradeBoost.get() * 100) + "% ")
                        .append(Component.translatable("tooltip.openmodularturrets:upgrade.acc"))
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.stacks"));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.acc.flavour.a")
                        .withStyle(ChatFormatting.DARK_GRAY));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.acc.flavour.b")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
            case EFFICIENCY -> {
                tooltip.add(Component.literal("- " + (ModConfig.SERVER.efficiencyUpgradeBoostPercentage.get() * 100) + "% ")
                        .append(Component.translatable("tooltip.openmodularturrets:upgrade.eff"))
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.stacks"));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.eff.flavour")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
            case FIRE_RATE -> {
                tooltip.add(Component.literal("+ " + (ModConfig.SERVER.fireRateUpgradeBoostPercentage.get() * 100) + "% ")
                        .append(Component.translatable("tooltip.openmodularturrets:upgrade.rof"))
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.stacks"));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.rof.flavour")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
            case RANGE -> {
                tooltip.add(Component.literal("+ " + ModConfig.SERVER.rangeUpgradeBoost.get() + " ")
                        .append(Component.translatable("tooltip.openmodularturrets:upgrade.range"))
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.stacks"));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.range.flavour")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
            case SCATTER_SHOT -> {
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.scatter.a")
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.scatter.b")
                        .withStyle(ChatFormatting.WHITE));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.stacks"));
                tooltip.add(Component.empty());
                tooltip.add(Component.translatable("tooltip.openmodularturrets:upgrade.scatter.flavour")
                        .withStyle(ChatFormatting.DARK_GRAY));
            }
        }
    }

    public enum UpgradeType {
        ACCURACY,
        EFFICIENCY,
        FIRE_RATE,
        RANGE,
        SCATTER_SHOT;

        public String getSerializedName() {
            return name().toLowerCase();
        }
    }
}
