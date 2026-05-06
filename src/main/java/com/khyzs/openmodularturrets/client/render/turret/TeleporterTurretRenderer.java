package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.TeleporterModel;
import com.khyzs.openmodularturrets.client.render.SolarPanelAddonModel;
import com.khyzs.openmodularturrets.client.render.DamageAmpModel;
import com.khyzs.openmodularturrets.client.render.RedstoneReactorModel;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityTeleporterTurret;
import com.khyzs.openmodularturrets.util.MathUtil;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class TeleporterTurretRenderer implements BlockEntityRenderer<BlockEntityTeleporterTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/teleporter_turret.png");

    private final TeleporterModel model;
    private final SolarPanelAddonModel solarModel;
    private final DamageAmpModel damageAmpModel;
    private final RedstoneReactorModel redstoneReactorModel;

    public TeleporterTurretRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(TeleporterModel.LAYER_LOCATION);
        this.model = new TeleporterModel(root);
        this.solarModel = new SolarPanelAddonModel(context.bakeLayer(SolarPanelAddonModel.LAYER_LOCATION));
        this.damageAmpModel = new DamageAmpModel(context.bakeLayer(DamageAmpModel.LAYER_LOCATION));
        this.redstoneReactorModel = new RedstoneReactorModel(context.bakeLayer(RedstoneReactorModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlockEntityTeleporterTurret turretHead, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (turretHead.shouldConceal) return;

        poseStack.pushPose();
        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        float rotXY = MathUtil.getRotationXYFromYawPitch(turretHead.yaw, turretHead.pitch);
        float rotXZ = MathUtil.getRotationXZFromYawPitch(turretHead.yaw, turretHead.pitch);
        float baseFitX = turretHead.baseFitRotationX;
        float baseFitZ = turretHead.baseFitRotationZ;
        float anim = turretHead.rotationAnimation;

        model.base.xRot = baseFitX;
        model.base.yRot = baseFitZ;

        model.spinner1.yRot = anim;
        model.spinner2.yRot = anim;
        model.spinner3.yRot = anim;
        model.spinner4.yRot = anim;
        model.pillarLarge.yRot = -anim;

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        model.renderAll(poseStack, consumer, packedLight, packedOverlay);

        //附件渲染
        BlockEntityTurretBase base = turretHead.getBase();
        if (base != null) {
            if (TurretHeadUtil.hasSolarPanelAddon(base)) {
                solarModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer solarConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_solar_panel.png")));
                solarModel.renderAll(poseStack, solarConsumer, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasDamageAmpAddon(base)) {
                damageAmpModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer ampConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_damage_amp.png")));
                damageAmpModel.renderAll(poseStack, ampConsumer, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasRedstoneReactor(base)) {
                redstoneReactorModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer reacConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_redstone_reactor.png")));
                redstoneReactorModel.renderAll(poseStack, reacConsumer, packedLight, packedOverlay);
            }
        }

        poseStack.popPose();
    }
}
