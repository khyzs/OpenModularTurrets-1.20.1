package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.entity.projectile.RocketProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class RocketProjectileRenderer extends EntityRenderer<RocketProjectile> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/rocket.png");

    public RocketProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(RocketProjectile entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();

        float yaw = Mth.lerp(partialTick, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());

        poseStack.mulPose(Axis.YP.rotationDegrees(yaw - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(pitch));

        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
        poseStack.scale(0.05625F, 0.05625F, 0.05625F);
        poseStack.translate(-4.0F, 0.0F, 0.0F);

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));

        renderNoseCone(poseStack, consumer, packedLight);

        for (int j = 0; j < 4; ++j) {
            poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
            renderCrossFace(poseStack, consumer, packedLight);
        }

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    private void renderNoseCone(PoseStack poseStack, VertexConsumer consumer, int packedLight) {
        com.mojang.blaze3d.vertex.PoseStack.Pose pose = poseStack.last();

        consumer.vertex(pose.pose(), -7.0F, -2.0F, -2.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), -1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, -2.0F, 2.0F)
                .color(255, 255, 255, 255).uv(0.15625F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), -1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, 2.0F, 2.0F)
                .color(255, 255, 255, 255).uv(0.15625F, 0.3125F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), -1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, 2.0F, -2.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.3125F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), -1.0F, 0.0F, 0.0F).endVertex();

        consumer.vertex(pose.pose(), -7.0F, 2.0F, -2.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, 2.0F, 2.0F)
                .color(255, 255, 255, 255).uv(0.15625F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, -2.0F, 2.0F)
                .color(255, 255, 255, 255).uv(0.15625F, 0.3125F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 1.0F, 0.0F, 0.0F).endVertex();
        consumer.vertex(pose.pose(), -7.0F, -2.0F, -2.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.3125F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 1.0F, 0.0F, 0.0F).endVertex();
    }

    private void renderCrossFace(PoseStack poseStack, VertexConsumer consumer, int packedLight) {
        com.mojang.blaze3d.vertex.PoseStack.Pose pose = poseStack.last();
        consumer.vertex(pose.pose(), -8.0F, -2.0F, 0.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.0F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 0.0F, 0.0F, 1.0F).endVertex();
        consumer.vertex(pose.pose(), 8.0F, -2.0F, 0.0F)
                .color(255, 255, 255, 255).uv(0.5F, 0.0F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 0.0F, 0.0F, 1.0F).endVertex();
        consumer.vertex(pose.pose(), 8.0F, 2.0F, 0.0F)
                .color(255, 255, 255, 255).uv(0.5F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 0.0F, 0.0F, 1.0F).endVertex();
        consumer.vertex(pose.pose(), -8.0F, 2.0F, 0.0F)
                .color(255, 255, 255, 255).uv(0.0F, 0.15625F)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(packedLight)
                .normal(pose.normal(), 0.0F, 0.0F, 1.0F).endVertex();
    }

    @Override
    public ResourceLocation getTextureLocation(RocketProjectile entity) {
        return TEXTURE;
    }
}
