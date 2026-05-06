package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageModifyPermissions extends BaseMessage {
    private String playerName;
    private String permission;
    private boolean canDo;

    public MessageModifyPermissions() {
    }

    public MessageModifyPermissions(BlockPos pos, String playerName, String permission, boolean canDo) {
        super(pos);
        this.playerName = playerName;
        this.permission = permission;
        this.canDo = canDo;
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
        buf.writeUtf(playerName);
        buf.writeUtf(permission);
        buf.writeBoolean(canDo);
    }

    public static MessageModifyPermissions decode(FriendlyByteBuf buf) {
        MessageModifyPermissions msg = new MessageModifyPermissions();
        msg.decodeBase(buf);
        msg.playerName = buf.readUtf(64);
        msg.permission = buf.readUtf(32);
        msg.canDo = buf.readBoolean();
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            for (TrustedPlayer tp : base.getTrustedPlayers()) {
                if (tp.getName().equals(playerName)) {
                    switch (permission) {
                        case "gui" -> tp.setAccessLevel(canDo ? EnumAccessLevel.OPEN_GUI : EnumAccessLevel.NONE);
                        case "targeting" -> tp.setAccessLevel(canDo ? EnumAccessLevel.CHANGE_SETTINGS : EnumAccessLevel.OPEN_GUI);
                        case "isAdmin" -> tp.setAccessLevel(canDo ? EnumAccessLevel.ADMIN : EnumAccessLevel.CHANGE_SETTINGS);
                    }
                    break;
                }
            }
            base.setChanged();
            base.markBlockForUpdate();
        });
        ctx.get().setPacketHandled(true);
    }
}
