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

public class RailgunModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("railgun_turret"), "main");

    public final ModelPart base;
    public final ModelPart barrelTop;
    public final ModelPart barrelBot;
    public final ModelPart barrelRight;
    public final ModelPart barrelLeft;
    public final ModelPart bodyBot;
    public final ModelPart bodyTop;
    public final ModelPart binder;
    public final ModelPart rightGuard;
    public final ModelPart leftGuard;
    public final ModelPart guardBinder;

    public RailgunModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.base = root.getChild("base");
        this.barrelTop = root.getChild("barrelTop");
        this.barrelBot = root.getChild("barrelBot");
        this.barrelRight = root.getChild("barrelRight");
        this.barrelLeft = root.getChild("barrelLeft");
        this.bodyBot = root.getChild("bodyBot");
        this.bodyTop = root.getChild("bodyTop");
        this.binder = root.getChild("binder");
        this.rightGuard = root.getChild("rightGuard");
        this.leftGuard = root.getChild("leftGuard");
        this.guardBinder = root.getChild("guardBinder");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6F, 7F, -6F, 12, 1, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("barrelTop",
                CubeListBuilder.create().texOffs(25, 27).addBox(-1F, 2F, -16F, 2, 1, 17),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("barrelBot",
                CubeListBuilder.create().texOffs(25, 27).addBox(-1F, -1F, -16F, 2, 1, 17),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("barrelRight",
                CubeListBuilder.create().texOffs(25, 45).addBox(-2F, -1F, -16F, 1, 2, 17),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("barrelLeft",
                CubeListBuilder.create().texOffs(25, 45).addBox(1F, -1F, -16F, 1, 2, 17),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("bodyBot",
                CubeListBuilder.create().texOffs(0, 29).addBox(-3F, 2F, 0F, 6, 2, 6),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("bodyTop",
                CubeListBuilder.create().texOffs(0, 37).addBox(-3F, -3F, 1F, 6, 4, 6),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("binder",
                CubeListBuilder.create().texOffs(0, 21).addBox(-1F, 1F, 3F, 2, 1, 1),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("rightGuard",
                CubeListBuilder.create().texOffs(0, 47).addBox(-6.1F, -5F, -3F, 1, 8, 8),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("leftGuard",
                CubeListBuilder.create().texOffs(0, 47).addBox(5.1F, -5F, -3F, 1, 8, 8),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("guardBinder",
                CubeListBuilder.create().texOffs(0, 25).addBox(-6F, -0.9F, 0F, 12, 1, 1),
                PartPose.offset(0F, 15F, 0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    public void renderAll(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelTop.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelBot.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelRight.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        barrelLeft.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        bodyBot.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        bodyTop.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        binder.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        rightGuard.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        leftGuard.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        guardBinder.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        renderAll(poseStack, consumer, packedLight, packedOverlay);
    }
}
