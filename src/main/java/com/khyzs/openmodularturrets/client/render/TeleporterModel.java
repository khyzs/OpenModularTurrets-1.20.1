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

public class TeleporterModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("teleporter_turret"), "main");

    public final ModelPart base;
    public final ModelPart baseStand;
    public final ModelPart pillarLarge;
    public final ModelPart spinner1;
    public final ModelPart spinner2;
    public final ModelPart spinner3;
    public final ModelPart spinner4;

    public TeleporterModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.base = root.getChild("base");
        this.baseStand = root.getChild("baseStand");
        this.pillarLarge = root.getChild("pillarLarge");
        this.spinner1 = root.getChild("spinner1");
        this.spinner2 = root.getChild("spinner2");
        this.spinner3 = root.getChild("spinner3");
        this.spinner4 = root.getChild("spinner4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(0, 37).addBox(-6F, 7F, -6F, 12, 1, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("baseStand",
                CubeListBuilder.create().texOffs(0, 51).addBox(-6F, -1F, -6F, 12, 1, 12),
                PartPose.offset(0F, 13F, 0F));

        root.addOrReplaceChild("pillarLarge",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2F, 0F, -2F, 4, 10, 4),
                PartPose.offset(0F, 13F, 0F));

        root.addOrReplaceChild("spinner1",
                CubeListBuilder.create().texOffs(0, 14).addBox(-5F, 0F, -2F, 1, 8, 4),
                PartPose.offset(0F, 14F, 0F));

        root.addOrReplaceChild("spinner2",
                CubeListBuilder.create().texOffs(0, 26).addBox(-2F, 0F, 4F, 4, 8, 1),
                PartPose.offset(0F, 14F, 0F));

        root.addOrReplaceChild("spinner3",
                CubeListBuilder.create().texOffs(0, 26).addBox(-2F, 0F, -5F, 4, 8, 1),
                PartPose.offset(0F, 14F, 0F));

        root.addOrReplaceChild("spinner4",
                CubeListBuilder.create().texOffs(0, 14).addBox(4F, 0F, -2F, 1, 8, 4),
                PartPose.offset(0F, 14F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        baseStand.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        pillarLarge.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spinner1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spinner2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spinner3.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        spinner4.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
