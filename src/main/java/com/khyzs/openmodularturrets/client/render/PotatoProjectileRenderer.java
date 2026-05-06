package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.entity.projectile.PotatoProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PotatoProjectileRenderer extends EntityRenderer<PotatoProjectile> {
    public PotatoProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(PotatoProjectile entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        if (entity.tickCount <= 1) return;

        poseStack.pushPose();
        poseStack.translate(0, 0.15, 0);

        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.mulPose(com.mojang.math.Axis.YP.rotationDegrees(180.0F));

        poseStack.scale(0.5F, 0.5F, 0.5F);

        ItemStack renderStack = entity.getAmmoItem().isEmpty() ? new ItemStack(Items.POTATO) : entity.getAmmoItem();
        Minecraft.getInstance().getItemRenderer().renderStatic(
                renderStack,
                ItemDisplayContext.GROUND, packedLight,
                net.minecraft.client.renderer.texture.OverlayTexture.NO_OVERLAY,
                poseStack, bufferSource, entity.level(), 0);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(PotatoProjectile entity) {
        return ResourceLocation.tryBuild("minecraft", "textures/misc/white.png");
    }
}
