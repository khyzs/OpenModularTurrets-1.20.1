package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.entity.projectile.TurretProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;

public class TurretProjectileRenderer extends EntityRenderer<TurretProjectile> {
    public TurretProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(TurretProjectile entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        if (entity.tickCount < 2) return;

        poseStack.pushPose();
        poseStack.translate(0, 0.15, 0);

        float yaw = Mth.lerp(partialTick, entity.yRotO, entity.getYRot());
        float pitch = Mth.lerp(partialTick, entity.xRotO, entity.getXRot());

        poseStack.mulPose(Axis.YP.rotationDegrees(yaw - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(pitch));

        poseStack.scale(0.5F, 0.5F, 0.5F);

        Minecraft.getInstance().getItemRenderer().renderStatic(
                entity.getPickResult() != null ? entity.getPickResult() :
                        new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.ARROW),
                ItemDisplayContext.NONE, packedLight, OverlayTexture.NO_OVERLAY,
                poseStack, bufferSource, entity.level(), 0);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(TurretProjectile entity) {
        return ResourceLocation.tryBuild("minecraft", "textures/misc/white.png");
    }
}
