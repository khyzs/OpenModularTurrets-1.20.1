package com.khyzs.openmodularturrets.api.permission;

import java.util.Objects;
import java.util.UUID;

public class TrustedPlayer {
    private String name;
    private UUID uuid;
    private EnumAccessLevel accessLevel = EnumAccessLevel.NONE;
    private boolean hacked = false;

    public TrustedPlayer(String name) {
        this.name = name;
    }

    public TrustedPlayer(String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
    }

    public TrustedPlayer(String name, UUID uuid, EnumAccessLevel accessLevel) {
        this.name = name;
        this.uuid = uuid;
        this.accessLevel = accessLevel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public EnumAccessLevel getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(EnumAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public boolean isHacked() {
        return hacked;
    }

    public void setHacked(boolean hacked) {
        this.hacked = hacked;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TrustedPlayer that = (TrustedPlayer) o;
        return Objects.equals(uuid, that.uuid) && name.equalsIgnoreCase(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), uuid);
    }
}
