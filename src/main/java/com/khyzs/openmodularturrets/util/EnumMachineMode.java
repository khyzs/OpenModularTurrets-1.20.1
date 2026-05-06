package com.khyzs.openmodularturrets.util;

public enum EnumMachineMode {
    ALWAYS_ON,
    ALWAYS_OFF,
    INVERTED,
    NONINVERTED;

    public EnumMachineMode next() {
        EnumMachineMode[] modes = values();
        return modes[(ordinal() + 1) % modes.length];
    }
}
