package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageToggleAttackNeutrals extends BaseMessage {
    private boolean attackNeutrals;

    public MessageToggleAttackNeutrals() {
    }

    public MessageToggleAttackNeutrals(BlockPos pos, boolean attackNeutrals) {
        super(pos);
        this.attackNeutrals = attackNeutrals;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeBoolean(attackNeutrals);
    }

    public static MessageToggleAttackNeutrals decode(FriendlyByteBuf buf) {
        MessageToggleAttackNeutrals msg = new MessageToggleAttackNeutrals();
        msg.decodeBase(buf);
        msg.attackNeutrals = buf.readBoolean();
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.setAttacksNeutrals(attackNeutrals);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
