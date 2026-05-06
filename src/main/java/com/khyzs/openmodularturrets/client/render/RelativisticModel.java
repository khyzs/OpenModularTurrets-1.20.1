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

public class RelativisticModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("relativistic_turret"), "main");

    public final ModelPart base;
    public final ModelPart spike1;
    public final ModelPart spike2;
    public final ModelPart spike3;
    public final ModelPart spike4;
    public final ModelPart base2;
    public final ModelPart crystal;

    public RelativisticModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.base = root.getChild("base");
        this.spike1 = root.getChild("spike1");
        this.spike2 = root.getChild("spike2");
        this.spike3 = root.getChild("spike3");
        this.spike4 = root.getChild("spike4");
        this.base2 = root.getChild("base2");
        this.crystal = root.getChild("crystal");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(0, 37).addBox(-6F, 7F, -6F, 12, 1, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("spike1",
                CubeListBuilder.create().texOffs(24, 0).addBox(-6F, 0F, -6F, 1, 8, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("spike2",
                CubeListBuilder.create().texOffs(24, 0).addBox(-6F, 0F, 5F, 1, 8, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("spike3",
                CubeListBuilder.create().texOffs(24, 0).addBox(5F, 0F, -6F, 1, 8, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("spike4",
                CubeListBuilder.create().texOffs(24, 0).addBox(5F, 0F, 5F, 1, 8, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("base2",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 6F, -2F, 4, 2, 4),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("crystal",
                CubeListBuilder.create().texOffs(0, 25).addBox(-2F, -2F, -2F, 4, 4, 4),
                PartPose.offsetAndRotation(0F, 15F, 0F, 0.7853982F, 0.7853982F, 0.7853982F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spike1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spike2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spike3.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spike4.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        base2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        crystal.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
