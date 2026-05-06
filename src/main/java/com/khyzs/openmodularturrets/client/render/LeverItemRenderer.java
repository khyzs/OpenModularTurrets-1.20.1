package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class LeverItemRenderer extends BlockEntityWithoutLevelRenderer {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/lever_block.png");
    private LeverModel model;

    public LeverItemRenderer() {
        super(null, null);
    }

    private LeverModel getModel() {
        if (model == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(LeverModel.LAYER_LOCATION);
            model = new LeverModel(root);
        }
        return model;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                             MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        LeverModel m = getModel();
        poseStack.pushPose();

        if (displayContext == ItemDisplayContext.GROUND) {
            poseStack.translate(0.5F, 0.5F, 0.5F);
            poseStack.scale(0.5F, -0.5F, -0.5F);
            poseStack.translate(0.0F, -1.5F, 0.0F);
            Quaternionf groundRot = new Quaternionf().rotateAxis(
                    (float) Math.toRadians(45.0),
                    new Vector3f(2.5F, -4.5F, -1.0F).normalize());
            poseStack.mulPose(groundRot);
        } else {
            poseStack.translate(0.5F, 1.5F, 0.5F);
            poseStack.scale(0.7F, -0.7F, -0.7F);
            poseStack.translate(0.0F, 0.4F, 0.5F);
            Quaternionf rotation = new Quaternionf().rotateAxis(
                    (float) Math.toRadians(45.0),
                    new Vector3f(2.5F, -4.5F, -1.0F).normalize());
            poseStack.mulPose(rotation);
        }

        m.setRotation(0F);
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        m.renderAll(poseStack, consumer, packedLight, packedOverlay);

        poseStack.popPose();
    }
}
