package com.khyzs.openmodularturrets.network.message;

import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.BlockUtil;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class MessageTurretBaseSync {
    private BlockPos pos;
    private int tier;
    private long storedEnergy;
    private long maxEnergy;
    private int maxRange;
    private int upperBoundMaxRange;
    private int kills;
    private int playerKills;
    private boolean attacksMobs;
    private boolean attacksNeutrals;
    private boolean attacksPlayers;
    private boolean multiTargeting;
    private int modeOrdinal;
    private List<TrustedPlayer> trustedPlayers;
    private CompoundTag camoTag;

    public MessageTurretBaseSync() {
    }

    public MessageTurretBaseSync(BlockEntityTurretBase base) {
        this.pos = base.getBlockPos();
        this.tier = base.getTier();
        this.storedEnergy = base.getStoredEnergy();
        this.maxEnergy = base.getMaxEnergy();
        this.maxRange = base.getCurrentMaxRange();
        this.upperBoundMaxRange = base.getUpperBoundMaxRange();
        this.kills = base.getKills();
        this.playerKills = base.getPlayerKills();
        this.attacksMobs = base.isAttacksMobs();
        this.attacksNeutrals = base.isAttacksNeutrals();
        this.attacksPlayers = base.isAttacksPlayers();
        this.multiTargeting = base.isMultiTargeting();
        this.modeOrdinal = base.getMode().ordinal();
        this.trustedPlayers = new ArrayList<>(base.getTrustedPlayers());
        if (base.getCamoState() != null) {
            this.camoTag = new CompoundTag();
            BlockUtil.writeBlockStateToNBT(this.camoTag, base.getCamoState());
        }
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeBlockPos(pos);
        buf.writeVarInt(tier);
        buf.writeVarLong(storedEnergy);
        buf.writeVarLong(maxEnergy);
        buf.writeVarInt(maxRange);
        buf.writeVarInt(upperBoundMaxRange);
        buf.writeVarInt(kills);
        buf.writeVarInt(playerKills);
        buf.writeBoolean(attacksMobs);
        buf.writeBoolean(attacksNeutrals);
        buf.writeBoolean(attacksPlayers);
        buf.writeBoolean(multiTargeting);
        buf.writeVarInt(modeOrdinal);
        buf.writeVarInt(trustedPlayers.size());
        for (TrustedPlayer tp : trustedPlayers) {
            buf.writeUtf(tp.getName());
            if (tp.getUuid() != null) {
                buf.writeBoolean(true);
                buf.writeUUID(tp.getUuid());
            } else {
                buf.writeBoolean(false);
            }
            buf.writeVarInt(tp.getAccessLevel().ordinal());
        }
        buf.writeBoolean(camoTag != null);
        if (camoTag != null) {
            buf.writeNbt(camoTag);
        }
    }

    public static MessageTurretBaseSync decode(FriendlyByteBuf buf) {
        MessageTurretBaseSync msg = new MessageTurretBaseSync();
        msg.pos = buf.readBlockPos();
        msg.tier = buf.readVarInt();
        msg.storedEnergy = buf.readVarLong();
        msg.maxEnergy = buf.readVarLong();
        msg.maxRange = buf.readVarInt();
        msg.upperBoundMaxRange = buf.readVarInt();
        msg.kills = buf.readVarInt();
        msg.playerKills = buf.readVarInt();
        msg.attacksMobs = buf.readBoolean();
        msg.attacksNeutrals = buf.readBoolean();
        msg.attacksPlayers = buf.readBoolean();
        msg.multiTargeting = buf.readBoolean();
        msg.modeOrdinal = buf.readVarInt();
        int count = buf.readVarInt();
        msg.trustedPlayers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String name = buf.readUtf(64);
            TrustedPlayer tp = new TrustedPlayer(name);
            if (buf.readBoolean()) {
                tp.setUuid(buf.readUUID());
            }
            tp.setAccessLevel(EnumAccessLevel.fromOrdinal(buf.readVarInt()));
            msg.trustedPlayers.add(tp);
        }
        if (buf.readBoolean()) {
            msg.camoTag = buf.readNbt();
        }
        return msg;
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            var mc = Minecraft.getInstance();
            if (mc.level == null) return;
            BlockEntity be = mc.level.getBlockEntity(pos);
            if (!(be instanceof BlockEntityTurretBase base)) return;
            base.setTier(tier);
            base.setEnergyStored((int) Math.min(storedEnergy, Integer.MAX_VALUE));
            base.setCapacity((int) Math.min(maxEnergy, Integer.MAX_VALUE));
            base.setUpperBoundMaxRange(upperBoundMaxRange);
            base.setAttacksMobs(attacksMobs);
            base.setAttacksNeutrals(attacksNeutrals);
            base.setAttacksPlayers(attacksPlayers);
            base.setMultiTargeting(multiTargeting);
            base.setCurrentMaxRange(maxRange);
            base.setKills(kills);
            base.setPlayerKills(playerKills);
            EnumMachineMode[] modes = EnumMachineMode.values();
            if (modeOrdinal >= 0 && modeOrdinal < modes.length) {
                base.setMode(modes[modeOrdinal]);
            }
            base.getTrustedPlayers().clear();
            base.getTrustedPlayers().addAll(trustedPlayers);
            if (camoTag != null) {
                BlockState camoState = BlockUtil.getBlockStateFromNBT(camoTag);
                if (camoState != null) {
                    base.setCamoState(camoState);
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
