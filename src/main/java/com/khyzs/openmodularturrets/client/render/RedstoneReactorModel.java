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

public class RedstoneReactorModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("redstone_reactor"), "main");

    public final ModelPart shape1;
    public final ModelPart shape2;
    public final ModelPart shape3;
    public final ModelPart shape4;
    public final ModelPart shape5;

    public RedstoneReactorModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.shape1 = root.getChild("shape1");
        this.shape2 = root.getChild("shape2");
        this.shape3 = root.getChild("shape3");
        this.shape4 = root.getChild("shape4");
        this.shape5 = root.getChild("shape5");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("shape2",
                CubeListBuilder.create().texOffs(5, 15).addBox(-1F, 0F, 0F, 2, 1, 11),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("shape5",
                CubeListBuilder.create().texOffs(5, 15).addBox(-1F, -3F, 0F, 2, 1, 11),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("shape1",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -4F, 9F, 6, 6, 6),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("shape3",
                CubeListBuilder.create().texOffs(29, 0).addBox(-1F, -6F, 11F, 2, 3, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("shape4",
                CubeListBuilder.create().texOffs(29, 0).addBox(-1F, -6F, 13F, 2, 3, 1),
                PartPose.offset(0F, 15F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void setRotationForTarget(float y, float z) {
        shape1.xRot = y;
        shape1.yRot = z;
        shape2.xRot = y;
        shape2.yRot = z;
        shape3.xRot = y;
        shape3.yRot = z;
        shape4.xRot = y;
        shape4.yRot = z;
        shape5.xRot = y;
        shape5.yRot = z;
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        shape1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape3.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape4.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape5.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
