package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.util.EnumMachineMode;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageToggleMode extends BaseMessage {
    public MessageToggleMode() {
    }

    public MessageToggleMode(BlockPos pos) {
        super(pos);
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
    }

    public static MessageToggleMode decode(FriendlyByteBuf buf) {
        MessageToggleMode msg = new MessageToggleMode();
        msg.decodeBase(buf);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            EnumMachineMode[] modes = EnumMachineMode.values();
            base.setMode(modes[(base.getMode().ordinal() + 1) % modes.length]);
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
