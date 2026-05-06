package com.khyzs.openmodularturrets.tileentity;

import com.khyzs.openmodularturrets.api.network.IPowerExchangeTile;
import com.khyzs.openmodularturrets.api.network.OMTNetwork;
import com.khyzs.openmodularturrets.api.turret.IBaseController;
import com.khyzs.openmodularturrets.api.turret.ICamoSupport;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.blocks.BlockTurretBase;
import com.khyzs.openmodularturrets.client.gui.container.TurretBaseMenu;
import com.khyzs.openmodularturrets.client.render.CamoModelData;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.config.ServerConfig;
import com.khyzs.openmodularturrets.init.ModMenuTypes;
import com.khyzs.openmodularturrets.power.OMEnergyStorage;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import com.khyzs.openmodularturrets.util.BlockUtil;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import com.khyzs.openmodularturrets.util.OMTUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.khyzs.openmodularturrets.util.WorldUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.RangedWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class BlockEntityTurretBase extends BlockEntityTrustedMachine implements ICamoSupport, IPowerExchangeTile, MenuProvider {
    private static final int AMMO_SLOTS = 9;
    private static final int ADDON_SLOTS = 2;
    private static final int UPGRADE_SLOTS = 2;
    private static final int TOTAL_SLOTS = AMMO_SLOTS + ADDON_SLOTS + UPGRADE_SLOTS;

    protected BlockState camoBlockState;
    public boolean shouldConcealTurrets;
    private boolean multiTargeting = false;
    private int currentMaxRange;
    private int upperBoundMaxRange;
    private boolean rangeOverridden;
    private boolean attacksMobs;
    private boolean attacksNeutrals;
    private boolean attacksPlayers;
    private int ticks;
    protected int tier;
    private boolean forceFire = false;
    private int kills;
    private int playerKills;
    @Nullable
    private IBaseController controller;
    protected IItemHandlerModifiable inventory;
    protected boolean dropBlock = false;

    public BlockEntityTurretBase(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        if (state.getBlock() instanceof BlockTurretBase baseBlock) {
            this.tier = baseBlock.getTier();
        } else {
            this.tier = 1;
        }
        ServerConfig.TurretBaseConfig tierConfig = getTierConfig(this.tier);
        this.storage = new OMEnergyStorage(tierConfig.maxCharge.get(), tierConfig.maxIo.get());
        this.attacksMobs = true;
        this.attacksNeutrals = true;
        this.attacksPlayers = false;
        this.mode = EnumMachineMode.INVERTED;
        this.currentMaxRange = 0;
        this.upperBoundMaxRange = 0;
        this.rangeOverridden = false;
        this.camoBlockState = state;
        setupInventory();
    }

    public static ServerConfig.TurretBaseConfig getTierConfig(int tier) {
        return switch (tier) {
            case 2 -> ModConfig.SERVER.baseTierTwo;
            case 3 -> ModConfig.SERVER.baseTierThree;
            case 4 -> ModConfig.SERVER.baseTierFour;
            case 5 -> ModConfig.SERVER.baseTierFive;
            default -> ModConfig.SERVER.baseTierOne;
        };
    }

    protected void setupInventory() {
        inventory = new ItemStackHandler(TOTAL_SLOTS) {
            @Override
            protected void onContentsChanged(int slot) {
                super.onContentsChanged(slot);
                setChanged();
            }

            @Override
            public boolean isItemValid(int slot, @NotNull ItemStack stack) {
                if (slot < AMMO_SLOTS) {
                    return OMTUtil.isItemStackValidAmmo(stack);
                }
                if (slot < AMMO_SLOTS + ADDON_SLOTS) {
                    return stack.getItem() instanceof TurretHeadUtil.IAddonItem;
                }
                return stack.getItem() instanceof TurretHeadUtil.IUpgradeItem;
            }

            @NotNull
            @Override
            public ItemStack insertItem(int slot, @NotNull ItemStack stack, boolean simulate) {
                if (!isItemValid(slot, stack)) return stack;
                return super.insertItem(slot, stack, simulate);
            }
        };
    }

    @Override
    public IItemHandlerModifiable getInventory() {
        return inventory;
    }

    @Override
    public IItemHandler getCapabilityInventory() {
        return new RangedWrapper(inventory, 0, AMMO_SLOTS);
    }

    @Override
    public void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        nbt.putInt("currentMaxRange", this.currentMaxRange);
        nbt.putInt("upperBoundMaxRange", this.upperBoundMaxRange);
        nbt.putBoolean("rangeOverridden", this.rangeOverridden);
        nbt.putBoolean("attacksMobs", this.attacksMobs);
        nbt.putBoolean("attacksNeutrals", this.attacksNeutrals);
        nbt.putBoolean("attacksPlayers", this.attacksPlayers);
        nbt.putBoolean("shouldConcealTurrets", this.shouldConcealTurrets);
        nbt.putBoolean("multiTargeting", this.multiTargeting);
        nbt.putBoolean("forceFire", this.forceFire);
        nbt.putInt("tier", this.tier);
        nbt.putInt("mode", this.mode.ordinal());
        nbt.putInt("kills", this.kills);
        nbt.putInt("playerKills", this.playerKills);
        BlockUtil.writeBlockStateToNBT(nbt, this.camoBlockState);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.currentMaxRange = nbt.getInt("currentMaxRange");
        this.upperBoundMaxRange = nbt.getInt("upperBoundMaxRange");
        this.rangeOverridden = nbt.getBoolean("rangeOverridden");
        this.attacksMobs = nbt.getBoolean("attacksMobs");
        this.attacksNeutrals = nbt.getBoolean("attacksNeutrals");
        this.attacksPlayers = nbt.getBoolean("attacksPlayers");
        this.shouldConcealTurrets = nbt.getBoolean("shouldConcealTurrets");
        this.multiTargeting = nbt.getBoolean("multiTargeting");
        this.forceFire = nbt.getBoolean("forceFire");
        this.tier = nbt.getInt("tier");
        if (nbt.contains("mode")) {
            this.mode = EnumMachineMode.values()[nbt.getInt("mode")];
        } else {
            this.mode = EnumMachineMode.INVERTED;
        }
        this.kills = nbt.getInt("kills");
        this.playerKills = nbt.contains("playerKills") ? nbt.getInt("playerKills") : 0;
        BlockState loadedCamo = BlockUtil.getBlockStateFromNBT(nbt);
        this.camoBlockState = loadedCamo != null ? loadedCamo : getDefaultCamoState();
        ServerConfig.TurretBaseConfig tierConfig = getTierConfig(this.tier);
        if (this.storage == null) {
            this.storage = new OMEnergyStorage(tierConfig.maxCharge.get(), tierConfig.maxIo.get());
        }
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityTurretBase base) {
        if (level.isClientSide) return;
        if (base.dropBlock) {
            level.destroyBlock(pos, true);
            return;
        }

        base.ticks++;
        if (base.ticks % 5 == 0) {
            base.setBaseUpperBoundRange();
            base.updateControllerSettings();

            if (base.currentMaxRange > base.upperBoundMaxRange) {
                base.currentMaxRange = base.upperBoundMaxRange;
            }
            if (!base.rangeOverridden) {
                base.currentMaxRange = base.upperBoundMaxRange;
            }

            base.shouldConcealTurrets = TurretHeadUtil.hasConcealmentAddon(base);
            base.storage.setCapacity(base.getMaxEnergyStorageWithExtenders());

            if (base.ticks % 20 == 0) {
                base.ticks = 0;
                updateRedstoneReactor(base);
            }
        }
    }

    private void setBaseUpperBoundRange() {
        if (level == null) return;
        int maxRange = upperBoundMaxRange;
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, getBlockPos())) {
            if (be instanceof BlockEntityTurretHead head) {
                maxRange = Math.max(head.getTurretRange() + TurretHeadUtil.getRangeUpgrades(this), maxRange);
            }
        }
        this.upperBoundMaxRange = maxRange;
    }

    private void updateControllerSettings() {
        if (controller != null) {
            var settings = controller.getTargetingSettings();
            this.attacksMobs = settings.isTargetMobs();
            this.attacksNeutrals = settings.isTargetPassive();
            this.attacksPlayers = settings.isTargetPlayers();
            this.currentMaxRange = settings.getRange();
            trustManager.setTrustedPlayers(controller.getTrustedPlayerList());
        }
    }

    private static void updateRedstoneReactor(BlockEntityTurretBase base) {
        if (base.level == null || base.storage == null) return;
        if (!TurretHeadUtil.hasRedstoneReactor(base)) return;

        int genRate = ModConfig.SERVER.redstoneReactorAddonGen.get();
        if (genRate >= (base.storage.getMaxEnergyStored() - base.storage.getEnergyStored())) return;

        ItemStack redstoneBlock = TurretHeadUtil.getSpecificItemStackBlockFromBase(base,
                new net.minecraft.world.item.ItemStack(net.minecraft.world.level.block.Blocks.REDSTONE_BLOCK));
        if (redstoneBlock.isEmpty()) {
            redstoneBlock = TurretHeadUtil.getSpecificItemFromInvExpanders(base.level,
                    new net.minecraft.world.item.ItemStack(net.minecraft.world.level.block.Blocks.REDSTONE_BLOCK), base);
        }

        if (!redstoneBlock.isEmpty() && genRate * 9 < (base.storage.getMaxEnergyStored() - base.storage.getEnergyStored())) {
            base.storage.modifyEnergyStored(genRate * 9);
            return;
        }

        ItemStack redstone = TurretHeadUtil.getSpecificItemStackItemFromBase(base,
                new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.REDSTONE));
        if (redstone.isEmpty()) {
            redstone = TurretHeadUtil.getSpecificItemFromInvExpanders(base.level,
                    new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.REDSTONE), base);
        }

        if (!redstone.isEmpty()) {
            base.storage.modifyEnergyStored(genRate);
        }
    }

    private int getMaxEnergyStorageWithExtenders() {
        if (level == null) return storage != null ? storage.getMaxEnergyStored() : 0;
        int baseCapacity = getTierConfig(tier).maxCharge.get();
        return baseCapacity + TurretHeadUtil.getPowerExpanderTotalExtraCapacity(level, getBlockPos());
    }

    public CompoundTag writeMemoryCardNBT() {
        CompoundTag nbt = new CompoundTag();
        nbt.putInt("currentMaxRange", this.currentMaxRange);
        nbt.putBoolean("attacksMobs", attacksMobs);
        nbt.putBoolean("attacksNeutrals", attacksNeutrals);
        nbt.putBoolean("attacksPlayers", attacksPlayers);
        nbt.putBoolean("multiTargeting", multiTargeting);
        nbt.putInt("mode", mode.ordinal());
        if (this.rangeOverridden) {
            nbt.putInt("range", this.currentMaxRange);
        }
        nbt.put("trustedPlayers", getTrustedPlayersAsNBT());
        return nbt;
    }

    public void readMemoryCardNBT(CompoundTag nbt) {
        this.currentMaxRange = nbt.getInt("currentMaxRange");
        this.attacksMobs = nbt.getBoolean("attacksMobs");
        this.attacksNeutrals = nbt.getBoolean("attacksNeutrals");
        this.attacksPlayers = nbt.getBoolean("attacksPlayers");
        this.multiTargeting = nbt.getBoolean("multiTargeting");
        if (nbt.contains("mode")) {
            this.mode = EnumMachineMode.values()[nbt.getInt("mode")];
        }
        if (nbt.contains("range")) {
            this.rangeOverridden = true;
            this.currentMaxRange = nbt.getInt("range");
        } else {
            this.rangeOverridden = false;
            this.currentMaxRange = getUpperBoundMaxRange();
        }
        buildTrustedPlayersFromNBT(nbt.getList("trustedPlayers", CompoundTag.TAG_COMPOUND));
    }

    private ListTag getTrustedPlayersAsNBT() {
        ListTag list = new ListTag();
        for (var tp : trustManager.getTrustedPlayers()) {
            CompoundTag tag = new CompoundTag();
            tag.putString("name", tp.getName());
            tag.putInt("accessLevel", tp.getAccessLevel().ordinal());
            if (tp.getUuid() != null) tag.putUUID("uuid", tp.getUuid());
            list.add(tag);
        }
        return list;
    }

    private void buildTrustedPlayersFromNBT(ListTag list) {
        trustManager.getTrustedPlayers().clear();
        for (int i = 0; i < list.size(); i++) {
            CompoundTag tag = list.getCompound(i);
            String name = tag.getString("name");
            if (name.isEmpty()) continue;
            var tp = new com.khyzs.openmodularturrets.api.permission.TrustedPlayer(name);
            if (tag.contains("accessLevel")) {
                tp.setAccessLevel(com.khyzs.openmodularturrets.api.permission.EnumAccessLevel.fromOrdinal(tag.getInt("accessLevel")));
            }
            if (tag.hasUUID("uuid")) {
                tp.setUuid(tag.getUUID("uuid"));
            }
            if (tp.getUuid() != null) {
                trustManager.addTrustedPlayer(tp);
            }
        }
    }

    public List<LivingEntity> getEntitiesWithinRange() {
        if (level == null) return new ArrayList<>();
        BlockPos bp = getBlockPos();
        int r = currentMaxRange + 1;
        AABB box = new AABB(bp.getX() - r, bp.getY() - r, bp.getZ() - r,
                bp.getX() + r, bp.getY() + r, bp.getZ() + r);
        return level.getEntitiesOfClass(LivingEntity.class, box);
    }

    public boolean registerController(IBaseController controller) {
        if (this.controller != null) return false;
        this.controller = controller;
        return true;
    }

    public void setAllTurretsYawPitch(float yaw, float pitch) {
        if (level == null) return;
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, getBlockPos())) {
            if (be instanceof BlockEntityTurretHead head) {
                head.setYaw(yaw);
                head.setPitch(pitch);
            }
        }
    }

    public boolean setTurretYawPitch(Direction facing, float yaw, float pitch) {
        if (level == null) return false;
        BlockEntity be = level.getBlockEntity(getBlockPos().relative(facing));
        if (be instanceof BlockEntityTurretHead head) {
            head.setYaw(yaw);
            head.setPitch(pitch);
            return true;
        }
        return false;
    }

    public void setAllTurretsForceFire(boolean state) {
        if (level == null) return;
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, getBlockPos())) {
            if (be instanceof BlockEntityTurretHead head) {
                head.setAutoFire(state);
            }
        }
    }

    public boolean setTurretForceFire(Direction facing, boolean state) {
        if (level == null) return false;
        BlockEntity be = level.getBlockEntity(getBlockPos().relative(facing));
        if (be instanceof BlockEntityTurretHead head) {
            head.setAutoFire(state);
            return true;
        }
        return false;
    }

    public boolean forceShootTurret(Direction facing) {
        if (level == null) return false;
        BlockEntity be = level.getBlockEntity(getBlockPos().relative(facing));
        return be instanceof BlockEntityTurretHead head && head.forceShot();
    }

    public int forceShootAllTurrets() {
        if (level == null) return 0;
        int successes = 0;
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, getBlockPos())) {
            if (be instanceof BlockEntityTurretHead head && head.forceShot()) {
                successes++;
            }
        }
        return successes;
    }

    @Override
    public boolean isActive() {
        if (controller != null && controller.overridesMode() && controller.getOverriddenMode() != this.mode) {
            refreshActive(controller.getOverriddenMode());
        } else {
            refreshActive(this.mode);
        }
        return active;
    }

    private void refreshActive(EnumMachineMode mode) {
        switch (mode) {
            case INVERTED -> this.active = !redstone;
            case NONINVERTED -> this.active = redstone;
            case ALWAYS_ON -> this.active = true;
            case ALWAYS_OFF -> this.active = false;
        }
    }

    @Override
    @NotNull
    public BlockState getDefaultCamoState() {
        return getBlockState();
    }

    @Override
    @NotNull
    public BlockState getCamoState() {
        return camoBlockState != null ? camoBlockState : getDefaultCamoState();
    }

    @Override
    public void setCamoState(BlockState state) {
        this.camoBlockState = state;
    }

    @Override
    public ModelData getModelData() {
        BlockState camo = getCamoState();
        if (camo != null && camo != getBlockState()) {
            return ModelData.builder().with(CamoModelData.CAMO_STATE, camo).build();
        }
        return super.getModelData();
    }

    @Override
    public boolean requiresEnergy() {
        return true;
    }

    @Override
    public boolean deliversEnergy() {
        return false;
    }

    @Override
    public OMEnergyStorage getEnergyStorage() {
        return storage;
    }

    @Override
    @NotNull
    public BlockPos getPosition() {
        return getBlockPos();
    }

    @Override
    @NotNull
    public String getDeviceName() {
        return "TurretBase";
    }

    @Nullable
    private OMTNetwork network;

    @Override
    @Nullable
    public OMTNetwork getNetwork() {
        return network;
    }

    @Override
    public void setNetwork(@Nullable OMTNetwork network) {
        this.network = network;
    }

    public int getMaxAddonSlots() {
        return tier >= 2 ? ADDON_SLOTS : 0;
    }

    public int getMaxUpgradeSlots() {
        if (tier >= 5) return UPGRADE_SLOTS;
        if (tier >= 2) return 1;
        return 0;
    }

    public void setCurrentMaxRange(int range) {
        this.rangeOverridden = true;
        if (this.upperBoundMaxRange > 0) {
            this.currentMaxRange = Math.max(0, Math.min(range, this.upperBoundMaxRange));
        } else {
            this.currentMaxRange = Math.max(0, range);
        }
    }

    public void increaseKillCounter() {
        kills++;
    }

    public void increasePlayerKillCounter() {
        playerKills++;
    }

    public boolean isAttacksMobs() { return attacksMobs; }
    public void setAttacksMobs(boolean attacksMobs) { this.attacksMobs = attacksMobs; }
    public boolean isAttacksNeutrals() { return attacksNeutrals; }
    public void setAttacksNeutrals(boolean attacksNeutrals) { this.attacksNeutrals = attacksNeutrals; }
    public boolean isAttacksPlayers() { return attacksPlayers; }
    public void setAttacksPlayers(boolean attacksPlayers) { this.attacksPlayers = attacksPlayers; }
    public boolean isMultiTargeting() { return multiTargeting; }
    public void setMultiTargeting(boolean multiTargeting) { this.multiTargeting = multiTargeting; }
    public int getTier() { return tier; }
    public void setTier(int tier) { this.tier = tier; }
    public int getKills() { return kills; }
    public void setKills(int kills) { this.kills = kills; }
    public int getPlayerKills() { return playerKills; }
    public void setPlayerKills(int playerKills) { this.playerKills = playerKills; }
    public List<TrustedPlayer> getTrustedPlayers() { return trustManager.getTrustedPlayers(); }
    public boolean addTrustedPlayer(String name) {
        return trustManager.addTrustedPlayer(name, null);
    }
    public boolean removeTrustedPlayer(String name) {
        return trustManager.removeTrustedPlayer(name);
    }
    public long getStoredEnergy() { return storage != null ? storage.getEnergyStored() : 0; }
    public long getMaxEnergy() { return storage != null ? storage.getMaxEnergyStored() : 0; }
    public int getCurrentMaxRange() { return currentMaxRange; }
    public int getUpperBoundMaxRange() { return upperBoundMaxRange; }
    public void setUpperBoundMaxRange(int upperBoundMaxRange) { this.upperBoundMaxRange = upperBoundMaxRange; }
    public boolean isForceFire() { return forceFire; }
    public void setForceFire(boolean forceFire) { this.forceFire = forceFire; }
    @Nullable
    public IBaseController getController() { return controller; }

    @Override
    @NotNull
    public Component getDisplayName() {
        return Component.translatable("gui.openmodularturrets:turret_base");
    }

    @Override
    @Nullable
    public AbstractContainerMenu createMenu(int containerId, @NotNull Inventory playerInv, @NotNull Player player) {
        return new TurretBaseMenu(containerId, playerInv, getBlockPos(), tier);
    }
}
