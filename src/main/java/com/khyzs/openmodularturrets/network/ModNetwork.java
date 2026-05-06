package com.khyzs.openmodularturrets.network;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.network.message.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.concurrent.atomic.AtomicInteger;

public final class ModNetwork {
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    private static final AtomicInteger ID = new AtomicInteger(0);

    private ModNetwork() {
    }

    private static int nextId() {
        return ID.getAndIncrement();
    }

    public static void register() {
        INSTANCE.messageBuilder(MessageAddTrustedPlayer.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageAddTrustedPlayer::encode).decoder(MessageAddTrustedPlayer::decode)
                .consumerNetworkThread(MessageAddTrustedPlayer::handle).add();
        INSTANCE.messageBuilder(MessageRemoveTrustedPlayer.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageRemoveTrustedPlayer::encode).decoder(MessageRemoveTrustedPlayer::decode)
                .consumerNetworkThread(MessageRemoveTrustedPlayer::handle).add();
        INSTANCE.messageBuilder(MessageToggleAttackMobs.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageToggleAttackMobs::encode).decoder(MessageToggleAttackMobs::decode)
                .consumerNetworkThread(MessageToggleAttackMobs::handle).add();
        INSTANCE.messageBuilder(MessageToggleAttackNeutrals.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageToggleAttackNeutrals::encode).decoder(MessageToggleAttackNeutrals::decode)
                .consumerNetworkThread(MessageToggleAttackNeutrals::handle).add();
        INSTANCE.messageBuilder(MessageToggleAttackPlayers.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageToggleAttackPlayers::encode).decoder(MessageToggleAttackPlayers::decode)
                .consumerNetworkThread(MessageToggleAttackPlayers::handle).add();
        INSTANCE.messageBuilder(MessageAdjustMaxRange.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageAdjustMaxRange::encode).decoder(MessageAdjustMaxRange::decode)
                .consumerNetworkThread(MessageAdjustMaxRange::handle).add();
        INSTANCE.messageBuilder(MessageDropTurrets.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageDropTurrets::encode).decoder(MessageDropTurrets::decode)
                .consumerNetworkThread(MessageDropTurrets::handle).add();
        INSTANCE.messageBuilder(MessageDropBase.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageDropBase::encode).decoder(MessageDropBase::decode)
                .consumerNetworkThread(MessageDropBase::handle).add();
        INSTANCE.messageBuilder(MessageModifyPermissions.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageModifyPermissions::encode).decoder(MessageModifyPermissions::decode)
                .consumerNetworkThread(MessageModifyPermissions::handle).add();
        INSTANCE.messageBuilder(MessageSetBaseTargetingType.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageSetBaseTargetingType::encode).decoder(MessageSetBaseTargetingType::decode)
                .consumerNetworkThread(MessageSetBaseTargetingType::handle).add();
        INSTANCE.messageBuilder(MessageToggleMode.class, nextId(), NetworkDirection.PLAY_TO_SERVER)
                .encoder(MessageToggleMode::encode).decoder(MessageToggleMode::decode)
                .consumerNetworkThread(MessageToggleMode::handle).add();
        INSTANCE.messageBuilder(MessageTurretBaseSync.class, nextId(), NetworkDirection.PLAY_TO_CLIENT)
                .encoder(MessageTurretBaseSync::encode).decoder(MessageTurretBaseSync::decode)
                .consumerNetworkThread(MessageTurretBaseSync::handle).add();
    }

    public static <MSG> void sendToServer(MSG message) {
        INSTANCE.sendToServer(message);
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        INSTANCE.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static <MSG> void sendToAllAround(MSG message, PacketDistributor.TargetPoint point) {
        INSTANCE.send(PacketDistributor.NEAR.with(() -> point), message);
    }
}
