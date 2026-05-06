package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageRemoveTrustedPlayer extends BaseMessage {
    private String playerName;

    public MessageRemoveTrustedPlayer() {
    }

    public MessageRemoveTrustedPlayer(BlockPos pos, String playerName) {
        super(pos);
        this.playerName = playerName;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeUtf(playerName);
    }

    public static MessageRemoveTrustedPlayer decode(FriendlyByteBuf buf) {
        MessageRemoveTrustedPlayer msg = new MessageRemoveTrustedPlayer();
        msg.decodeBase(buf);
        msg.playerName = buf.readUtf(64);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.removeTrustedPlayer(playerName);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
