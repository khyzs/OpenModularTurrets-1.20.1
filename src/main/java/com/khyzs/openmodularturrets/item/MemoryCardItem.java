package com.khyzs.openmodularturrets.item;

import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MemoryCardItem extends Item {
    private static final String TAG_DATA = "data";
    private static final String TAG_RANGE = "currentMaxRange";
    private static final String TAG_MODE = "mode";
    private static final String TAG_MULTI_TARGETING = "multiTargeting";
    private static final String TAG_ATTACKS_MOBS = "attacksMobs";
    private static final String TAG_ATTACKS_NEUTRALS = "attacksNeutrals";
    private static final String TAG_ATTACKS_PLAYERS = "attacksPlayers";

    public MemoryCardItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();

        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockEntity be = level.getBlockEntity(pos);
        if (!(be instanceof BlockEntityTurretBase base)) {
            if (player != null && player.isShiftKeyDown() && hasData(stack)) {
                clearData(stack);
                player.displayClientMessage(Component.translatable("message.openmodularturrets:memory_card.cleared")
                        .withStyle(ChatFormatting.YELLOW), true);
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }

        if (player != null && player.isShiftKeyDown()) {
            saveData(stack, base);
            player.displayClientMessage(Component.translatable("message.openmodularturrets:memory_card.saved")
                    .withStyle(ChatFormatting.GREEN), true);
            return InteractionResult.SUCCESS;
        }

        if (hasData(stack)) {
            loadData(stack, base);
            player.displayClientMessage(Component.translatable("message.openmodularturrets:memory_card.loaded")
                    .withStyle(ChatFormatting.GREEN), true);
            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }

    private boolean hasData(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && tag.contains(TAG_DATA);
    }

    private void saveData(ItemStack stack, BlockEntityTurretBase base) {
        CompoundTag data = new CompoundTag();
        data.putInt(TAG_RANGE, base.getCurrentMaxRange());
        data.putInt(TAG_MODE, base.getMode().ordinal());
        data.putBoolean(TAG_MULTI_TARGETING, base.isMultiTargeting());
        data.putBoolean(TAG_ATTACKS_MOBS, base.isAttacksMobs());
        data.putBoolean(TAG_ATTACKS_NEUTRALS, base.isAttacksNeutrals());
        data.putBoolean(TAG_ATTACKS_PLAYERS, base.isAttacksPlayers());
        stack.getOrCreateTag().put(TAG_DATA, data);
    }

    private void loadData(ItemStack stack, BlockEntityTurretBase base) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(TAG_DATA)) return;
        CompoundTag data = tag.getCompound(TAG_DATA);
        base.setCurrentMaxRange(data.getInt(TAG_RANGE));
        base.setMode(EnumMachineMode.values()[data.getInt(TAG_MODE)]);
        base.setMultiTargeting(data.getBoolean(TAG_MULTI_TARGETING));
        base.setAttacksMobs(data.getBoolean(TAG_ATTACKS_MOBS));
        base.setAttacksNeutrals(data.getBoolean(TAG_ATTACKS_NEUTRALS));
        base.setAttacksPlayers(data.getBoolean(TAG_ATTACKS_PLAYERS));
        base.setChanged();
    }

    private void clearData(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag != null) {
            tag.remove(TAG_DATA);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        if (hasData(stack)) {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:memory_card.has_data")
                    .withStyle(ChatFormatting.GREEN));
            CompoundTag data = stack.getTag().getCompound(TAG_DATA);
            tooltip.add(Component.translatable("tooltip.openmodularturrets:memory_card.range")
                    .append(": " + data.getInt(TAG_RANGE)).withStyle(ChatFormatting.AQUA));
        } else {
            tooltip.add(Component.translatable("tooltip.openmodularturrets:memory_card.empty")
                    .withStyle(ChatFormatting.GRAY));
        }
        tooltip.add(Component.translatable("tooltip.openmodularturrets:memory_card.usage")
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}
