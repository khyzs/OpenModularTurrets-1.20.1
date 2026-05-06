package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class LeverModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Reference.rl("lever"), "main");

    public final ModelPart shape1;
    public final ModelPart shape2;

    public LeverModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.shape1 = root.getChild("shape1");
        this.shape2 = root.getChild("shape2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("shape1",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -1F, -9F, 2, 2, 8),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("shape2",
                CubeListBuilder.create().texOffs(22, 0).addBox(-1F, 0F, -3F, 2, 6, 2),
                PartPose.offset(0F, 16F, 0F));

        return LayerDefinition.create(mesh, 32, 32);
    }

    public void setRotation(float rotation) {
        shape1.zRot = rotation;
        shape2.zRot = rotation;
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        shape1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
