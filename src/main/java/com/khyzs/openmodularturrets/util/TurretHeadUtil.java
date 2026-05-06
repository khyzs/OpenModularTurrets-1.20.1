package com.khyzs.openmodularturrets.util;

import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.config.ModConfig;
import com.khyzs.openmodularturrets.tileentity.BlockEntityExpander;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class TurretHeadUtil {
    private static final Set<ServerPlayer> warnedPlayers = ConcurrentHashMap.newKeySet();

    private TurretHeadUtil() {
    }

    @Nullable
    public static BlockEntityTurretBase getTurretBase(Level level, BlockPos pos) {
        if (level == null) return null;
        for (Direction facing : Direction.values()) {
            BlockEntity be = level.getBlockEntity(pos.relative(facing));
            if (be instanceof BlockEntityTurretBase base) {
                return base;
            }
        }
        return null;
    }

    @Nullable
    public static Direction getTurretBaseFacing(Level level, BlockPos pos) {
        if (level == null) return null;
        for (Direction facing : Direction.values()) {
            if (level.getBlockEntity(pos.relative(facing)) instanceof BlockEntityTurretBase) {
                return facing;
            }
        }
        return null;
    }

    public static Map<Direction, BlockEntityTurretHead> getBaseTurrets(Level level, BlockPos pos) {
        Map<Direction, BlockEntityTurretHead> map = new HashMap<>();
        if (level == null) return map;
        for (Direction facing : Direction.values()) {
            BlockEntity be = level.getBlockEntity(pos.relative(facing));
            if (be instanceof BlockEntityTurretHead head) {
                map.put(facing, head);
            }
        }
        return map;
    }

    public static float getAimYaw(Entity target, BlockPos pos) {
        double dX = target.getX() - pos.getX();
        double dZ = target.getZ() - pos.getZ();
        float yaw = (float) Math.atan2(dZ, dX);
        if (yaw < 0) yaw += 2 * Math.PI;
        return yaw / (float) Math.PI * 180F;
    }

    public static float getAimPitch(Entity target, BlockPos pos) {
        double dX = target.getX() - (pos.getX() + 0.5F);
        double dY = (target.getY() + target.getEyeHeight()) - (pos.getY() + 0.5F);
        double dZ = target.getZ() - (pos.getZ() + 0.5F);
        float pitch = (float) Math.atan2(Math.sqrt(dZ * dZ + dX * dX), dY);
        if (pitch < 0) pitch += 2 * Math.PI;
        return pitch / (float) Math.PI * 180F;
    }

    public static void warnPlayers(BlockEntityTurretBase base, Level level, BlockPos pos, int turretRange) {
        if (!base.isAttacksPlayers()) return;

        int warnDistance = ModConfig.COMMON.turretWarningDistance.get();
        AABB axis = new AABB(
                pos.getX() - turretRange - warnDistance, pos.getY() - turretRange - warnDistance, pos.getZ() - turretRange - warnDistance,
                pos.getX() + turretRange + warnDistance, pos.getY() + turretRange + warnDistance, pos.getZ() + turretRange + warnDistance);

        if (level.getGameTime() % 2000 == 0) {
            warnedPlayers.clear();
        }

        List<ServerPlayer> targets = level.getEntitiesOfClass(ServerPlayer.class, axis);
        for (ServerPlayer target : targets) {
            if (!PlayerUtil.isPlayerOwner(target, base) && !PlayerUtil.isPlayerTrusted(target, base)
                    && !warnedPlayers.contains(target) && !target.isCreative()) {
                if (ModConfig.COMMON.turretAlarmSound.get()) {
                    target.playNotifySound(net.minecraft.sounds.SoundEvents.NOTE_BLOCK_PLING.get(), net.minecraft.sounds.SoundSource.HOSTILE, 1.0F, 1.0F);
                }
                if (ModConfig.COMMON.turretWarnMessage.get()) {
                    target.sendSystemMessage(net.minecraft.network.chat.Component.translatable("status.openmodularturrets:warning")
                            .withStyle(net.minecraft.ChatFormatting.DARK_RED));
                }
                warnedPlayers.add(target);
            }
        }
    }

    public static boolean isEntityValidNeutral(BlockEntityTurretBase base, LivingEntity possibleTarget) {
        if (!base.isAttacksNeutrals() || !ModConfig.COMMON.globalCanTargetNeutrals.get()) return false;
        return !possibleTarget.isDeadOrDying() && (possibleTarget instanceof Animal || possibleTarget instanceof AmbientCreature);
    }

    public static boolean isEntityValidMob(BlockEntityTurretBase base, LivingEntity possibleTarget) {
        if (!base.isAttacksMobs() || !ModConfig.COMMON.globalCanTargetMobs.get()) return false;
        return !possibleTarget.isDeadOrDying() && possibleTarget.getClassification(false) == net.minecraft.world.entity.MobCategory.MONSTER;
    }

    @Nullable
    public static Entity getTarget(BlockEntityTurretBase base, Level level, BlockPos pos, int turretRange, BlockEntityTurretHead turret) {
        if (level.isClientSide || base == null || base.getOwner() == null) return null;

        AABB axis = new AABB(
                pos.getX() - turretRange - 1, pos.getY() - turretRange - 1, pos.getZ() - turretRange - 1,
                pos.getX() + turretRange + 1, pos.getY() + turretRange + 1, pos.getZ() + turretRange + 1);

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, axis);

        for (LivingEntity possibleTarget : targets) {
            if (possibleTarget == null) continue;

            if (possibleTarget instanceof OwnableEntity ownable) {
                Entity owner = ownable.getOwner();
                if (owner instanceof Player player) {
                    if (PlayerUtil.isPlayerOwner(player, base) || PlayerUtil.isPlayerTrusted(player, base)) {
                        continue;
                    }
                }
            }

            Entity target = null;

            if (base.getController() != null && !base.getController().isEntityValidTarget(possibleTarget, getAimYaw(possibleTarget, pos), getAimPitch(possibleTarget, pos))) {
                continue;
            }

            if (isEntityValidNeutral(base, possibleTarget)) {
                target = possibleTarget;
            }

            if (isEntityValidMob(base, possibleTarget)) {
                target = possibleTarget;
            }

            if (base.isAttacksPlayers() && ModConfig.COMMON.globalCanTargetPlayers.get()) {
                if (possibleTarget instanceof ServerPlayer serverPlayer && !possibleTarget.isDeadOrDying()) {
                    if (!PlayerUtil.isPlayerOwner(serverPlayer, base) && !PlayerUtil.isPlayerTrusted(serverPlayer, base) && !serverPlayer.isCreative()) {
                        target = possibleTarget;
                    }
                }
            }

            if (target != null && turret != null) {
                if (base.isMultiTargeting() && isTargetAlreadyTargeted(base, target)) {
                    continue;
                }

                if (canTurretSeeTarget(turret, (LivingEntity) target) && ((LivingEntity) target).getHealth() > 0.0F) {
                    return target;
                }
            }
        }
        return null;
    }

    @Nullable
    public static Entity getTargetWithMinimumRange(BlockEntityTurretBase base, Level level, BlockPos pos, int turretRange, BlockEntityTurretHead turret) {
        if (level.isClientSide || base == null || base.getOwner() == null) return null;

        AABB axis = new AABB(
                pos.getX() - turretRange - 1, pos.getY() - turretRange - 1, pos.getZ() - turretRange - 1,
                pos.getX() + turretRange + 1, pos.getY() + turretRange + 1, pos.getZ() + turretRange + 1);

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, axis);

        for (LivingEntity possibleTarget : targets) {
            Entity target = null;

            if (isEntityValidNeutral(base, possibleTarget) && possibleTarget.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) >= 9) {
                target = possibleTarget;
            }

            if (isEntityValidMob(base, possibleTarget) && possibleTarget.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) >= 9) {
                target = possibleTarget;
            }

            if (base.isAttacksPlayers() && ModConfig.COMMON.globalCanTargetPlayers.get()) {
                if (possibleTarget instanceof ServerPlayer serverPlayer && !possibleTarget.isDeadOrDying()
                        && possibleTarget.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) >= 9) {
                    if (!PlayerUtil.isPlayerOwner(serverPlayer, base) && !PlayerUtil.isPlayerTrusted(serverPlayer, base) && !serverPlayer.isCreative()) {
                        target = possibleTarget;
                    }
                }
            }

            if (target != null && turret != null) {
                if (base.isMultiTargeting() && isTargetAlreadyTargeted(base, target)) {
                    continue;
                }

                if (canTurretSeeTarget(turret, (LivingEntity) target) && ((LivingEntity) target).getHealth() > 0.0F) {
                    return target;
                }
            }
        }
        return null;
    }

    @Nullable
    public static Entity getTargetWithoutSlowEffect(BlockEntityTurretBase base, Level level, BlockPos pos, int turretRange, BlockEntityTurretHead turret) {
        if (level.isClientSide || base == null || base.getOwner() == null) return null;

        AABB axis = new AABB(
                pos.getX() - turretRange - 1, pos.getY() - turretRange - 1, pos.getZ() - turretRange - 1,
                pos.getX() + turretRange + 1, pos.getY() + turretRange + 1, pos.getZ() + turretRange + 1);

        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, axis);

        for (LivingEntity possibleTarget : targets) {
            Entity target = null;

            if (isEntityValidNeutral(base, possibleTarget) && !possibleTarget.hasEffect(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN)) {
                target = possibleTarget;
            }

            if (isEntityValidMob(base, possibleTarget) && !possibleTarget.hasEffect(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN)) {
                target = possibleTarget;
            }

            if (base.isAttacksPlayers() && ModConfig.COMMON.globalCanTargetPlayers.get()) {
                if (possibleTarget instanceof ServerPlayer serverPlayer && !possibleTarget.isDeadOrDying()
                        && !possibleTarget.hasEffect(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN)) {
                    if (!PlayerUtil.isPlayerOwner(serverPlayer, base) && !PlayerUtil.isPlayerTrusted(serverPlayer, base) && !serverPlayer.isCreative()) {
                        target = possibleTarget;
                    }
                }
            }

            if (target != null && turret != null) {
                if (base.isMultiTargeting() && isTargetAlreadyTargeted(base, target)) {
                    continue;
                }

                if (canTurretSeeTarget(turret, (LivingEntity) target) && ((LivingEntity) target).getHealth() > 0.0F) {
                    return target;
                }
            }
        }
        return null;
    }

    private static boolean isTargetAlreadyTargeted(BlockEntityTurretBase base, Entity entity) {
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(base.getLevel(), base.getBlockPos())) {
            if (be instanceof BlockEntityTurretHead head) {
                if (entity.equals(head.target)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean canTurretSeeTarget(BlockEntityTurretHead turret, LivingEntity target) {
        Vec3 traceStart = new Vec3(turret.getBlockPos().getX() + 0.5F, turret.getBlockPos().getY() + 0.5F, turret.getBlockPos().getZ() + 0.5F);
        Vec3 traceEnd = new Vec3(target.getX(), target.getY() + target.getEyeHeight(), target.getZ());
        Vec3 vecDelta = traceEnd.subtract(traceStart).normalize();

        for (int i = 0; i < 10; i++) {
            traceStart = traceStart.add(vecDelta);
            net.minecraft.world.phys.BlockHitResult traced = turret.getLevel().clip(
                    new net.minecraft.world.level.ClipContext(traceStart, traceEnd, net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, null));

            if (traced != null && traced.getType() == HitResult.Type.BLOCK) {
                BlockPos hitPos = traced.getBlockPos();
                BlockState hitBlock = turret.getLevel().getBlockState(hitPos);

                if (hitPos.equals(turret.getBlockPos()) || !hitBlock.isSolidRender(turret.getLevel(), hitPos)) {
                    traceStart = traced.getLocation();
                    continue;
                }
                return false;
            }

            return true;
        }
        return false;
    }

    public static int getRangeUpgrades(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0;
        int value = 0;
        int boost = ModConfig.SERVER.rangeUpgradeBoost.get();
        value += countUpgradeInSlots(base, UpgradeType.RANGE) * boost;
        return value;
    }

    public static float getFireRateUpgrades(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0.0F;
        float boost = ModConfig.SERVER.fireRateUpgradeBoostPercentage.get().floatValue();
        return countUpgradeInSlots(base, UpgradeType.FIRE_RATE) * boost;
    }

    public static float getAccuraccyUpgrades(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0.0F;
        float boost = ModConfig.SERVER.accuracyUpgradeBoost.get().floatValue();
        return countUpgradeInSlots(base, UpgradeType.ACCURACY) * boost;
    }

    public static float getEfficiencyUpgrades(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0.0F;
        float boost = ModConfig.SERVER.efficiencyUpgradeBoostPercentage.get().floatValue();
        return countUpgradeInSlots(base, UpgradeType.EFFICIENCY) * boost;
    }

    public static int getScattershotUpgrades(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0;
        return countUpgradeInSlots(base, UpgradeType.SCATTER_SHOT);
    }

    private static int countUpgradeInSlots(BlockEntityTurretBase base, UpgradeType type) {
        int count = 0;
        int startSlot = 9 + 2;
        int endSlot = startSlot + base.getMaxUpgradeSlots();
        for (int i = startSlot; i < endSlot; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && isUpgradeOfType(stack, type)) {
                count += stack.getCount();
            }
        }
        return count;
    }

    public static boolean hasConcealmentAddon(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.CONCEALER);
    }

    public static boolean hasDamageAmpAddon(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.DAMAGE_AMP);
    }

    public static boolean hasRedstoneReactor(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.REDSTONE_REACTOR);
    }

    public static boolean hasSolarPanelAddon(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.SOLAR_PANEL);
    }

    public static boolean hasSerialPortAddon(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.SERIAL_PORT);
    }

    private static boolean hasRecyclerAddon(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return false;
        return hasAddonInSlots(base, AddonType.RECYCLER);
    }

    public static boolean baseHasNoLootDeleter(BlockEntityTurretBase base) {
        return !ModConfig.COMMON.doTurretKillsDropMobLoot.get();
    }

    public static int getAmpLevel(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return 0;
        return countAddonInSlots(base, AddonType.DAMAGE_AMP);
    }

    public static int getFakeDropsLevel(BlockEntityTurretBase base) {
        if (base == null || base.getTier() == 1) return -1;
        return Math.min(countAddonInSlots(base, AddonType.FAKE_DROPS) - 1, 3);
    }

    private static boolean hasAddonInSlots(BlockEntityTurretBase base, AddonType type) {
        int startSlot = 9;
        int endSlot = startSlot + base.getMaxAddonSlots();
        for (int i = startSlot; i < endSlot; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && isAddonOfType(stack, type)) {
                return true;
            }
        }
        return false;
    }

    private static int countAddonInSlots(BlockEntityTurretBase base, AddonType type) {
        int count = 0;
        int startSlot = 9;
        int endSlot = startSlot + base.getMaxAddonSlots();
        for (int i = startSlot; i < endSlot; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && isAddonOfType(stack, type)) {
                count += stack.getCount();
            }
        }
        return count;
    }

    private static boolean isUpgradeOfType(ItemStack stack, UpgradeType type) {
        if (stack.getItem() instanceof IUpgradeItem upgrade) {
            return upgrade.getTurretUpgradeType() == type;
        }
        return false;
    }

    private static boolean isAddonOfType(ItemStack stack, AddonType type) {
        if (stack.getItem() instanceof IAddonItem addon) {
            return addon.getTurretAddonType() == type;
        }
        return false;
    }

    public static void updateSolarPanelAddon(BlockEntityTurretBase base) {
        if (!hasSolarPanelAddon(base) || base.getEnergyStorage() == null) return;
        Level level = base.getLevel();
        if (level == null) return;

        if (level.isDay() && !level.isRaining() && level.canSeeSky(base.getBlockPos().above(2))) {
            int gen = ModConfig.SERVER.solarPanelAddonGen.get();
            base.getEnergyStorage().receiveEnergy(gen, false);
        }
    }

    public static int getPowerExpanderTotalExtraCapacity(Level level, BlockPos pos) {
        int totalExtraCap = 0;
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, pos)) {
            if (be instanceof BlockEntityExpander expander && expander.isPowerExpander()) {
                totalExtraCap += getPowerExtenderCapacityValue(expander);
            }
        }
        return totalExtraCap;
    }

    private static int getPowerExtenderCapacityValue(BlockEntityExpander expander) {
        if (expander == null || !expander.isPowerExpander()) return 0;
        int tier = expander.getTier() - 4;
        return switch (tier) {
            case 1 -> ModConfig.SERVER.expanderPowerTierOneCapacity.get();
            case 2 -> ModConfig.SERVER.expanderPowerTierTwoCapacity.get();
            case 3 -> ModConfig.SERVER.expanderPowerTierThreeCapacity.get();
            case 4 -> ModConfig.SERVER.expanderPowerTierFourCapacity.get();
            case 5 -> ModConfig.SERVER.expanderPowerTierFiveCapacity.get();
            default -> 0;
        };
    }

    public static ItemStack getSpecificItemStackBlockFromBase(BlockEntityTurretBase base, ItemStack target) {
        for (int i = 0; i <= 8; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && stack.getCount() > 0 && stack.getItem() == target.getItem()) {
                base.getInventory().extractItem(i, 1, false);
                return new ItemStack(stack.getItem());
            }
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack getSpecificItemStackItemFromBase(BlockEntityTurretBase base, ItemStack ammoStackRequired) {
        for (int i = 0; i <= 8; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && stack.getCount() > 0 && ItemStack.isSameItemSameTags(stack, ammoStackRequired)) {
                if (hasRecyclerAddon(base)) {
                    int chance = new Random().nextInt(99);
                    int negateChance = ModConfig.SERVER.recyclerNegateChance.get();
                    int addChance = ModConfig.SERVER.recyclerAddChance.get();
                    if (chance < negateChance) {
                        return new ItemStack(stack.getItem());
                    } else if (chance < negateChance + addChance) {
                        base.getInventory().insertItem(i, new ItemStack(stack.getItem(), 1), false);
                        return new ItemStack(stack.getItem());
                    }
                }
                base.getInventory().extractItem(i, 1, false);
                return new ItemStack(stack.getItem());
            }
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack getSpecificItemFromInvExpanders(Level level, ItemStack itemStack, BlockEntityTurretBase base) {
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, base.getBlockPos())) {
            if (be instanceof BlockEntityExpander expander && !expander.isPowerExpander()) {
                ItemStack stack = deductFromInvExpander(itemStack, expander, base);
                if (!stack.isEmpty()) return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack getDisposableAmmoFromBase(BlockEntityTurretBase base) {
        for (int i = 0; i <= 8; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && OMTUtil.isItemStackValidAmmo(stack) && !(stack.getItem() instanceof IAmmoItem)) {
                base.getInventory().extractItem(i, 1, false);
                return stack.copy();
            }
        }
        return ItemStack.EMPTY;
    }

    public static ItemStack getDisposableAmmoFromInvExpander(Level level, BlockEntityTurretBase base) {
        for (BlockEntity be : WorldUtil.getTouchingTileEntities(level, base.getBlockPos())) {
            if (be instanceof BlockEntityExpander expander && !expander.isPowerExpander()) {
                for (int i = 0; i < expander.getInventory().getSlots(); i++) {
                    ItemStack stack = expander.getInventory().getStackInSlot(i);
                    if (!stack.isEmpty() && OMTUtil.isItemStackValidAmmo(stack) && !(stack.getItem() instanceof IAmmoItem)) {
                        expander.getInventory().extractItem(i, 1, false);
                        return stack.copy();
                    }
                }
            }
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack deductFromInvExpander(ItemStack itemStack, BlockEntityExpander expander, BlockEntityTurretBase base) {
        for (int i = 0; i < expander.getInventory().getSlots(); i++) {
            ItemStack ammoCheck = expander.getInventory().getStackInSlot(i);
            if (!ammoCheck.isEmpty() && ammoCheck.getItem() == itemStack.getItem()) {
                if (hasRecyclerAddon(base)) {
                    int chance = new Random().nextInt(99);
                    int negateChance = ModConfig.SERVER.recyclerNegateChance.get();
                    int addChance = ModConfig.SERVER.recyclerAddChance.get();
                    if (chance < negateChance) {
                        return new ItemStack(ammoCheck.getItem());
                    } else if (chance < negateChance + addChance) {
                        expander.getInventory().insertItem(i, new ItemStack(ammoCheck.getItem(), 1), false);
                        return new ItemStack(ammoCheck.getItem());
                    }
                }
                expander.getInventory().extractItem(i, 1, false);
                return new ItemStack(ammoCheck.getItem());
            }
        }
        return ItemStack.EMPTY;
    }

    public static int getAmmoLevel(BlockEntityTurretHead turret, BlockEntityTurretBase base) {
        ItemStack ammoStackRequired = turret.getAmmo();
        if (ammoStackRequired.isEmpty()) {
            return base.getEnergyStorage() != null ? base.getEnergyStorage().getEnergyStored() / Math.max(1, turret.getTurretPowerUsage()) : 0;
        }

        int result = 0;
        for (int i = 0; i <= 8; i++) {
            ItemStack stack = base.getInventory().getStackInSlot(i);
            if (!stack.isEmpty() && ItemStack.isSameItemSameTags(stack, ammoStackRequired)) {
                result += stack.getCount();
            }
        }

        if (base.getLevel() != null) {
            for (BlockEntity be : WorldUtil.getTouchingTileEntities(base.getLevel(), base.getBlockPos())) {
                if (be instanceof BlockEntityExpander expander && !expander.isPowerExpander()) {
                    for (int i = 0; i < expander.getInventory().getSlots(); i++) {
                        ItemStack stack = expander.getInventory().getStackInSlot(i);
                        if (!stack.isEmpty() && stack.getItem() == ammoStackRequired.getItem()) {
                            result += stack.getCount();
                        }
                    }
                }
            }
        }
        return result;
    }

    public enum UpgradeType {
        ACCURACY, EFFICIENCY, FIRE_RATE, RANGE, SCATTER_SHOT
    }

    public enum AddonType {
        CONCEALER, DAMAGE_AMP, POTENTIA, RECYCLER, REDSTONE_REACTOR, SERIAL_PORT, SOLAR_PANEL, FAKE_DROPS
    }

    public interface IUpgradeItem {
        UpgradeType getTurretUpgradeType();
    }

    public interface IAddonItem {
        AddonType getTurretAddonType();
    }

    public interface IAmmoItem {
        boolean isSpecificAmmo();
    }
}
