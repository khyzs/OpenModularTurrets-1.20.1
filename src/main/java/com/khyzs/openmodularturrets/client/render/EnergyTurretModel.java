package com.khyzs.openmodularturrets.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import com.khyzs.openmodularturrets.Reference;

/**
 * 能量炮塔独立模型
 *
 * 底部: 对齐TurretHeadModel的标准base+pole (确保baseFit旋转正确)
 * 武器: 从Blockbench JSON转换
 *
 * 转换公式 (Blockbench JSON → Minecraft addBox):
 *   offX = fromX - 8
 *   offY = 8 - toY   (渲染器做了scale 1,-1,-1翻转)
 *   offZ = fromZ - 8
 *   sizeX/Y/Z = to - from
 *
 * 纹理布局 64×64:
 *   V=0~27:  武器部件区域
 *   V=28~36: pole (共享)
 *   V=37~50: base (共享)
 */
public class EnergyTurretModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("energy_turret"), "main");

    public final ModelPart base;
    public final ModelPart pole;

    public final ModelPart leftChamber;
    public final ModelPart rightChamber;
    public final ModelPart connectingRod;
    public final ModelPart barrelCenter;
    public final ModelPart mainBarrel;
    public final ModelPart barrelTip;
    public final ModelPart barrelRod;

    public EnergyTurretModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.base = root.getChild("base");
        this.pole = root.getChild("pole");
        this.leftChamber = root.getChild("leftChamber");
        this.rightChamber = root.getChild("rightChamber");
        this.connectingRod = root.getChild("connectingRod");
        this.barrelCenter = root.getChild("barrelCenter");
        this.mainBarrel = root.getChild("mainBarrel");
        this.barrelTip = root.getChild("barrelTip");
        this.barrelRod = root.getChild("barrelRod");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // === 底部: base(0,37) + pole(0,28), 与TurretHeadModel完全一致 ===
        root.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(0, 37).addBox(-6F, 7F, -6F, 12, 1, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("pole",
                CubeListBuilder.create().texOffs(0, 28).addBox(-2F, 4F, -2F, 4, 4, 4),
                PartPose.offset(0F, 16F, 0F));

        // === 武器部件: Blockbench JSON坐标经公式转换 ===

        // leftchamber: JSON [11,4,4]→[12,9,12], size=1×5×8
        root.addOrReplaceChild("leftChamber",
                CubeListBuilder.create().texOffs(40, 0).addBox(-4F, -1F, -4F, 1, 5, 8),
                PartPose.offset(0F, 16F, 0F));

        // rightchamber: JSON [4,4,4]→[5,9,12], size=1×5×8
        root.addOrReplaceChild("rightChamber",
                CubeListBuilder.create().texOffs(40, 14).addBox(3F, -1F, -4F, 1, 5, 8),
                PartPose.offset(0F, 16F, 0F));

        // chamberconnectingrod: JSON [5,4,6.5]→[11,5,7.5], size=6×1×1
        root.addOrReplaceChild("connectingRod",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3F, 3F, -1.5F, 6, 1, 1),
                PartPose.offset(0F, 16F, 0F));

        // barrelCenter: JSON [7,6.5,7]→[9,8.5,9], size=2×2×2
        root.addOrReplaceChild("barrelCenter",
                CubeListBuilder.create().texOffs(16, 0).addBox(-1F, -0.5F, -1F, 2, 2, 2),
                PartPose.offset(0F, 16F, 0F));

        // mainBarrel: JSON [7.7,6.5,4]→[8.4,8.5,9], size=0.7×2×5
        root.addOrReplaceChild("mainBarrel",
                CubeListBuilder.create().texOffs(0, 3).addBox(-0.3F, -0.5F, -4F, 0.7F, 2, 5),
                PartPose.offset(0F, 16F, 0F));

        // barrelTip: JSON [7.7,7.5,3]→[8.4,8,5], size=0.7×0.5×2
        root.addOrReplaceChild("barrelTip",
                CubeListBuilder.create().texOffs(14, 5).addBox(-0.3F, 0F, -5F, 0.7F, 0.5F, 2),
                PartPose.offset(0F, 16F, 0F));

        // barrelconnectingrod: JSON [7.8,5,6.6]→[8.3,8,7.1], size=0.5×3×0.5
        root.addOrReplaceChild("barrelRod",
                CubeListBuilder.create().texOffs(26, 0).addBox(-0.2F, 0F, -1.4F, 0.5F, 3, 0.5F),
                PartPose.offset(0F, 16F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer,
                          int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        pole.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        leftChamber.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rightChamber.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        connectingRod.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelCenter.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        mainBarrel.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelTip.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelRod.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer,
                               int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
