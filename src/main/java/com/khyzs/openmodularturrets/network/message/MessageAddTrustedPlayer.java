package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.network.ModNetwork;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageAddTrustedPlayer extends BaseMessage {
    private String playerName;

    public MessageAddTrustedPlayer() {
    }

    public MessageAddTrustedPlayer(BlockPos pos, String playerName) {
        super(pos);
        this.playerName = playerName;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeUtf(playerName);
    }

    public static MessageAddTrustedPlayer decode(FriendlyByteBuf buf) {
        MessageAddTrustedPlayer msg = new MessageAddTrustedPlayer();
        msg.decodeBase(buf);
        msg.playerName = buf.readUtf(64);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.addTrustedPlayer(playerName);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
