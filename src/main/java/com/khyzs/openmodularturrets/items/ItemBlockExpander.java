package com.khyzs.openmodularturrets.items;

import com.khyzs.openmodularturrets.blocks.BlockExpander;
import com.khyzs.openmodularturrets.config.ModConfig;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ItemBlockExpander extends BlockItem {
    public ItemBlockExpander(BlockExpander block, Properties props) {
        super(block, props);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        BlockExpander block = (BlockExpander) getBlock();
        int tier = block.getExpanderTier();

        if (block.isPowerExpander()) {
            int capacity = getPowerCapacity(tier);
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:expander.power1")
                    .withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:expander.power2")
                    .append(" " + capacity + " ")
                    .append(Component.translatable("tooltip.openmodularturrets:expander.power3"))
                    .withStyle(ChatFormatting.WHITE));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:flavour.expander.power." + tier)
                    .withStyle(ChatFormatting.DARK_GRAY));
        } else {
            int slotLimit = (int) Math.pow(2, tier + 1);
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:expander.inv1")
                    .withStyle(ChatFormatting.GOLD));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:expander.inv2")
                    .withStyle(ChatFormatting.WHITE));
            tooltip.add(Component.translatable("tooltip.openmodularturrets:expander.inv3")
                    .append(" " + slotLimit + ".")
                    .withStyle(ChatFormatting.WHITE));
            tooltip.add(Component.empty());
            tooltip.add(Component.translatable("tooltip.openmodularturrets:flavour.expander.inv." + tier)
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
    }

    private int getPowerCapacity(int tier) {
        return switch (tier) {
            case 1 -> ModConfig.SERVER.expanderPowerTierOneCapacity.get();
            case 2 -> ModConfig.SERVER.expanderPowerTierTwoCapacity.get();
            case 3 -> ModConfig.SERVER.expanderPowerTierThreeCapacity.get();
            case 4 -> ModConfig.SERVER.expanderPowerTierFourCapacity.get();
            case 5 -> ModConfig.SERVER.expanderPowerTierFiveCapacity.get();
            default -> 0;
        };
    }
}
