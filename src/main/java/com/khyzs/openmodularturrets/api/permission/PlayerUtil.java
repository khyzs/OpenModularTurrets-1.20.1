package com.khyzs.openmodularturrets.api.permission;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

import javax.annotation.Nullable;

public final class PlayerUtil {
    private PlayerUtil() {
    }

    @Nullable
    public static TrustedPlayer getTrustedPlayer(Player player, IHasOwner ownedBlock) {
        if (ownedBlock instanceof IHasTrustManager) {
            return ((IHasTrustManager) ownedBlock).getTrustManager().getTrustedPlayer(new PlayerData(player));
        }
        return null;
    }

    public static boolean isPlayerOP(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            return serverPlayer.hasPermissions(4);
        }
        return false;
    }

    public static EnumPlayerAccessType getPlayerAccessType(Player player, IHasOwner ownedBlock) {
        if (ownedBlock != null && ownedBlock.getOwner() != null) {
            if (ownedBlock.getOwner().getUuid().equals(player.getUUID())) {
                return EnumPlayerAccessType.OWNER;
            }
        }
        if (getTrustedPlayer(player, ownedBlock) != null) {
            return EnumPlayerAccessType.TRUSTED;
        }
        return EnumPlayerAccessType.NONE;
    }

    public static boolean isPlayerTrusted(Player player, IHasOwner ownedBlock) {
        return getTrustedPlayer(player, ownedBlock) != null;
    }

    public static boolean isPlayerOwner(Player checkPlayer, IHasOwner ownedBlock) {
        if (ownedBlock == null || ownedBlock.getOwner() == null) return false;
        return ownedBlock.getOwner().getUuid().equals(checkPlayer.getUUID());
    }

    public static boolean isPlayerAdmin(Player player, IHasOwner ownedBlock) {
        TrustedPlayer trustedPlayer = getTrustedPlayer(player, ownedBlock);
        return isPlayerOwner(player, ownedBlock) || (trustedPlayer != null &&
                trustedPlayer.getAccessLevel() == EnumAccessLevel.ADMIN);
    }

    public static boolean canPlayerChangeSetting(Player player, IHasOwner ownedBlock) {
        TrustedPlayer trustedPlayer = getTrustedPlayer(player, ownedBlock);
        return isPlayerAdmin(player, ownedBlock) || (trustedPlayer != null &&
                trustedPlayer.getAccessLevel() == EnumAccessLevel.CHANGE_SETTINGS);
    }

    public static boolean canPlayerAccessBlock(Player player, IHasOwner ownedBlock) {
        TrustedPlayer trustedPlayer = getTrustedPlayer(player, ownedBlock);
        return canPlayerChangeSetting(player, ownedBlock) || (trustedPlayer != null &&
                trustedPlayer.getAccessLevel() == EnumAccessLevel.OPEN_GUI);
    }

    public static EnumAccessLevel getPlayerAccessLevel(Player player, IHasOwner ownedBlock) {
        if (isPlayerOwner(player, ownedBlock)) return EnumAccessLevel.ADMIN;
        if (isPlayerAdmin(player, ownedBlock)) return EnumAccessLevel.ADMIN;
        if (canPlayerChangeSetting(player, ownedBlock)) return EnumAccessLevel.CHANGE_SETTINGS;
        if (canPlayerAccessBlock(player, ownedBlock)) return EnumAccessLevel.OPEN_GUI;
        return EnumAccessLevel.NONE;
    }
}
