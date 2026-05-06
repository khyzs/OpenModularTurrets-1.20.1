package com.khyzs.openmodularturrets.blocks;

import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.config.ServerConfig;
import com.khyzs.openmodularturrets.init.ModBlockEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.items.IItemHandlerModifiable;
import org.jetbrains.annotations.Nullable;

public class BlockTurretBase extends BlockAbstractTileEntity {
    private final int tier;

    public BlockTurretBase(int tier, Properties properties) {
        super(properties);
        this.tier = tier;
    }

    public int getTier() {
        return tier;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityTurretBase(ModBlockEntities.TURRET_BASE.get(), pos, state);
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.BLOCK;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        for (Direction facing : Direction.values()) {
            if (level.getBlockEntity(pos.relative(facing)) instanceof BlockEntityTurretBase) return false;
        }
        return true;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;

        ItemStack heldItem = player.getItemInHand(hand);
        BlockEntityTurretBase base = level.getBlockEntity(pos) instanceof BlockEntityTurretBase b ? b : null;
        if (base == null) return InteractionResult.PASS;

        if (player.isSecondaryUseActive() && ModConfig.COMMON.allowBaseCamo.get() && heldItem.isEmpty()) {
            if (isOwnerOrAdmin(player, base)) {
                base.setCamoState(state);
                base.setChanged();
                level.sendBlockUpdated(pos, state, state, 3);
            } else {
                player.sendSystemMessage(Component.translatable("status.openmodularturrets:ownership")
                        .withStyle(ChatFormatting.RED));
            }
            return InteractionResult.SUCCESS;
        }

        if (!player.isSecondaryUseActive() && ModConfig.COMMON.allowBaseCamo.get() && !heldItem.isEmpty()) {
            Block heldBlock = Block.byItem(heldItem.getItem());
            if (heldBlock != null && heldBlock != Blocks.AIR && heldBlock != this && heldBlock.defaultBlockState().isSolidRender(level, pos)) {
                if (isOwnerOrAdmin(player, base)) {
                    base.setCamoState(heldBlock.defaultBlockState());
                    base.setChanged();
                    level.sendBlockUpdated(pos, state, state, 3);
                } else {
                    player.sendSystemMessage(Component.translatable("status.openmodularturrets:ownership")
                            .withStyle(ChatFormatting.RED));
                }
                return InteractionResult.SUCCESS;
            }
        }

        if (!player.isSecondaryUseActive()) {
            TrustedPlayer tp = PlayerUtil.getTrustedPlayer(player, base);
            if (tp != null && tp.getAccessLevel().ordinal() >= EnumAccessLevel.OPEN_GUI.ordinal()) {
                openGui(level, pos, player, base);
                return InteractionResult.CONSUME;
            } else if (PlayerUtil.isPlayerOwner(player, base)) {
                openGui(level, pos, player, base);
                return InteractionResult.CONSUME;
            } else {
                player.sendSystemMessage(Component.translatable("status.openmodularturrets:ownership")
                        .withStyle(ChatFormatting.RED));
            }
        }

        return InteractionResult.SUCCESS;
    }

    private void openGui(Level level, BlockPos pos, Player player, BlockEntityTurretBase base) {
        if (player instanceof ServerPlayer serverPlayer) {
            base.markBlockForUpdate();
            com.khyzs.openmodularturrets.network.ModNetwork.sendToPlayer(
                    new com.khyzs.openmodularturrets.network.message.MessageTurretBaseSync(base), serverPlayer);
            net.minecraftforge.network.NetworkHooks.openScreen(serverPlayer, base, (buf) -> {
                buf.writeBlockPos(pos);
                buf.writeInt(base.getTier());
            });
        }
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos neighbor, boolean isMoving) {
        if (!level.isClientSide) {
            if (level.getBlockEntity(pos) instanceof BlockEntityTurretBase base) {
                base.setRedstone(level.hasNeighborSignal(pos));
            }
        }
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        if (!level.isClientSide && placer instanceof ServerPlayer player) {
            if (level.getBlockEntity(pos) instanceof BlockEntityTurretBase base) {
                base.setCamoState(state);
                base.setOwner(new com.khyzs.openmodularturrets.api.permission.PlayerData(player));
                base.setRedstone(level.hasNeighborSignal(pos));
                base.setChanged();
            }
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            if (level.getBlockEntity(pos) instanceof BlockEntityTurretBase base) {
                IItemHandlerModifiable inv = base.getInventory();
                for (int i = 0; i < inv.getSlots(); i++) {
                    ItemStack stack = inv.getStackInSlot(i);
                    if (!stack.isEmpty()) {
                        Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
                    }
                }
                level.updateNeighbourForOutputSignal(pos, this);
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public float getDestroyProgress(BlockState state, Player player, BlockGetter level, BlockPos pos) {
        int hardness = getTierConfig(tier).hardness.get();
        return player.getDigSpeed(state, pos) / hardness;
    }

    @Override
    public float getExplosionResistance() {
        return 5.0F;
    }

    private boolean isOwnerOrAdmin(Player player, BlockEntityTurretBase base) {
        return PlayerUtil.isPlayerOwner(player, base);
    }

    public static ServerConfig.TurretBaseConfig getTierConfig(int tier) {
        return BlockEntityTurretBase.getTierConfig(tier);
    }
}
