package com.khyzs.openmodularturrets.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import com.khyzs.openmodularturrets.Reference;

public class DamageAmpModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("damage_amp"), "main");

    public final ModelPart bottomBar;
    public final ModelPart rod1;
    public final ModelPart rod2;
    public final ModelPart rod3;
    public final ModelPart rod4;
    public final ModelPart rod5;
    public final ModelPart rod6;

    public DamageAmpModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.bottomBar = root.getChild("bottomBar");
        this.rod1 = root.getChild("rod1");
        this.rod2 = root.getChild("rod2");
        this.rod3 = root.getChild("rod3");
        this.rod4 = root.getChild("rod4");
        this.rod5 = root.getChild("rod5");
        this.rod6 = root.getChild("rod6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("bottomBar",
                CubeListBuilder.create().texOffs(5, 15).addBox(-1F, 1F, -13F, 2, 1, 11),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod1",
                CubeListBuilder.create().texOffs(0, 0).addBox(1F, -5F, -13F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod2",
                CubeListBuilder.create().texOffs(0, 0).addBox(1F, -5F, -11F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod3",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -5F, -9F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod4",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -5F, -13F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod5",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2F, -5F, -11F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rod6",
                CubeListBuilder.create().texOffs(0, 0).addBox(1F, -5F, -9F, 1, 6, 1),
                PartPose.offset(0F, 16F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void setRotationForTarget(float y, float z) {
        bottomBar.xRot = y;
        bottomBar.yRot = z;
        rod1.xRot = y;
        rod1.yRot = z;
        rod2.xRot = y;
        rod2.yRot = z;
        rod3.xRot = y;
        rod3.yRot = z;
        rod4.xRot = y;
        rod4.yRot = z;
        rod5.xRot = y;
        rod5.yRot = z;
        rod6.xRot = y;
        rod6.yRot = z;
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        bottomBar.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod3.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod4.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod5.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rod6.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
