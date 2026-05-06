package com.khyzs.openmodularturrets.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.resources.ResourceLocation;
import org.joml.Quaternionf;

public class TurretHeadItemRenderer extends BlockEntityWithoutLevelRenderer {
    private TurretHeadModel standardModel;
    private RelativisticModel relativisticModel;
    private TeleporterModel teleporterModel;
    private RailgunModel railgunModel;
    private EnergyTurretModel energyTurretModel;

    public TurretHeadItemRenderer() {
        super(null, null);
    }

    private TurretHeadModel getStandardModel() {
        if (standardModel == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(TurretHeadModel.LAYER_LOCATION);
            standardModel = new TurretHeadModel(root);
        }
        return standardModel;
    }

    private RelativisticModel getRelativisticModel() {
        if (relativisticModel == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(RelativisticModel.LAYER_LOCATION);
            relativisticModel = new RelativisticModel(root);
        }
        return relativisticModel;
    }

    private TeleporterModel getTeleporterModel() {
        if (teleporterModel == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(TeleporterModel.LAYER_LOCATION);
            teleporterModel = new TeleporterModel(root);
        }
        return teleporterModel;
    }

    private RailgunModel getRailgunModel() {
        if (railgunModel == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(RailgunModel.LAYER_LOCATION);
            railgunModel = new RailgunModel(root);
        }
        return railgunModel;
    }

    private EnergyTurretModel getEnergyTurretModel() {
        if (energyTurretModel == null) {
            ModelPart root = Minecraft.getInstance().getEntityModels().bakeLayer(EnergyTurretModel.LAYER_LOCATION);
            energyTurretModel = new EnergyTurretModel(root);
        }
        return energyTurretModel;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                             MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        TurretRenderInfoRegistry.TurretRenderInfo info = TurretRenderInfoRegistry.getRenderInfo(stack);
        if (info == null) return;

        ResourceLocation texture = info.texture();
        TurretHeadModel.TurretType type = info.type();

        poseStack.pushPose();

        if (displayContext == ItemDisplayContext.GROUND) {
            poseStack.translate(0.5F, 0.0F, 0.5F);
            poseStack.scale(0.5F, -0.5F, -0.5F);
            poseStack.translate(0.0F, -1.5F, 0.0F);
        } else {
            poseStack.translate(0.5F, 1.5F, 0.5F);
            poseStack.scale(0.7F, -0.7F, -0.7F);
            poseStack.translate(0.0F, 0.4F, 0.5F);
            Quaternionf rotation = new Quaternionf().rotateAxis(
                    (float) Math.toRadians(45.0),
                    new org.joml.Vector3f(2.5F, -4.5F, -1.0F).normalize());
            poseStack.mulPose(rotation);
        }

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutout(texture));

        switch (type) {
            case RELATIVISTIC -> {
                RelativisticModel rm = getRelativisticModel();
                rm.renderAll(poseStack, consumer, packedLight, packedOverlay);
            }
            case TELEPORTER -> {
                TeleporterModel tm = getTeleporterModel();
                tm.renderAll(poseStack, consumer, packedLight, packedOverlay);
            }
            case RAIL_GUN -> {
                RailgunModel rgm = getRailgunModel();
                rgm.renderAll(poseStack, consumer, packedLight, packedOverlay);
            }
            case ENERGY -> {
                EnergyTurretModel em = getEnergyTurretModel();
                em.renderAll(poseStack, consumer, packedLight, packedOverlay);
            }
            default -> {
                TurretHeadModel m = getStandardModel();
                m.resetAllRotations();
                boolean isIncendiary = (type == TurretHeadModel.TurretType.INCENDIARY);
                if (isIncendiary) {
                    m.renderIncendiaryBase(poseStack, consumer, packedLight, packedOverlay);
                } else {
                    m.renderBase(poseStack, consumer, packedLight, packedOverlay);
                }
                m.renderTurretBody(poseStack, consumer, packedLight, packedOverlay);
                m.renderWeapon(type, poseStack, consumer, packedLight, packedOverlay);
            }
        }

        poseStack.popPose();
    }
}
