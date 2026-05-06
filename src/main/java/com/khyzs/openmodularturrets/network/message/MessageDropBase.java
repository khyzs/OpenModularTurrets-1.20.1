package com.khyzs.openmodularturrets.network.message;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageDropBase extends BaseMessage {
    public MessageDropBase() {
    }

    public MessageDropBase(BlockPos pos) {
        super(pos);
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
    }

    public static MessageDropBase decode(FriendlyByteBuf buf) {
        MessageDropBase msg = new MessageDropBase();
        msg.decodeBase(buf);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            Level level = player.level();
            level.destroyBlock(pos, true);
        });
        ctx.get().setPacketHandled(true);
    }
}
