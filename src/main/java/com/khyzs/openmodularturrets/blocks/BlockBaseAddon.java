package com.khyzs.openmodularturrets.blocks;

import com.khyzs.openmodularturrets.api.turret.ITurretBaseAddonBlock;
import com.khyzs.openmodularturrets.init.ModBlockEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityBaseAddon;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.AddonShapeUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.jetbrains.annotations.Nullable;

public class BlockBaseAddon extends BlockAbstractTileEntity implements ITurretBaseAddonBlock {
    public static final DirectionProperty FACING = DirectionProperty.create("facing", Direction.values());
    public static final IntegerProperty VARIANT = IntegerProperty.create("variant", 0, 1);

    private final int variant;

    public BlockBaseAddon(int variant, Properties properties) {
        super(properties);
        this.variant = variant;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(VARIANT, variant));
    }

    public int getVariant() {
        return variant;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, VARIANT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction baseDir = getBaseDirection(context.getClickedPos(), context.getLevel());
        return this.defaultBlockState().setValue(FACING, baseDir != null ? baseDir : Direction.NORTH);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityBaseAddon(ModBlockEntities.BASE_ADDON.get(), pos, state);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) return null;
        return (lvl, pos, st, be) -> {
            if (be instanceof BlockEntityBaseAddon addon) {
                BlockEntityBaseAddon.serverTick(lvl, pos, st, addon);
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
            if (level.getBlockEntity(pos) instanceof BlockEntityBaseAddon addon) {
                if (baseDir != null) {
                    addon.setOrientation(baseDir);
                }
                addon.setChanged();
            }
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;
        if (!(level.getBlockEntity(pos) instanceof BlockEntityBaseAddon addon)) return InteractionResult.PASS;
        if (addon.getBase() == null) {
            level.destroyBlock(pos, true);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos neighbor, boolean isMoving) {
        if (!level.isClientSide && !canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }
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
