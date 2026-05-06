package com.khyzs.openmodularturrets.api.permission;

public interface IHasTrustManager extends IHasOwner {
    TrustedPlayersManager getTrustManager();
}
