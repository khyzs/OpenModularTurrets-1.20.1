package com.khyzs.openmodularturrets.item;

import net.minecraft.world.item.Item;

public class IntermediateItem extends Item {
    private final IntermediateType intermediateType;
    private final int tier;

    public IntermediateItem(IntermediateType intermediateType, int tier, Properties props) {
        super(props);
        this.intermediateType = intermediateType;
        this.tier = tier;
    }

    public IntermediateType getIntermediateType() {
        return intermediateType;
    }

    public int getTier() {
        return tier;
    }

    public enum IntermediateType {
        SENSOR,
        CHAMBER,
        BARREL,
        IO_BUS;

        public String getSerializedName() {
            return name().toLowerCase();
        }
    }
}
