package com.khyzs.openmodularturrets.util;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;

import java.util.Map;
import java.util.UUID;

public final class OMTFakePlayer {
    private static final UUID FAKE_UUID = UUID.fromString("c5c97afa-fc98-44ab-944a-e67681a66b19");
    private static final String FAKE_NAME = "openmodularturrets:fakeplayer";
    private static final GameProfile PROFILE = new GameProfile(FAKE_UUID, FAKE_NAME);

    private static ItemStack swordLooting0;
    private static ItemStack swordLooting1;
    private static ItemStack swordLooting2;
    private static ItemStack swordLooting3;
    private static boolean initialized = false;

    private OMTFakePlayer() {
    }

    public static void init() {
        if (initialized) return;

        swordLooting0 = new ItemStack(Items.IRON_SWORD);

        swordLooting1 = new ItemStack(Items.IRON_SWORD);
        EnchantmentHelper.setEnchantments(Map.of(Enchantments.MOB_LOOTING, 1), swordLooting1);

        swordLooting2 = new ItemStack(Items.IRON_SWORD);
        EnchantmentHelper.setEnchantments(Map.of(Enchantments.MOB_LOOTING, 2), swordLooting2);

        swordLooting3 = new ItemStack(Items.IRON_SWORD);
        EnchantmentHelper.setEnchantments(Map.of(Enchantments.MOB_LOOTING, 3), swordLooting3);

        initialized = true;
    }

    public static FakePlayer getFakePlayer(ServerLevel level) {
        init();
        return FakePlayerFactory.get(level, PROFILE);
    }

    public static ItemStack getSword(int fakeDrops) {
        init();
        return switch (Math.max(0, Math.min(3, fakeDrops))) {
            case 1 -> swordLooting1;
            case 2 -> swordLooting2;
            case 3 -> swordLooting3;
            default -> swordLooting0;
        };
    }

    public static void setupFakePlayerForKill(FakePlayer fakePlayer, int fakeDrops) {
        init();
        ItemStack sword = getSword(fakeDrops);
        fakePlayer.setItemSlot(EquipmentSlot.MAINHAND, sword);
        fakePlayer.setDeltaMovement(0, 0, 0);
    }
}
