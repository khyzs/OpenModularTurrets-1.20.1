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

public class AmmoItem extends Item implements TurretHeadUtil.IAmmoItem {
    private final AmmoType ammoType;

    public AmmoItem(AmmoType ammoType, Properties props) {
        super(props);
        this.ammoType = ammoType;
    }

    public AmmoType getAmmoType() {
        return ammoType;
    }

    @Override
    public boolean isSpecificAmmo() {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:shift_for_detail")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.openmodularturrets:ammo.label")
                .withStyle(ChatFormatting.BLUE));
        tooltip.add(Component.empty());

        tooltip.add(Component.translatable("tooltip.openmodularturrets:ammo." + ammoType.getSerializedName())
                .withStyle(ChatFormatting.WHITE));
    }

    public enum AmmoType {
        BLAZING_CLAY,
        BULLET,
        FERRO_SLUG,
        GRENADE,
        ROCKET;

        public String getSerializedName() {
            return name().toLowerCase();
        }
    }
}
