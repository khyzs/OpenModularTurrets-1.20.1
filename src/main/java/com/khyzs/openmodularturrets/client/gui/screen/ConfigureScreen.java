package com.khyzs.openmodularturrets.client.gui.screen;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.network.ModNetwork;
import com.khyzs.openmodularturrets.network.message.*;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class ConfigureScreen extends Screen {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/configure.png");
    private final BlockEntityTurretBase base;
    private EditBox playerInput;
    private int trustedPlayerIndex = 0;

    public ConfigureScreen(BlockEntityTurretBase base) {
        super(Component.translatable("gui.openmodularturrets:configure"));
        this.base = base;
    }

    @Override
    protected void init() {
        super.init();
        int x = this.width / 2 - 88;
        int y = this.height / 2 - 83;

        addRenderableWidget(Button.builder(
                Component.translatable("gui.openmodularturrets:attack_mobs")
                        .append(": " + (base.isAttacksMobs() ? ChatFormatting.GREEN + "ON" : ChatFormatting.RED + "OFF")),
                b -> toggleAttackMobs()).pos(x + 10, y + 20).size(155, 20).build());

        addRenderableWidget(Button.builder(
                Component.translatable("gui.openmodularturrets:attack_neutrals")
                        .append(": " + (base.isAttacksNeutrals() ? ChatFormatting.GREEN + "ON" : ChatFormatting.RED + "OFF")),
                b -> toggleAttackNeutrals()).pos(x + 10, y + 40).size(155, 20).build());

        addRenderableWidget(Button.builder(
                Component.translatable("gui.openmodularturrets:attack_players")
                        .append(": " + (base.isAttacksPlayers() ? ChatFormatting.GREEN + "ON" : ChatFormatting.RED + "OFF")),
                b -> toggleAttackPlayers()).pos(x + 10, y + 60).size(155, 20).build());

        playerInput = new EditBox(this.font, x + 11, y + 99, 100, 18, Component.literal("player"));
        addRenderableWidget(playerInput);

        addRenderableWidget(Button.builder(Component.literal("+"), b -> addTrustedPlayer())
                .pos(x + 114, y + 98).size(51, 20).build());

        addRenderableWidget(Button.builder(Component.literal("<<"), b -> prevTrustedPlayer())
                .pos(x + 10, y + 135).size(20, 20).build());
        addRenderableWidget(Button.builder(Component.literal("-"), b -> removeTrustedPlayer())
                .pos(x + 35, y + 135).size(30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("GUI"), b -> togglePermission("gui"))
                .pos(x + 70, y + 135).size(23, 20).build());
        addRenderableWidget(Button.builder(Component.literal("AIM"), b -> togglePermission("targeting"))
                .pos(x + 93, y + 135).size(23, 20).build());
        addRenderableWidget(Button.builder(Component.literal("ADM"), b -> togglePermission("isAdmin"))
                .pos(x + 116, y + 135).size(23, 20).build());

        addRenderableWidget(Button.builder(Component.literal(">>"), b -> nextTrustedPlayer())
                .pos(x + 145, y + 135).size(20, 20).build());
    }

    private void toggleAttackMobs() {
        boolean newVal = !base.isAttacksMobs();
        ModNetwork.sendToServer(new MessageToggleAttackMobs(base.getBlockPos(), newVal));
        base.setAttacksMobs(newVal);
        rebuildWidgets();
    }

    private void toggleAttackNeutrals() {
        boolean newVal = !base.isAttacksNeutrals();
        ModNetwork.sendToServer(new MessageToggleAttackNeutrals(base.getBlockPos(), newVal));
        base.setAttacksNeutrals(newVal);
        rebuildWidgets();
    }

    private void toggleAttackPlayers() {
        boolean newVal = !base.isAttacksPlayers();
        ModNetwork.sendToServer(new MessageToggleAttackPlayers(base.getBlockPos(), newVal));
        base.setAttacksPlayers(newVal);
        rebuildWidgets();
    }

    private void addTrustedPlayer() {
        String name = playerInput.getValue().trim();
        if (!name.isEmpty()) {
            ModNetwork.sendToServer(new MessageAddTrustedPlayer(base.getBlockPos(), name));
            base.addTrustedPlayer(name);
            playerInput.setValue("");
        }
    }

    private void removeTrustedPlayer() {
        List<TrustedPlayer> list = base.getTrustedPlayers();
        if (!list.isEmpty() && trustedPlayerIndex >= 0 && trustedPlayerIndex < list.size()) {
            String name = list.get(trustedPlayerIndex).getName();
            ModNetwork.sendToServer(new MessageRemoveTrustedPlayer(base.getBlockPos(), name));
            base.removeTrustedPlayer(name);
            if (trustedPlayerIndex >= list.size()) {
                trustedPlayerIndex = Math.max(0, list.size() - 1);
            }
        }
    }

    private void prevTrustedPlayer() {
        trustedPlayerIndex = Math.max(0, trustedPlayerIndex - 1);
    }

    private void nextTrustedPlayer() {
        List<TrustedPlayer> list = base.getTrustedPlayers();
        trustedPlayerIndex = Math.min(list.size() - 1, trustedPlayerIndex + 1);
    }

    private void togglePermission(String perm) {
        List<TrustedPlayer> list = base.getTrustedPlayers();
        if (trustedPlayerIndex >= 0 && trustedPlayerIndex < list.size()) {
            TrustedPlayer tp = list.get(trustedPlayerIndex);
            boolean canDo;
            switch (perm) {
                case "gui" -> {
                    canDo = tp.getAccessLevel().ordinal() < EnumAccessLevel.OPEN_GUI.ordinal();
                    tp.setAccessLevel(canDo ? EnumAccessLevel.OPEN_GUI : EnumAccessLevel.NONE);
                }
                case "targeting" -> {
                    canDo = tp.getAccessLevel().ordinal() < EnumAccessLevel.CHANGE_SETTINGS.ordinal();
                    tp.setAccessLevel(canDo ? EnumAccessLevel.CHANGE_SETTINGS : EnumAccessLevel.OPEN_GUI);
                }
                case "isAdmin" -> {
                    canDo = tp.getAccessLevel() != EnumAccessLevel.ADMIN;
                    tp.setAccessLevel(canDo ? EnumAccessLevel.ADMIN : EnumAccessLevel.CHANGE_SETTINGS);
                }
                default -> { return; }
            }
            ModNetwork.sendToServer(new MessageModifyPermissions(base.getBlockPos(), tp.getName(), perm, canDo));
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int x = (this.width - 176) / 2;
        int y = (this.height - 166) / 2;
        graphics.blit(TEXTURE, x, y, 0, 0, 176, 166);

        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.drawString(this.font, Component.translatable("gui.openmodularturrets:targeting_options"), x + 10, y + 8, 0x404040, false);
        graphics.drawString(this.font, Component.translatable("gui.openmodularturrets:add_trusted"), x + 10, y + 87, 0x404040, false);

        List<TrustedPlayer> list = base.getTrustedPlayers();
        if (!list.isEmpty() && trustedPlayerIndex >= 0 && trustedPlayerIndex < list.size()) {
            TrustedPlayer tp = list.get(trustedPlayerIndex);
            graphics.drawString(this.font, tp.getName(), x + 11, y + 124, 0x404040, false);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
