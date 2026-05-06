package com.khyzs.openmodularturrets.util;

import net.minecraft.nbt.CompoundTag;

import java.util.Objects;

public class TargetingSettings {
    private boolean targetPlayers;
    private boolean targetMobs;
    private boolean targetPassive;
    private int range;
    private int maxRange;

    public TargetingSettings(boolean targetPlayers, boolean targetMobs, boolean targetPassive, int range, int maxRange) {
        this.targetPlayers = targetPlayers;
        this.targetMobs = targetMobs;
        this.targetPassive = targetPassive;
        this.range = range;
        this.maxRange = maxRange;
    }

    public static TargetingSettings readFromNBT(CompoundTag nbt) {
        if (nbt.contains("targetingSettings")) {
            CompoundTag sub = nbt.getCompound("targetingSettings");
            return new TargetingSettings(
                    sub.getBoolean("targetPlayers"),
                    sub.getBoolean("targetMobs"),
                    sub.getBoolean("targetPassive"),
                    sub.getInt("range"),
                    sub.getInt("maxRange")
            );
        }
        return new TargetingSettings(false, true, false, 10, 10);
    }

    public CompoundTag writeToNBT(CompoundTag nbt) {
        CompoundTag sub = new CompoundTag();
        sub.putBoolean("targetPlayers", this.targetPlayers);
        sub.putBoolean("targetMobs", this.targetMobs);
        sub.putBoolean("targetPassive", this.targetPassive);
        sub.putInt("range", this.range);
        sub.putInt("maxRange", this.maxRange);
        nbt.put("targetingSettings", sub);
        return nbt;
    }

    public boolean isTargetPlayers() { return targetPlayers; }
    public TargetingSettings setTargetPlayers(boolean targetPlayers) { this.targetPlayers = targetPlayers; return this; }
    public boolean isTargetMobs() { return targetMobs; }
    public TargetingSettings setTargetMobs(boolean targetMobs) { this.targetMobs = targetMobs; return this; }
    public boolean isTargetPassive() { return targetPassive; }
    public TargetingSettings setTargetPassive(boolean targetPassive) { this.targetPassive = targetPassive; return this; }
    public int getRange() { return range; }
    public TargetingSettings setRange(int range) { if (range <= maxRange && range > -1) this.range = range; return this; }
    public int getMaxRange() { return maxRange; }
    public TargetingSettings setMaxRange(int maxRange) { this.maxRange = maxRange; if (this.maxRange < this.range) this.range = this.maxRange; return this; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TargetingSettings that = (TargetingSettings) o;
        return targetPlayers == that.targetPlayers && targetMobs == that.targetMobs &&
                targetPassive == that.targetPassive && range == that.range && maxRange == that.maxRange;
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetPlayers, targetMobs, targetPassive, range, maxRange);
    }
}
