package com.khyzs.openmodularturrets.client.render;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.blocks.BlockLever;
import com.khyzs.openmodularturrets.tileentity.BlockEntityLever;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class LeverRenderer implements BlockEntityRenderer<BlockEntityLever> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/lever_block.png");
    private final LeverModel model;

    public LeverRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new LeverModel(context.bakeLayer(LeverModel.LAYER_LOCATION));
    }

    @Override
    public void render(@NotNull BlockEntityLever lever, float partialTick, @NotNull PoseStack poseStack,
                       @NotNull MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        poseStack.pushPose();

        poseStack.translate(0.5F, 1.5F, 0.5F);

        int rotation = getBlockRotation(lever);
        poseStack.mulPose(com.mojang.math.Axis.YP.rotationDegrees(rotation * -90F));

        poseStack.scale(1.0F, -1.0F, -1.0F);

        float leverRotation = lever.isTurning() ? lever.getRotation() / 55F : 0F;
        model.setRotation(leverRotation);

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(TEXTURE));
        model.renderAll(poseStack, consumer, packedLight, packedOverlay);

        poseStack.popPose();
    }

    private int getBlockRotation(BlockEntityLever lever) {
        BlockState state = lever.getBlockState();
        if (state.hasProperty(BlockLever.ROTATION)) {
            return state.getValue(BlockLever.ROTATION);
        }
        return 0;
    }
}
