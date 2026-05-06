package com.khyzs.openmodularturrets.api.permission;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TrustedPlayersManager implements IHasOwner {
    private final List<TrustedPlayer> trustedPlayers = new ArrayList<>();
    private PlayerData owner;
    private boolean useGlobal;
    private BlockEntity tile;

    public TrustedPlayersManager(PlayerData owner) {
        this.owner = owner;
        this.useGlobal = false;
    }

    public TrustedPlayersManager(PlayerData owner, BlockEntity tile) {
        this.owner = owner;
        this.useGlobal = false;
        this.tile = tile;
    }

    @Override
    public PlayerData getOwner() {
        return this.owner;
    }

    @Override
    public void setOwner(PlayerData owner) {
        this.owner = owner;
    }

    public boolean addTrustedPlayer(String name, UUID uuid) {
        if (uuid == null) return false;
        for (TrustedPlayer existPlayer : trustedPlayers) {
            if (existPlayer.getName().equalsIgnoreCase(name) || uuid.equals(existPlayer.getUuid())) {
                return false;
            }
        }
        trustedPlayers.add(new TrustedPlayer(name, uuid));
        return true;
    }

    public boolean addTrustedPlayer(TrustedPlayer player) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (trustedPlayer.equals(player)) {
                return false;
            }
        }
        if (player.getUuid() == null) return false;
        trustedPlayers.add(player);
        return true;
    }

    public boolean removeTrustedPlayer(String name) {
        for (TrustedPlayer player : trustedPlayers) {
            if (player.getName().equalsIgnoreCase(name)) {
                trustedPlayers.remove(player);
                return true;
            }
        }
        return false;
    }

    public TrustedPlayer getTrustedPlayer(String name) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (trustedPlayer.getName().equalsIgnoreCase(name)) {
                return trustedPlayer;
            }
        }
        return null;
    }

    public TrustedPlayer getTrustedPlayer(UUID uuid) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (uuid.equals(trustedPlayer.getUuid())) {
                return trustedPlayer;
            }
        }
        return null;
    }

    public TrustedPlayer getTrustedPlayer(PlayerData player) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (trustedPlayer.getUuid() != null && trustedPlayer.getUuid().equals(player.getUuid())) {
                return trustedPlayer;
            }
        }
        return null;
    }

    public boolean changePermission(String playerName, EnumAccessLevel level) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (trustedPlayer.getName().equalsIgnoreCase(playerName)) {
                trustedPlayer.setAccessLevel(level);
                return true;
            }
        }
        return false;
    }

    public boolean changePermission(String playerName, int change) {
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            if (trustedPlayer.getName().equalsIgnoreCase(playerName)) {
                int current = trustedPlayer.getAccessLevel().ordinal();
                if ((current == 0 && change == -1) || (current == 3 && change == 1)) {
                    return false;
                }
                trustedPlayer.setAccessLevel(EnumAccessLevel.fromOrdinal(current + change));
                return true;
            }
        }
        return false;
    }

    public List<TrustedPlayer> getTrustedPlayers() {
        return trustedPlayers;
    }

    public void setTrustedPlayers(List<TrustedPlayer> trustedPlayers) {
        this.trustedPlayers.clear();
        this.trustedPlayers.addAll(trustedPlayers);
    }

    public boolean useGlobal() {
        return useGlobal;
    }

    public void setUseGlobal(boolean useGlobal) {
        this.useGlobal = useGlobal;
    }

    public boolean hasTile() {
        return tile != null;
    }

    public BlockEntity getTile() {
        return tile;
    }

    public CompoundTag writeToNBT(CompoundTag nbt) {
        nbt.putBoolean("useGlobal", useGlobal);
        ListTag nbtList = new ListTag();
        for (TrustedPlayer trustedPlayer : trustedPlayers) {
            CompoundTag nbtPlayer = new CompoundTag();
            nbtPlayer.putString("name", trustedPlayer.getName());
            nbtPlayer.putInt("accessLevel", trustedPlayer.getAccessLevel().ordinal());
            if (trustedPlayer.getUuid() != null) {
                nbtPlayer.putUUID("UUID", trustedPlayer.getUuid());
            }
            nbtList.add(nbtPlayer);
        }
        nbt.put("trustedPlayers", nbtList);
        return nbt;
    }

    public void readFromNBT(CompoundTag nbt) {
        trustedPlayers.clear();
        useGlobal = nbt.getBoolean("useGlobal");
        ListTag list = nbt.getList("trustedPlayers", CompoundTag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag nbtPlayer = list.getCompound(i);
            String name = nbtPlayer.getString("name");
            if (name.isEmpty()) continue;
            TrustedPlayer trustedPlayer = new TrustedPlayer(name);
            if (nbtPlayer.contains("accessLevel")) {
                trustedPlayer.setAccessLevel(EnumAccessLevel.fromOrdinal(nbtPlayer.getInt("accessLevel")));
            }
            if (nbtPlayer.hasUUID("UUID")) {
                trustedPlayer.setUuid(nbtPlayer.getUUID("UUID"));
            }
            if (trustedPlayer.getUuid() != null) {
                trustedPlayers.add(trustedPlayer);
            }
        }
    }
}
