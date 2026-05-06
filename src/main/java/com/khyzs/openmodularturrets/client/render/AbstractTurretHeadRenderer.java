package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTurretHead;
import com.khyzs.openmodularturrets.util.MathUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.EntityRenderersEvent;

public abstract class AbstractTurretHeadRenderer<T extends BlockEntityTurretHead> implements BlockEntityRenderer<T> {
    public static final ModelLayerLocation TURRET_HEAD_LAYER = TurretHeadModel.LAYER_LOCATION;
    public static final ModelLayerLocation SOLAR_PANEL_LAYER = SolarPanelAddonModel.LAYER_LOCATION;
    public static final ModelLayerLocation DAMAGE_AMP_LAYER = DamageAmpModel.LAYER_LOCATION;
    public static final ModelLayerLocation REDSTONE_REACTOR_LAYER = RedstoneReactorModel.LAYER_LOCATION;

    protected final TurretHeadModel model;
    protected final SolarPanelAddonModel solarModel;
    protected final DamageAmpModel damageAmpModel;
    protected final RedstoneReactorModel redstoneReactorModel;

    public AbstractTurretHeadRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(TURRET_HEAD_LAYER);
        this.model = new TurretHeadModel(root);
        this.solarModel = new SolarPanelAddonModel(context.bakeLayer(SOLAR_PANEL_LAYER));
        this.damageAmpModel = new DamageAmpModel(context.bakeLayer(DAMAGE_AMP_LAYER));
        this.redstoneReactorModel = new RedstoneReactorModel(context.bakeLayer(REDSTONE_REACTOR_LAYER));
    }

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(TURRET_HEAD_LAYER, TurretHeadModel::createBodyLayer);
        event.registerLayerDefinition(SOLAR_PANEL_LAYER, SolarPanelAddonModel::createBodyLayer);
        event.registerLayerDefinition(DAMAGE_AMP_LAYER, DamageAmpModel::createBodyLayer);
        event.registerLayerDefinition(REDSTONE_REACTOR_LAYER, RedstoneReactorModel::createBodyLayer);
        event.registerLayerDefinition(RelativisticModel.LAYER_LOCATION, RelativisticModel::createBodyLayer);
        event.registerLayerDefinition(TeleporterModel.LAYER_LOCATION, TeleporterModel::createBodyLayer);
        event.registerLayerDefinition(RailgunModel.LAYER_LOCATION, RailgunModel::createBodyLayer);
        event.registerLayerDefinition(LeverModel.LAYER_LOCATION, LeverModel::createBodyLayer);
    }

    protected abstract TurretHeadModel.TurretType getTurretType();

    protected abstract ResourceLocation getTexture();

    protected boolean isIncendiary() {
        return false;
    }

    @Override
    public void render(T turretHead, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (turretHead.shouldConceal) return;

        ResourceLocation texture = getTexture();
        TurretHeadModel.TurretType type = getTurretType();

        poseStack.pushPose();
        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        float rotXY = MathUtil.getRotationXYFromYawPitch(turretHead.yaw, turretHead.pitch);
        float rotXZ = MathUtil.getRotationXZFromYawPitch(turretHead.yaw, turretHead.pitch);
        float baseFitX = turretHead.baseFitRotationX;
        float baseFitZ = turretHead.baseFitRotationZ;

        model.base.xRot = baseFitX;
        model.base.yRot = baseFitZ;
        if (isIncendiary()) {
            model.incendiaryPole.xRot = baseFitX;
            model.incendiaryPole.yRot = baseFitZ;
        } else {
            model.pole.xRot = baseFitX;
            model.pole.yRot = baseFitZ;
        }
        model.boxUnder.xRot = baseFitX;

        //setRotationForTarget: 偏航层
        model.boxUnder.yRot = rotXZ;
        model.boxLeft.xRot = rotXZ;
        model.boxRight.xRot = rotXZ;
        //头部层: CrossBar
        model.crossBar.xRot = rotXY;
        model.crossBar.yRot = rotXZ;

        //武器部件瞄准旋转
        model.setWeaponRotation(type, rotXY, rotXZ);

        //渲染
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(texture));

        //渲染基础(Base + Pole)
        if (isIncendiary()) {
            model.renderIncendiaryBase(poseStack, consumer, packedLight, packedOverlay);
        } else {
            model.renderBase(poseStack, consumer, packedLight, packedOverlay);
        }
        //渲染炮塔身体(BoxUnder + BoxLeft + BoxRight + CrossBar)
        model.renderTurretBody(poseStack, consumer, packedLight, packedOverlay);
        //渲染武器
        model.renderWeapon(type, poseStack, consumer, packedLight, packedOverlay);

        //渲染附件
        renderAddons(turretHead, poseStack, bufferSource, packedLight, packedOverlay, rotXY, rotXZ);

        poseStack.popPose();
    }

    protected void renderAddons(T turretHead, PoseStack poseStack, MultiBufferSource bufferSource,
                                int packedLight, int packedOverlay, float rotXY, float rotXZ) {
        BlockEntityTurretBase base = turretHead.getBase();
        if (base == null) return;

        if (TurretHeadUtil.hasSolarPanelAddon(base)) {
            solarModel.setRotationForTarget(rotXY, rotXZ);
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(
                    Reference.rl("textures/block/addon_solar_panel.png")));
            solarModel.renderAll(poseStack, consumer, packedLight, packedOverlay);
        }
        if (TurretHeadUtil.hasDamageAmpAddon(base)) {
            damageAmpModel.setRotationForTarget(rotXY, rotXZ);
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(
                    Reference.rl("textures/block/addon_damage_amp.png")));
            damageAmpModel.renderAll(poseStack, consumer, packedLight, packedOverlay);
        }
        if (TurretHeadUtil.hasRedstoneReactor(base)) {
            redstoneReactorModel.setRotationForTarget(rotXY, rotXZ);
            VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(
                    Reference.rl("textures/block/addon_redstone_reactor.png")));
            redstoneReactorModel.renderAll(poseStack, consumer, packedLight, packedOverlay);
        }
    }
}
