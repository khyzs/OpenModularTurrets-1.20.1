package com.khyzs.openmodularturrets.api.permission;

public enum EnumAccessLevel {
    NONE(0, "none"),
    OPEN_GUI(1, "open_gui"),
    CHANGE_SETTINGS(2, "change_settings"),
    ADMIN(3, "admin");

    private final int ordinal;
    private final String name;

    EnumAccessLevel(int ordinal, String name) {
        this.ordinal = ordinal;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static EnumAccessLevel fromOrdinal(int ordinal) {
        if (ordinal >= 0 && ordinal < values().length) {
            return values()[ordinal];
        }
        return NONE;
    }
}
