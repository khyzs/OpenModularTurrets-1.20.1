package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageAdjustMaxRange extends BaseMessage {
    private int range;

    public MessageAdjustMaxRange() {
    }

    public MessageAdjustMaxRange(BlockPos pos, int range) {
        super(pos);
        this.range = range;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeVarInt(range);
    }

    public static MessageAdjustMaxRange decode(FriendlyByteBuf buf) {
        MessageAdjustMaxRange msg = new MessageAdjustMaxRange();
        msg.decodeBase(buf);
        msg.range = buf.readVarInt();
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            base.setCurrentMaxRange(range);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
