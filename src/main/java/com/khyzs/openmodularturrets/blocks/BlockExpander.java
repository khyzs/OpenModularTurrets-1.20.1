package com.khyzs.openmodularturrets.blocks;

import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonBlock;
import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.init.ModBlockEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityExpander;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.AddonShapeUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.jetbrains.annotations.Nullable;

public class BlockExpander extends BlockAbstractTileEntity implements ITurretBaseAddonBlock {
    public static final DirectionProperty FACING = DirectionProperty.create("facing", Direction.values());
    public static final IntegerProperty TIER = IntegerProperty.create("tier", 1, 5);
    public static final BooleanProperty POWER = BooleanProperty.create("power");

    private final boolean powerExpander;
    private final int tier;

    public BlockExpander(boolean powerExpander, int tier, Properties properties) {
        super(properties);
        this.powerExpander = powerExpander;
        this.tier = tier;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(TIER, tier)
                .setValue(POWER, powerExpander));
    }

    public boolean isPowerExpander() {
        return powerExpander;
    }

    public int getExpanderTier() {
        return tier;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, TIER, POWER);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction baseDir = getBaseDirection(context.getClickedPos(), context.getLevel());
        return this.defaultBlockState().setValue(FACING, baseDir != null ? baseDir : Direction.NORTH);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        BlockEntityExpander expander = new BlockEntityExpander(ModBlockEntities.EXPANDER.get(), pos, state);
        expander.initExpander(powerExpander, tier);
        return expander;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) return null;
        return (lvl, pos, st, be) -> {
            if (be instanceof BlockEntityExpander expander) {
                BlockEntityExpander.serverTick(lvl, pos, st, expander);
            }
        };
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return AddonShapeUtil.getAddonShape(state.getValue(FACING));
    }

    @Override
    public boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader level, BlockPos pos) {
        for (Direction dir : Direction.values()) {
            if (level.getBlockEntity(pos.relative(dir)) instanceof BlockEntityTurretBase) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable net.minecraft.world.entity.LivingEntity placer, net.minecraft.world.item.ItemStack stack) {
        if (!level.isClientSide) {
            Direction baseDir = findBaseDirection(level, pos);
            if (baseDir != null) {
                level.setBlock(pos, state.setValue(FACING, baseDir), 3);
            }
            if (level.getBlockEntity(pos) instanceof BlockEntityExpander expander) {
                if (baseDir != null) {
                    expander.setOrientation(baseDir);
                }
                BlockEntityTurretBase base = expander.getBase();
                if (base != null) {
                    expander.setOwner(base.getOwner());
                }
                expander.setChanged();
            }
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (powerExpander) return InteractionResult.PASS;

        if (!(level.getBlockEntity(pos) instanceof BlockEntityExpander expander)) return InteractionResult.PASS;
        BlockEntityTurretBase base = expander.getBase();
        if (base == null) {
            level.destroyBlock(pos, true);
            return InteractionResult.CONSUME;
        }

        TrustedPlayer tp = PlayerUtil.getTrustedPlayer(player, base);
        if (tp != null && tp.getAccessLevel().ordinal() >= EnumAccessLevel.OPEN_GUI.ordinal()) {
            openExpanderGui(level, pos, player, expander);
            return InteractionResult.CONSUME;
        }
        if (PlayerUtil.isPlayerOwner(player, base)) {
            if (player.isSecondaryUseActive() && player.getItemInHand(hand).isEmpty()) {
                level.destroyBlock(pos, true);
                return InteractionResult.CONSUME;
            }
            openExpanderGui(level, pos, player, expander);
            return InteractionResult.CONSUME;
        }
        player.sendSystemMessage(Component.translatable("status.openmodularturrets:ownership").withStyle(ChatFormatting.RED));
        return InteractionResult.SUCCESS;
    }

    private void openExpanderGui(Level level, BlockPos pos, Player player, BlockEntityExpander expander) {
        if (expander.isPowerExpander()) return;
        net.minecraftforge.network.NetworkHooks.openScreen((net.minecraft.server.level.ServerPlayer) player,
                new net.minecraft.world.MenuProvider() {
                    @Override
                    public net.minecraft.network.chat.Component getDisplayName() {
                        return net.minecraft.network.chat.Component.translatable("block.openmodularturrets.expander_inv_tier_one");
                    }

                    @Override
                    public net.minecraft.world.inventory.AbstractContainerMenu createMenu(int id, Inventory inv, Player player) {
                        return new com.khyzs.openmodularturrets.client.gui.container.ExpanderInvMenu(id, inv, pos);
                    }
                }, pos);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos neighbor, boolean isMoving) {
        if (!level.isClientSide && !canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            if (level.getBlockEntity(pos) instanceof BlockEntityExpander expander) {
                if (!expander.isPowerExpander()) {
                    for (int i = 0; i < expander.getInventory().getSlots(); i++) {
                        ItemStack stack = expander.getInventory().getStackInSlot(i);
                        if (!stack.isEmpty()) {
                            Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
                        }
                    }
                }
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public boolean canPlaceAt(net.minecraft.core.BlockPos pos, net.minecraft.world.level.LevelReader level) {
        return canSurvive(level.getBlockState(pos), level, pos);
    }

    @Override
    public Direction getBaseDirection(net.minecraft.core.BlockPos pos, net.minecraft.world.level.LevelReader level) {
        for (Direction dir : Direction.values()) {
            if (level.getBlockEntity(pos.relative(dir)) instanceof BlockEntityTurretBase) {
                return dir;
            }
        }
        return null;
    }

    @Nullable
    private Direction findBaseDirection(Level level, BlockPos pos) {
        return getBaseDirection(pos, level);
    }
}
