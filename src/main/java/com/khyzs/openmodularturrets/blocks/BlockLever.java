package com.khyzs.openmodularturrets.blocks;

import com.khyzs.openmodularturrets.init.ModBlockEntities;
import com.khyzs.openmodularturrets.tileentity.BlockEntityLever;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class BlockLever extends BlockAbstractTileEntity {
    //ROTATION 0-3, 对应南/西/北/东
    public static final IntegerProperty ROTATION = IntegerProperty.create("rotation", 0, 3);
    private static final VoxelShape LEVER_SHAPE = Block.box(1.6, 1.6, 1.6, 14.4, 14.4, 14.4);

    public BlockLever(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(ROTATION, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ROTATION);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityLever(ModBlockEntities.LEVER.get(), pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return LEVER_SHAPE;
    }

    @Override
    public boolean canSurvive(BlockState state, net.minecraft.world.level.LevelReader level, BlockPos pos) {
        return isBaseValid(level, pos.north()) || isBaseValid(level, pos.east())
                || isBaseValid(level, pos.south()) || isBaseValid(level, pos.west());
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable net.minecraft.world.entity.LivingEntity placer, net.minecraft.world.item.ItemStack stack) {
        if (!level.isClientSide) {
            float l = 0F;
            if (isBaseValid(level, pos.east())) l = 270F;
            if (isBaseValid(level, pos.west())) l = 90F;
            if (isBaseValid(level, pos.south())) l = 0F;
            if (isBaseValid(level, pos.north())) l = 180F;
            int rot = Mth.floor((double) (l * 4.0F / 360.0F) + 0.5D) & 3;
            level.setBlock(pos, state.setValue(ROTATION, rot), 3);
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide) return InteractionResult.SUCCESS;

        Direction baseFacing = TurretHeadUtil.getTurretBaseFacing(level, pos);
        if (baseFacing == Direction.UP || baseFacing == Direction.DOWN) {
            return InteractionResult.CONSUME;
        }

        BlockEntityLever lever = level.getBlockEntity(pos) instanceof BlockEntityLever l ? l : null;
        if (lever == null) return InteractionResult.CONSUME;

        int rotation = state.getValue(ROTATION);
        int angle = rotation * 90;

        BlockPos basePos = switch (angle) {
            case 0 -> pos.south();
            case 90 -> pos.west();
            case 180 -> pos.north();
            case 270 -> pos.east();
            default -> pos;
        };

        if (level.getBlockEntity(basePos) instanceof BlockEntityTurretBase base && base.getTier() == 1) {
            lever.activate(base);
        }

        return InteractionResult.CONSUME;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos neighbor, boolean isMoving) {
        if (!level.isClientSide && !canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    private boolean isBaseValid(net.minecraft.world.level.LevelReader level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof BlockEntityTurretBase base && base.getTier() == 1;
    }
}
