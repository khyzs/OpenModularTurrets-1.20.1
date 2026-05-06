package com.khyzs.openmodularturrets.api.network;

import com.khyzs.openmodularturrets.power.OMEnergyStorage;

public interface IPowerExchangeTile extends INetworkTile {
    boolean requiresEnergy();

    boolean deliversEnergy();

    OMEnergyStorage getEnergyStorage();
}
