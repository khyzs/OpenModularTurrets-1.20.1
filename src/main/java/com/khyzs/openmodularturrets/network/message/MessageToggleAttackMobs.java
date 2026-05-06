package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageToggleAttackMobs extends BaseMessage {
    private boolean attackMobs;

    public MessageToggleAttackMobs() {
    }

    public MessageToggleAttackMobs(BlockPos pos, boolean attackMobs) {
        super(pos);
        this.attackMobs = attackMobs;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeBoolean(attackMobs);
    }

    public static MessageToggleAttackMobs decode(FriendlyByteBuf buf) {
        MessageToggleAttackMobs msg = new MessageToggleAttackMobs();
        msg.decodeBase(buf);
        msg.attackMobs = buf.readBoolean();
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.setAttacksMobs(attackMobs);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
