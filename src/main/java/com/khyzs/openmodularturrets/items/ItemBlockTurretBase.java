package com.khyzs.openmodularturrets.items;

import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import com.khyzs.openmodularturrets.config.ServerConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ItemBlockTurretBase extends BlockItem {
    public ItemBlockTurretBase(BlockTurretBase block, Properties props) {
        super(block, props);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        int tier = ((BlockTurretBase) getBlock()).getTier();
        ServerConfig.TurretBaseConfig config = BlockTurretBase.getTierConfig(tier);

        tooltip.add(Component.translatable("tooltip.openmodularturrets:turret_base_description"));
        tooltip.add(Component.empty());
        tooltip.add(Component.literal("--")
                .append(Component.translatable("tooltip.openmodularturrets:energy.label"))
                .append("--")
                .withStyle(ChatFormatting.AQUA));
        tooltip.add(Component.translatable("tooltip.openmodularturrets:rf.max")
                .append(": " + ChatFormatting.WHITE + config.maxCharge.get()));
        tooltip.add(Component.translatable("tooltip.openmodularturrets:rf.io")
                .append(": " + ChatFormatting.WHITE + config.maxIo.get()));
        tooltip.add(Component.empty());

        int addons = tier >= 2 ? 2 : 0;
        int upgrades = tier >= 5 ? 2 : tier >= 2 ? 1 : 0;
        tooltip.add(Component.literal("--")
                .append(Component.translatable("tooltip.openmodularturrets:extras.label"))
                .append("--")
                .withStyle(ChatFormatting.GREEN));
        if (addons == 0) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:extras.addons.0"));
        } else {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:extras.addons.2")
                    .append(" (" + addons + ")"));
        }
        if (upgrades > 0) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:extras.upgrade." + upgrades));
        }
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:flavour.base." + tier)
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}
