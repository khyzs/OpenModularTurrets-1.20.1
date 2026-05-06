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

public class SolarPanelAddonModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("solar_panel_addon"), "main");

    public final ModelPart shape1;
    public final ModelPart shape2;
    public final ModelPart shape3;

    public SolarPanelAddonModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.shape1 = root.getChild("shape1");
        this.shape2 = root.getChild("shape2");
        this.shape3 = root.getChild("shape3");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("shape1",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -8F, -1F, 2, 6, 1),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0.2321598F, 0F, 0F));

        root.addOrReplaceChild("shape2",
                CubeListBuilder.create().texOffs(26, 0).addBox(-4F, -8F, -4F, 8, 1, 8),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("shape3",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1F, -8F, 0F, 2, 6, 1),
                PartPose.offsetAndRotation(0F, 16F, 0F, -0.2565324F, 0F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void setRotationForTarget(float y, float z) {
        shape1.xRot = y;
        shape1.yRot = z;
        shape2.xRot = y;
        shape2.yRot = z;
        shape3.xRot = y;
        shape3.yRot = z;
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        shape1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        shape3.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
