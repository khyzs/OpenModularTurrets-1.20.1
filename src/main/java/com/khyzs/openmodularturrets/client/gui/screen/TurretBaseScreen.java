package com.khyzs.openmodularturrets.client.gui.screen;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.api.permission.EnumAccessLevel;
import com.khyzs.openmodularturrets.api.permission.PlayerUtil;
import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.client.gui.container.TurretBaseMenu;
import com.khyzs.openmodularturrets.network.ModNetwork;
import com.khyzs.openmodularturrets.network.message.*;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;

import java.util.ArrayList;
import java.util.List;

public class TurretBaseScreen extends AbstractContainerScreen<TurretBaseMenu> {
    private static final ResourceLocation[] TEXTURES = new ResourceLocation[]{
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/turret_base_tier_one.png"),
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/turret_base_tier_two.png"),
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/turret_base_tier_three.png"),
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/turret_base_tier_four.png"),
            ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "textures/gui/turret_base_tier_five.png"),
    };

    private Button btnRangeUp;
    private Button btnRangeDown;
    private Button btnDropTurrets;
    private Button btnDropBase;
    private Button btnConfigure;
    private Button btnTargeting;
    private Button btnToggleMode;

    private final Player player;
    private long animTick = 0;

    public TurretBaseScreen(TurretBaseMenu menu, Inventory playerInv, Component title) {
        super(menu, playerInv, title);
        this.imageWidth = 256;
        this.imageHeight = 165;
        this.player = playerInv.player;
    }

    @Override
    protected void init() {
        super.init();
        createButtons();
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        animTick++;
        updateButtonText();
    }

    private void createButtons() {
        int x = this.leftPos;
        int y = this.topPos;
        BlockEntityTurretBase base = getMenu().getBase();
        if (base == null) return;

        boolean isOwner = PlayerUtil.isPlayerOwner(player, base);
        TrustedPlayer tp = PlayerUtil.getTrustedPlayer(player, base);

        btnRangeUp = addRenderableWidget(Button.builder(Component.literal("+"), b -> adjustRange(1))
                .pos(x + 120, y + 15).size(20, 20).build());
        btnRangeDown = addRenderableWidget(Button.builder(Component.literal("-"), b -> adjustRange(-1))
                .pos(x + 120, y + 50).size(20, 20).build());

        if (isOwner) {
            btnDropTurrets = addRenderableWidget(Button.builder(
                    Component.translatable("gui.openmodularturrets:drop_turrets"), b -> {
                        ModNetwork.sendToServer(new MessageDropTurrets(getMenu().getPos()));
                    }).pos(x + 180, y).size(80, 20).build());

            btnDropBase = addRenderableWidget(Button.builder(
                    Component.translatable("gui.openmodularturrets:drop_base"), b -> {
                        ModNetwork.sendToServer(new MessageDropBase(getMenu().getPos()));
                    }).pos(x + 180, y + 25).size(80, 20).build());

            btnConfigure = addRenderableWidget(Button.builder(
                    Component.translatable("gui.openmodularturrets:configure"), b -> {
                        if (base != null) minecraft.setScreen(new ConfigureScreen(base));
                    }).pos(x + 180, y + 50).size(80, 20).build());

            btnTargeting = addRenderableWidget(Button.builder(
                    getTargetingText(base), b -> {
                        ModNetwork.sendToServer(new MessageSetBaseTargetingType(getMenu().getPos()));
                    }).pos(x + 180, y + 75).size(80, 20).build());

            btnToggleMode = addRenderableWidget(Button.builder(Component.literal("M"), b -> {
                ModNetwork.sendToServer(new MessageToggleMode(getMenu().getPos()));
            }).pos(x + 155, y + 3).size(11, 10).build());

        } else if (tp != null) {
            if (tp.getAccessLevel() == EnumAccessLevel.ADMIN) {
                btnDropTurrets = addRenderableWidget(Button.builder(
                        Component.translatable("gui.openmodularturrets:drop_turrets"), b -> {
                            ModNetwork.sendToServer(new MessageDropTurrets(getMenu().getPos()));
                        }).pos(x + 180, y).size(80, 20).build());

                btnDropBase = addRenderableWidget(Button.builder(
                        Component.translatable("gui.openmodularturrets:drop_base"), b -> {
                            ModNetwork.sendToServer(new MessageDropBase(getMenu().getPos()));
                        }).pos(x + 180, y + 25).size(80, 20).build());

                btnToggleMode = addRenderableWidget(Button.builder(Component.literal("M"), b -> {
                    ModNetwork.sendToServer(new MessageToggleMode(getMenu().getPos()));
                }).pos(x + 155, y + 3).size(11, 10).build());
            }

            if (tp.getAccessLevel().ordinal() >= EnumAccessLevel.CHANGE_SETTINGS.ordinal()) {
                btnConfigure = addRenderableWidget(Button.builder(
                        Component.translatable("gui.openmodularturrets:configure"), b -> {
                            if (base != null) minecraft.setScreen(new ConfigureScreen(base));
                        }).pos(x + 180, y + 50).size(80, 20).build());

                btnTargeting = addRenderableWidget(Button.builder(
                        getTargetingText(base), b -> {
                            ModNetwork.sendToServer(new MessageSetBaseTargetingType(getMenu().getPos()));
                        }).pos(x + 180, y + 75).size(80, 20).build());
            }
        }
    }

    private void updateButtonText() {
        BlockEntityTurretBase base = getMenu().getBase();
        if (base == null) return;

        if (btnTargeting != null) {
            btnTargeting.setMessage(getTargetingText(base));
        }
    }

    private Component getTargetingText(BlockEntityTurretBase base) {
        return Component.literal(
                Component.translatable("gui.openmodularturrets:target").getString() + ": " +
                        (base.isMultiTargeting()
                                ? Component.translatable("gui.openmodularturrets:target_multi").getString()
                                : Component.translatable("gui.openmodularturrets:target_single").getString()));
    }

    private void adjustRange(int delta) {
        BlockEntityTurretBase base = getMenu().getBase();
        if (base != null) {
            int newRange = base.getCurrentMaxRange() + delta;
            if (newRange < 0) newRange = 0;
            if (base.getUpperBoundMaxRange() > 0 && newRange > base.getUpperBoundMaxRange()) {
                newRange = base.getUpperBoundMaxRange();
            }
            base.setCurrentMaxRange(newRange);
            ModNetwork.sendToServer(new MessageAdjustMaxRange(getMenu().getPos(), newRange));
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int tier = getMenu().getTier();
        int texIdx = Math.max(0, Math.min(4, tier - 1));
        ResourceLocation texture = TEXTURES[texIdx];
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        // 复刻旧版: 只绘制左侧176像素宽的GUI背景(旧版xSize=176)
        // 右侧80像素包含能量条动画帧,不应作为背景直接显示
        graphics.blit(texture, this.leftPos, this.topPos, 0, 0, 176, this.imageHeight);

        renderEnergyBar(graphics);
    }

    // 复刻旧版 TurretBaseTierOneGui: 能量条渲染(带3帧随机动画)
    private void renderEnergyBar(GuiGraphics graphics) {
        BlockEntityTurretBase base = getMenu().getBase();
        if (base == null) return;
        long stored = base.getStoredEnergy();
        long capacity = base.getMaxEnergy();
        int x = this.leftPos + 153;
        int y = this.topPos + 17;
        if (capacity > 0) {
            int scale = (int) ((stored * 51) / (capacity == 0 ? 1 : capacity));

            graphics.blit(TEXTURES[getMenu().getTier() - 1], x, y, 178, 17, 14, 51);

            int animFrame = (int) ((animTick / 8) % 3);
            int texX = 196 + animFrame * 19;
            int offset = 51 - scale;
            if (scale > 0) {
                graphics.blit(TEXTURES[getMenu().getTier() - 1], x, y + offset, texX, 68 - scale, 14, scale);
            }
        }
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        BlockEntityTurretBase base = getMenu().getBase();
        if (base == null) return;
        int tier = getMenu().getTier();

        graphics.drawString(this.font, tier > 1 ? Component.translatable("gui.openmodularturrets:addons").getString() : "", 71, 6, 0);
        graphics.drawString(this.font, tier > 1 ? Component.translatable("gui.openmodularturrets:upgrades").getString() : "", 71, 39, 0);
        graphics.drawString(this.font, Component.translatable("gui.openmodularturrets:ammo").getString(), 8, 6, 0);
        graphics.drawString(this.font, Component.translatable("container.inventory").getString(), 8, this.imageHeight - 97 + 4, 0);

        int rangeColor = base.getCurrentMaxRange() == base.getUpperBoundMaxRange() ? 16724530 : 40000;
        String rangeStr = String.valueOf(base.getCurrentMaxRange());
        int rangeX = rangeStr.length() == 1 ? 127 : 124;
        graphics.drawString(this.font, rangeStr, rangeX, 39, rangeColor, true);
        graphics.drawString(this.font, Component.translatable("gui.openmodularturrets:range").getString(), 116, 6, 0);

        ArrayList<Component> infoLines = new ArrayList<>();
        infoLines.add(Component.literal("\u00A76" + Component.translatable("gui.openmodularturrets:owner").getString() + ": \u00A7f" + (base.getOwner() != null ? base.getOwner().getName() : "Unknown")));
        infoLines.add(Component.literal("\u00A76" + Component.translatable("gui.openmodularturrets:mode").getString() + ": \u00A7f" + getMachineModeLocalization(base.getMode())));
        boolean isActive = base.isActive();
        infoLines.add(Component.literal("\u00A76" + Component.translatable("gui.openmodularturrets:active").getString() + ": " + getColoredBool(isActive)));
        infoLines.add(Component.empty());
        infoLines.add(Component.literal("\u00A76" + Component.translatable("gui.openmodularturrets:kills").getString() + ": " + base.getKills()));
        infoLines.add(Component.literal("\u00A76" + Component.translatable("gui.openmodularturrets:player_kills").getString() + ": " + base.getPlayerKills()));
        infoLines.add(Component.empty());

        List<TrustedPlayer> trusted = base.getTrustedPlayers();
        if (!trusted.isEmpty()) {
            infoLines.add(Component.literal("\u00A75" + Component.translatable("gui.openmodularturrets:trusted_players").getString() + ":"));
            for (TrustedPlayer tp : trusted) {
                infoLines.add(Component.literal("\u00A7b" + tp.getName()));
            }
        } else {
            infoLines.add(Component.literal("\u00A75" + Component.translatable("gui.openmodularturrets:trusted_players").getString() + ": " + getColoredBool(false)));
        }

        infoLines.add(Component.empty());
        infoLines.add(Component.literal("\u00A77" + Component.translatable("gui.openmodularturrets:attack_mobs").getString() + ": " + getColoredBool(base.isAttacksMobs())));
        infoLines.add(Component.literal("\u00A77" + Component.translatable("gui.openmodularturrets:attack_neutrals").getString() + ": " + getColoredBool(base.isAttacksNeutrals())));
        infoLines.add(Component.literal("\u00A77" + Component.translatable("gui.openmodularturrets:attack_players").getString() + ": " + getColoredBool(base.isAttacksPlayers())));

        int infoX = -128;
        int infoY = 17;
        for (int i = 0; i < infoLines.size(); i++) {
            graphics.drawString(this.font, infoLines.get(i), infoX, infoY + i * 10, 0x404040, false);
        }
    }

    private String getMachineModeLocalization(EnumMachineMode mode) {
        return switch (mode) {
            case ALWAYS_ON -> Component.translatable("gui.openmodularturrets:mode_always_on").getString();
            case ALWAYS_OFF -> Component.translatable("gui.openmodularturrets:mode_always_off").getString();
            case INVERTED -> Component.translatable("gui.openmodularturrets:mode_redstone_on").getString();
            case NONINVERTED -> Component.translatable("gui.openmodularturrets:mode_redstone_off").getString();
        };
    }

    private String getColoredBool(boolean val) {
        return val ? "\u00A7aYes" : "\u00A7cNo";
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderTooltip(GuiGraphics graphics, int x, int y) {
        super.renderTooltip(graphics, x, y);
        BlockEntityTurretBase base = getMenu().getBase();
        if (base == null) return;

        int k = this.leftPos;
        int l = this.topPos;
        int relX = x - k;
        int relY = y - l;

        if (relX >= 153 && relX <= 153 + 14 && relY >= 17 && relY <= 17 + 51) {
            List<Component> tooltip = new ArrayList<>();
            tooltip.add(Component.literal(base.getStoredEnergy() + "/" + base.getMaxEnergy() + " RF"));
            graphics.renderComponentTooltip(this.font, tooltip, x, y);
        }

        if (btnRangeUp != null && btnRangeUp.isHovered()) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:plus_range"), x, y);
        }
        if (btnRangeDown != null && btnRangeDown.isHovered()) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:minus_range"), x, y);
        }
        if (btnConfigure != null && btnConfigure.isHovered()) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:configure_base"), x, y);
        }
        if (btnTargeting != null && btnTargeting.isHovered()) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:multi_targeting"), x, y);
        }
        if (btnToggleMode != null && btnToggleMode.isHovered()) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:toggle_mode"), x, y);
        }

        int tier = getMenu().getTier();
        if (tier > 1 && relX >= 71 && relX <= 71 + 40 && relY >= 6 && relY <= 6 + 14) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:addon_slot"), x, y);
        }
        if (tier > 1 && relX >= 71 && relX <= 71 + 40 && relY >= 39 && relY <= 39 + 14) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:upgrade_slot"), x, y);
        }
        if (relX >= 10 && relX <= 8 + 40 && relY >= 6 && relY <= 6 + 14) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:ammo_slot"), x, y);
        }
        if (relX >= 123 && relX <= 134 && relY >= 35 && relY <= 48) {
            graphics.renderTooltip(this.font, Component.translatable("tooltip.openmodularturrets:base_max_range"), x, y);
        }
    }
}
