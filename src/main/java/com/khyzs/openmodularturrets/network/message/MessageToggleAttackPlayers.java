package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageToggleAttackPlayers extends BaseMessage {
    private boolean attackPlayers;

    public MessageToggleAttackPlayers() {
    }

    public MessageToggleAttackPlayers(BlockPos pos, boolean attackPlayers) {
        super(pos);
        this.attackPlayers = attackPlayers;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeBoolean(attackPlayers);
    }

    public static MessageToggleAttackPlayers decode(FriendlyByteBuf buf) {
        MessageToggleAttackPlayers msg = new MessageToggleAttackPlayers();
        msg.decodeBase(buf);
        msg.attackPlayers = buf.readBoolean();
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.setAttacksPlayers(attackPlayers);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
