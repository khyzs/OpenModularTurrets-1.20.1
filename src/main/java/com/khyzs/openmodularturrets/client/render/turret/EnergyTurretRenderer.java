package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.*;
import com.khyzs.openmodularturrets.tileentity.BlockEntityTurretBase;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityEnergyTurret;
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

/**
 * 能量充能炮塔独立渲染器
 *
 * 旋转控制:
 *   base + pole  → baseFit旋转(底座朝向基座, 对齐所有标准炮塔)
 *   武器部件     → 瞄准旋转(rotXY + rotXZ)
 *   barrelCenter → 额外持续动画(能量核心旋转)
 */
public class EnergyTurretRenderer implements BlockEntityRenderer<BlockEntityEnergyTurret> {
    private static final ResourceLocation TEXTURE =
            Reference.rl("textures/block/energy_turret.png");

    private final EnergyTurretModel model;
    private final SolarPanelAddonModel solarModel;
    private final DamageAmpModel damageAmpModel;
    private final RedstoneReactorModel redstoneReactorModel;

    public EnergyTurretRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(EnergyTurretModel.LAYER_LOCATION);
        this.model = new EnergyTurretModel(root);
        this.solarModel = new SolarPanelAddonModel(
                context.bakeLayer(SolarPanelAddonModel.LAYER_LOCATION));
        this.damageAmpModel = new DamageAmpModel(
                context.bakeLayer(DamageAmpModel.LAYER_LOCATION));
        this.redstoneReactorModel = new RedstoneReactorModel(
                context.bakeLayer(RedstoneReactorModel.LAYER_LOCATION));
    }

    @Override
    public void render(BlockEntityEnergyTurret turretHead, float partialTick, PoseStack poseStack,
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

        //Base + Pole: baseFit旋转(朝向基座)
        model.base.xRot = baseFitX;
        model.base.yRot = baseFitZ;
        model.pole.xRot = baseFitX;
        model.pole.yRot = baseFitZ;

        //武器部件: 瞄准旋转
        model.leftChamber.xRot = rotXY; model.leftChamber.yRot = rotXZ;
        model.rightChamber.xRot = rotXY; model.rightChamber.yRot = rotXZ;
        model.connectingRod.xRot = rotXY; model.connectingRod.yRot = rotXZ;
        model.mainBarrel.xRot = rotXY; model.mainBarrel.yRot = rotXZ;
        model.barrelTip.xRot = rotXY; model.barrelTip.yRot = rotXZ;
        model.barrelRod.xRot = rotXY; model.barrelRod.yRot = rotXZ;

        //barrelCenter: 瞄准旋转 + 额外持续动画旋转
        model.barrelCenter.xRot = rotXY;
        model.barrelCenter.yRot = rotXZ + anim * 2.0F;

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        model.renderAll(poseStack, consumer, packedLight, packedOverlay);

        //附件渲染
        BlockEntityTurretBase base = turretHead.getBase();
        if (base != null) {
            if (TurretHeadUtil.hasSolarPanelAddon(base)) {
                solarModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer sc = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_solar_panel.png")));
                solarModel.renderAll(poseStack, sc, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasDamageAmpAddon(base)) {
                damageAmpModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer ac = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_damage_amp.png")));
                damageAmpModel.renderAll(poseStack, ac, packedLight, packedOverlay);
            }
            if (TurretHeadUtil.hasRedstoneReactor(base)) {
                redstoneReactorModel.setRotationForTarget(rotXY, rotXZ);
                VertexConsumer rc = bufferSource.getBuffer(RenderType.entityCutout(
                        Reference.rl("textures/block/addon_redstone_reactor.png")));
                redstoneReactorModel.renderAll(poseStack, rc, packedLight, packedOverlay);
            }
        }

        poseStack.popPose();
    }
}
