package com.khyzs.openmodularturrets.api.permission;

public enum EnumPlayerAccessType {
    NONE("none"),
    OWNER("owner"),
    TRUSTED("trusted"),
    OP("op");

    private final String name;

    EnumPlayerAccessType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
