package com.khyzs.openmodularturrets.api.network;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public interface INetworkTile {
    @Nullable
    OMTNetwork getNetwork();

    void setNetwork(@Nullable OMTNetwork network);

    String getDeviceName();

    BlockPos getPosition();

    default void recursAddDevice(Level level, OMTNetwork network, BlockPos pos, @Nullable Direction from) {
        if (level.isLoaded(pos)) {
            for (Direction facing : Direction.values()) {
                BlockEntity te = level.getBlockEntity(pos.relative(facing));
                if (!facing.equals(from) && te instanceof INetworkTile netTile) {
                    OMTNetwork remoteNetwork = netTile.getNetwork();
                    if (remoteNetwork == null) {
                        netTile.setNetwork(network);
                        netTile.recursAddDevice(level, network, pos.relative(facing), facing.getOpposite());
                    } else if (!remoteNetwork.getUuid().equals(network.getUuid())) {
                        remoteNetwork.mergeNetwork(network);
                    }
                }
            }
        }
    }

    default OMTNetwork createNetwork(Level level) {
        OMTNetwork network = new OMTNetwork(level);
        network.addDevice(this);
        recursAddDevice(level, network, this.getPosition(), null);
        return network;
    }
}
