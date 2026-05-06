package com.khyzs.openmodularturrets.blocks.turretheads;

import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityRailGunTurret;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityRelativisticTurret;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTeleporterTurret;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import com.khyzs.openmodularturrets.util.TurretHeadShapeUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Vector3f;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class BlockTurretHeadBlock extends BlockAbstractTurretHead {

    public BlockTurretHeadBlock(Supplier<BlockEntityType<?>> blockEntityType, Properties properties) {
        super(blockEntityType, properties);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return blockEntityType.get().create(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) {
            return (lvl, pos, st, be) -> {
                if (be instanceof BlockEntityTurretHead head) {
                    head.updateRotationAnimation();
                }
            };
        }
        return (lvl, pos, st, be) -> {
            if (be instanceof BlockEntityTurretHead head) {
                BlockEntityTurretHead.serverTick(lvl, pos, st, head);
            }
        };
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (state.getValue(CONCEALED)) {
            return TurretHeadShapeUtil.getConcealedShape();
        }
        if (level.getBlockEntity(pos) instanceof BlockEntityTurretHead head) {
            Direction facing = head.getTurretBaseFacing();
            if (facing != null) {
                return TurretHeadShapeUtil.getShape(facing);
            }
        }
        return TurretHeadShapeUtil.getDefaultShape();
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(CONCEALED)) return;

        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof BlockEntityRelativisticTurret) {
            DustParticleOptions dust = new DustParticleOptions(new Vector3f(0.784F, 0.784F, 0.784F), 1.0F);
            for (int i = 0; i < 6; i++) {
                level.addParticle(dust,
                        pos.getX() + (random.nextGaussian() / 10.0) + 0.5F,
                        pos.getY() + 0.5F,
                        pos.getZ() + (random.nextGaussian() / 10.0) + 0.5F,
                        0, 0, 0);
            }
        } else if (be instanceof BlockEntityTeleporterTurret teleporter) {
            if (teleporter.consumeTeleportParticles()) {
                for (int i = 0; i < 26; i++) {
                    float offsetX = (random.nextFloat() - 0.5F) * 0.2F;
                    float offsetY = (random.nextFloat() - 0.5F) * 0.2F;
                    float offsetZ = (random.nextFloat() - 0.5F) * 0.2F;
                    level.addParticle(ParticleTypes.PORTAL,
                            pos.getX() + 0.5F + random.nextGaussian(),
                            pos.getY() + 0.5F + random.nextGaussian(),
                            pos.getZ() + 0.5F + random.nextGaussian(),
                            offsetX, offsetY, offsetZ);
                }
            }
        } else if (be instanceof BlockEntityRailGunTurret) {
            DustParticleOptions dust = new DustParticleOptions(new Vector3f(0.0F, 0.196F, 0.784F), 1.0F);
            for (int i = 0; i < 6; i++) {
                level.addParticle(dust,
                        pos.getX() + (random.nextGaussian() / 10.0) + 0.5F,
                        pos.getY(),
                        pos.getZ() + (random.nextGaussian() / 10.0) + 0.5F,
                        0, 0, 0);
            }
        }
    }
}
