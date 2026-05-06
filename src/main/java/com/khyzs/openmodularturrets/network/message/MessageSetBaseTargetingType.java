package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageSetBaseTargetingType extends BaseMessage {
    public MessageSetBaseTargetingType() {
    }

    public MessageSetBaseTargetingType(BlockPos pos) {
        super(pos);
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
    }

    public static MessageSetBaseTargetingType decode(FriendlyByteBuf buf) {
        MessageSetBaseTargetingType msg = new MessageSetBaseTargetingType();
        msg.decodeBase(buf);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.setMultiTargeting(!base.isMultiTargeting());
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
