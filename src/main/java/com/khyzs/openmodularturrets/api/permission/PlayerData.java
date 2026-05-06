package com.khyzs.openmodularturrets.api.permission;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;

import java.util.UUID;

public final class PlayerData {
    private final UUID uuid;
    private final String name;
    private String teamName = "";

    public PlayerData(UUID uuid, String name) {
        this.uuid = uuid;
        this.name = name;
    }

    public PlayerData(UUID uuid, String name, String teamName) {
        this.uuid = uuid;
        this.name = name;
        this.teamName = teamName != null ? teamName : "";
    }

    public PlayerData(Player player) {
        this.uuid = player.getUUID();
        this.name = player.getName().getString();
        if (player.getTeam() != null) {
            this.teamName = player.getTeam().getName();
        }
    }

    public static PlayerData readFromNBT(CompoundTag tag) {
        UUID uuid = tag.getUUID("uuid");
        String name = tag.getString("name");
        String teamName = tag.contains("team_name") ? tag.getString("team_name") : "";
        return new PlayerData(uuid, name, teamName);
    }

    public CompoundTag writeToNBT(CompoundTag tag) {
        tag.putUUID("uuid", this.uuid);
        tag.putString("name", this.name);
        if (!this.teamName.isEmpty()) {
            tag.putString("team_name", this.teamName);
        }
        return tag;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PlayerData that = (PlayerData) o;
        return uuid.equals(that.uuid);
    }

    @Override
    public int hashCode() {
        return uuid.hashCode();
    }
}
