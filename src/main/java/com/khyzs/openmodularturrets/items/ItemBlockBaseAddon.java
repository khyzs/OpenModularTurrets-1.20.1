package com.khyzs.openmodularturrets.items;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ItemBlockBaseAddon extends BlockItem {
    public ItemBlockBaseAddon(net.minecraft.world.level.block.Block block, Properties props) {
        super(block, props);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:base_addon_loot_deleter.inv1")
                .withStyle(ChatFormatting.GOLD));
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:base_addon_loot_deleter.inv2")
                .withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.translatable("tooltip.openmodularturrets:base_addon_loot_deleter.inv3")
                .withStyle(ChatFormatting.WHITE));
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:flavour.base_addon_loot_deleter.inv.1")
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}
