package com.khyzs.openmodularturrets.api.permission;

public interface IHasOwner {
    PlayerData getOwner();

    void setOwner(PlayerData owner);
}
