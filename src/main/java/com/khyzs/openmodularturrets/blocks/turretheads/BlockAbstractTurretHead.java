package com.khyzs.openmodularturrets.blocks.turretheads;

import com.khyzs.openmodularturrets.blocks.BlockAbstractTileEntity;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class BlockAbstractTurretHead extends BlockAbstractTileEntity {
    public static final BooleanProperty CONCEALED = BooleanProperty.create("concealed");

    private static final VoxelShape CONCEALED_SHAPE = Block.box(0, 0, 0, 0, 0, 0);
    private static final VoxelShape NORMAL_SHAPE = Block.box(3.2, 3.2, 3.2, 12.8, 12.8, 12.8);

    protected final Supplier<BlockEntityType<?>> blockEntityType;

    protected BlockAbstractTurretHead(Supplier<BlockEntityType<?>> blockEntityType, Properties properties) {
        super(properties);
        this.blockEntityType = blockEntityType;
        this.registerDefaultState(this.stateDefinition.any().setValue(CONCEALED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CONCEALED);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(CONCEALED) ? CONCEALED_SHAPE : NORMAL_SHAPE;
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.BLOCK;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        for (net.minecraft.core.Direction facing : net.minecraft.core.Direction.values()) {
            if (level.getBlockEntity(pos.relative(facing)) instanceof BlockEntityTurretBase) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos neighbor, boolean isMoving) {
        if (!canSurvive(state, level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    public boolean canEntityDestroy(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos) {
        return false;
    }
}
