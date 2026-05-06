package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.RelativisticModel;
import com.khyzs.openmodularturrets.client.render.SolarPanelAddonModel;
import com.khyzs.openmodularturrets.client.render.DamageAmpModel;
import com.khyzs.openmodularturrets.client.render.RedstoneReactorModel;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityRelativisticTurret;
import com.khyzs.openmodularturrets.util.TurretHeadUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class RelativisticTurretRenderer implements BlockEntityRenderer<BlockEntityRelativisticTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/relativistic_turret.png");

    private final RelativisticModel model;
    private final SolarPanelAddonModel solarModel;
    private final DamageAmpModel damageAmpModel;
    private final RedstoneReactorModel redstoneReactorModel;

    public RelativisticTurretRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(RelativisticModel.LAYER_LOCATION);
        this.model = new RelativisticModel(root);
        this.solarModel = new SolarPanelAddonModel(context.bakeLayer(SolarPanelAddonModel.LAYER_LOCATION));
        this.damageAmpModel = new DamageAmpModel(context.bakeLayer(DamageAmpModel.LAYER_LOCATION));
        this.redstoneReactorModel = new RedstoneReactorModel(context.bakeLayer(RedstoneReactorModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlockEntityRelativisticTurret turretHead, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (turretHead.shouldConceal) return;

        poseStack.pushPose();
        poseStack.translate(0.5F, 1.5F, 0.5F);
        poseStack.scale(1.0F, -1.0F, -1.0F);

        float baseFitX = turretHead.baseFitRotationX;
        float baseFitZ = turretHead.baseFitRotationZ;
        float anim = turretHead.rotationAnimation;

        model.base.xRot = baseFitX;
        model.base.yRot = baseFitZ;
        model.spike1.xRot = baseFitX;
        model.spike1.yRot = baseFitZ;
        model.spike2.xRot = baseFitX;
        model.spike2.yRot = baseFitZ;
        model.spike3.xRot = baseFitX;
        model.spike3.yRot = baseFitZ;
        model.spike4.xRot = baseFitX;
        model.spike4.yRot = baseFitZ;
        model.base2.xRot = baseFitX;
        model.base2.yRot = baseFitZ;
        model.crystal.xRot = baseFitX;
        model.crystal.yRot = baseFitZ;
        model.crystal.xRot = anim;
        model.crystal.yRot = anim;
        model.crystal.zRot = anim;

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        model.renderAll(poseStack, consumer, packedLight, packedOverlay);

        //附件渲染
        BlockEntityTurretBase base = turretHead.getBase();
        if (base != null) {
            if (TurretHeadUtil.hasSolarPanelAddon(base)) {
                solarModel.setRotationForTarget(0, 0);
                VertexConsumer solarConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_solar_panel.png")));
                solarModel.renderAll(poseStack, solarConsumer, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasDamageAmpAddon(base)) {
                damageAmpModel.setRotationForTarget(0, 0);
                VertexConsumer ampConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_damage_amp.png")));
                damageAmpModel.renderAll(poseStack, ampConsumer, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasRedstoneReactor(base)) {
                redstoneReactorModel.setRotationForTarget(0, 0);
                VertexConsumer reacConsumer = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_redstone_reactor.png")));
                redstoneReactorModel.renderAll(poseStack, reacConsumer, packedLight, packedOverlay);
            }
        }

        poseStack.popPose();
    }
}
