package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.RailgunModel;
import com.khyzs.openmodularturrets.client.render.SolarPanelAddonModel;
import com.khyzs.openmodularturrets.client.render.DamageAmpModel;
import com.khyzs.openmodularturrets.client.render.RedstoneReactorModel;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityRailGunTurret;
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

public class RailGunTurretRenderer implements BlockEntityRenderer<BlockEntityRailGunTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/rail_gun_turret.png");

    private final RailgunModel model;
    private final SolarPanelAddonModel solarModel;
    private final DamageAmpModel damageAmpModel;
    private final RedstoneReactorModel redstoneReactorModel;

    public RailGunTurretRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(RailgunModel.LAYER_LOCATION);
        this.model = new RailgunModel(root);
        this.solarModel = new SolarPanelAddonModel(context.bakeLayer(SolarPanelAddonModel.LAYER_LOCATION));
        this.damageAmpModel = new DamageAmpModel(context.bakeLayer(DamageAmpModel.LAYER_LOCATION));
        this.redstoneReactorModel = new RedstoneReactorModel(context.bakeLayer(RedstoneReactorModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlockEntityRailGunTurret turretHead, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (turretHead.shouldConceal) return;

        poseStack.pushPose();
        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        float rotXY = MathUtil.getRotationXYFromYawPitch(turretHead.yaw, turretHead.pitch);
        float rotXZ = MathUtil.getRotationXZFromYawPitch(turretHead.yaw, turretHead.pitch);
        float baseFitX = turretHead.baseFitRotationX;
        float baseFitZ = turretHead.baseFitRotationZ;

        model.base.xRot = baseFitX;
        model.base.yRot = baseFitZ;

        model.barrelTop.xRot = rotXY; model.barrelTop.yRot = rotXZ;
        model.barrelBot.xRot = rotXY; model.barrelBot.yRot = rotXZ;
        model.barrelRight.xRot = rotXY; model.barrelRight.yRot = rotXZ;
        model.barrelLeft.xRot = rotXY; model.barrelLeft.yRot = rotXZ;
        model.bodyBot.xRot = rotXY; model.bodyBot.yRot = rotXZ;
        model.bodyTop.xRot = rotXY; model.bodyTop.yRot = rotXZ;
        model.binder.xRot = rotXY; model.binder.yRot = rotXZ;
        model.rightGuard.xRot = rotXY; model.rightGuard.yRot = rotXZ;
        model.leftGuard.xRot = rotXY; model.leftGuard.yRot = rotXZ;
        model.guardBinder.xRot = rotXY; model.guardBinder.yRot = rotXZ;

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
