package com.khyzs.openmodularturrets.items;

import com.khyzs.openmodularturrets.client.render.LeverItemRenderer;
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

import java.util.List;
import java.util.function.Consumer;

public class ItemBlockLever extends BlockItem {
    private static final NonNullLazy<LeverItemRenderer> RENDERER = NonNullLazy.of(LeverItemRenderer::new);

    public ItemBlockLever(net.minecraft.world.level.block.Block block, Properties props) {
        super(block, props);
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
            tooltip.add(Component.translatable("gui.openmodularturrets:turret_lever_description")
                    .withStyle(ChatFormatting.WHITE));
        }
    }
}
