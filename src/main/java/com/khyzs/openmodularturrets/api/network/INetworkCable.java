package com.khyzs.openmodularturrets.api.network;

import net.minecraft.core.Direction;

public interface INetworkCable extends INetworkTile {
    boolean shouldConnect(Direction side);

    OMTNetwork getConnectedNetwork();
}
