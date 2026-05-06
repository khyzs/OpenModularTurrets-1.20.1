package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public abstract class BaseMessage {
    protected BlockPos pos;

    protected BaseMessage() {
    }

    protected BaseMessage(BlockPos pos) {
        this.pos = pos;
    }

    protected void encodeBase(FriendlyByteBuf buf) {
        buf.writeBlockPos(pos);
    }

    protected void decodeBase(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
    }

    @Nullable
    protected BlockEntityTurretBase getBase(ServerPlayer player) {
        if (player == null || player.level() == null) return null;
        Level level = player.level();
        if (!level.isLoaded(pos)) return null;
        BlockEntity be = level.getBlockEntity(pos);
        if (!(be instanceof BlockEntityTurretBase base)) return null;
        return base;
    }

    protected boolean isOwnerOrAdmin(ServerPlayer player, BlockEntityTurretBase base) {
        return PlayerUtil.isPlayerOwner(player, base);
    }
}
