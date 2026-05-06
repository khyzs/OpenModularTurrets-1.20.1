package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import com.khyzs.openmodularturrets.util.WorldUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MessageDropTurrets extends BaseMessage {
    public MessageDropTurrets() {
    }

    public MessageDropTurrets(BlockPos pos) {
        super(pos);
    }

    public void encode(FriendlyByteBuf buf) {
        encodeBase(buf);
    }

    public static MessageDropTurrets decode(FriendlyByteBuf buf) {
        MessageDropTurrets msg = new MessageDropTurrets();
        msg.decodeBase(buf);
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var player = ctx.get().getSender();
            var base = getBase(player);
            if (base == null || !isOwnerOrAdmin(player, base)) return;
            Level level = player.level();
            //只拆除相邻的炮塔头部,不拆除基座自身
            for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, pos)) {
                if (be instanceof BlockEntityTurretHead) {
                    level.destroyBlock(be.getBlockPos(), true);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
