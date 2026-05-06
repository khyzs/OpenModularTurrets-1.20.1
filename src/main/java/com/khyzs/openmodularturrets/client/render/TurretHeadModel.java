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

public class TurretHeadModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Reference.rl("turret_head"), "main");
    public static final int TEX_W = 64;
    public static final int TEX_H = 64;

    //共享基础部件
    public final ModelPart base;
    public final ModelPart pole;
    public final ModelPart boxUnder;
    public final ModelPart boxLeft;
    public final ModelPart boxRight;
    public final ModelPart crossBar;

    //燃烧炮塔专用Pole
    public final ModelPart incendiaryPole;

    //激光炮塔武器
    public final ModelPart laserChamber;
    public final ModelPart laserBarUnder;
    public final ModelPart laserBarMiddle;
    public final ModelPart laserBarTop;
    public final ModelPart laserCounterWeight;

    //机枪武器
    public final ModelPart machineGunStock;
    public final ModelPart machineGunBarrel;

    //燃烧炮塔武器
    public final ModelPart incendiaryBarrel1;
    public final ModelPart incendiaryBarrel2;
    public final ModelPart incendiaryTank;

    //火箭炮塔武器
    public final ModelPart rocketLauncher;
    public final ModelPart rocketMissile1;
    public final ModelPart rocketMissile2;

    //榴弹发射器武器
    public final ModelPart grenadeBarrel;
    public final ModelPart grenadeChamber;
    public final ModelPart grenadeShape1;

    //土豆炮武器
    public final ModelPart potatoBarrel;
    public final ModelPart potatoChamber;

    //一次性物品炮塔武器
    public final ModelPart disposableCannon;

    public TurretHeadModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.base = root.getChild("base");
        this.pole = root.getChild("pole");
        this.boxUnder = root.getChild("boxUnder");
        this.boxLeft = root.getChild("boxLeft");
        this.boxRight = root.getChild("boxRight");
        this.crossBar = root.getChild("crossBar");
        this.incendiaryPole = root.getChild("incendiaryPole");

        this.laserChamber = root.getChild("laserChamber");
        this.laserBarUnder = root.getChild("laserBarUnder");
        this.laserBarMiddle = root.getChild("laserBarMiddle");
        this.laserBarTop = root.getChild("laserBarTop");
        this.laserCounterWeight = root.getChild("laserCounterWeight");

        this.machineGunStock = root.getChild("machineGunStock");
        this.machineGunBarrel = root.getChild("machineGunBarrel");

        this.incendiaryBarrel1 = root.getChild("incendiaryBarrel1");
        this.incendiaryBarrel2 = root.getChild("incendiaryBarrel2");
        this.incendiaryTank = root.getChild("incendiaryTank");

        this.rocketLauncher = root.getChild("rocketLauncher");
        this.rocketMissile1 = root.getChild("rocketMissile1");
        this.rocketMissile2 = root.getChild("rocketMissile2");

        this.grenadeBarrel = root.getChild("grenadeBarrel");
        this.grenadeChamber = root.getChild("grenadeChamber");
        this.grenadeShape1 = root.getChild("grenadeShape1");

        this.potatoBarrel = root.getChild("potatoBarrel");
        this.potatoChamber = root.getChild("potatoChamber");

        this.disposableCannon = root.getChild("disposableCannon");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        //共享基础部件
        root.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(0, 37).addBox(-6F, 7F, -6F, 12, 1, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("pole",
                CubeListBuilder.create().texOffs(0, 28).addBox(-2F, 4F, -2F, 4, 4, 4),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("boxUnder",
                CubeListBuilder.create().texOffs(0, 15).addBox(-4F, 3F, -4F, 8, 1, 8),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("boxLeft",
                CubeListBuilder.create().texOffs(0, 15).addBox(-4F, 4F, -4F, 8, 1, 8),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0F, 1.570796F));

        root.addOrReplaceChild("boxRight",
                CubeListBuilder.create().texOffs(0, 15).addBox(-4F, -5F, -4F, 8, 1, 8),
                PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0F, 1.570796F));

        root.addOrReplaceChild("crossBar",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -2F, 0F, 8, 1, 1),
                PartPose.offset(0F, 16F, 0F));

        //燃烧炮塔专用Pole
        root.addOrReplaceChild("incendiaryPole",
                CubeListBuilder.create().texOffs(0, 28).addBox(-2F, 0F, -2F, 4, 4, 4),
                PartPose.offset(0F, 19F, 0F));

        //激光炮塔武器
        root.addOrReplaceChild("laserChamber",
                CubeListBuilder.create().texOffs(20, 0).addBox(-2F, -7F, -3F, 4, 7, 4),
                PartPose.offset(0F, 16F, 0.1F));

        root.addOrReplaceChild("laserBarUnder",
                CubeListBuilder.create().texOffs(37, 0).addBox(-1F, -2F, -12F, 2, 1, 10),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("laserBarMiddle",
                CubeListBuilder.create().texOffs(39, 26).addBox(-1F, -4F, -8F, 2, 1, 7),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("laserBarTop",
                CubeListBuilder.create().texOffs(37, 16).addBox(-1F, -6F, -6F, 2, 1, 7),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("laserCounterWeight",
                CubeListBuilder.create().texOffs(0, 4).addBox(-2F, -6F, 1F, 4, 4, 4),
                PartPose.offset(0F, 17F, 0F));

        //机枪武器
        root.addOrReplaceChild("machineGunStock",
                CubeListBuilder.create().texOffs(36, 0).addBox(-2F, -5F, -2F, 4, 8, 8),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("machineGunBarrel",
                CubeListBuilder.create().texOffs(32, 21).addBox(-1F, -2F, -15F, 2, 2, 14),
                PartPose.offset(0F, 17F, 0F));

        //燃烧炮塔武器
        root.addOrReplaceChild("incendiaryBarrel1",
                CubeListBuilder.create().texOffs(0, 0).addBox(1F, -1F, -10F, 2, 2, 11),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("incendiaryBarrel2",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -1F, -10F, 2, 2, 11),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("incendiaryTank",
                CubeListBuilder.create().texOffs(29, 0).addBox(-3F, -3F, -6F, 6, 4, 10),
                PartPose.offset(0F, 16F, 0F));

        //火箭炮塔武器
        root.addOrReplaceChild("rocketLauncher",
                CubeListBuilder.create().texOffs(36, 0).addBox(-2F, -5F, -2F, 4, 8, 8),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("rocketMissile1",
                CubeListBuilder.create().texOffs(0, 6).addBox(-1F, -5F, -4F, 2, 2, 2),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("rocketMissile2",
                CubeListBuilder.create().texOffs(0, 6).addBox(-1F, -1F, -4F, 2, 2, 2),
                PartPose.offset(0F, 16F, 0F));

        //榴弹发射器武器
        root.addOrReplaceChild("grenadeBarrel",
                CubeListBuilder.create().texOffs(32, 0).addBox(-2F, -4F, -8F, 4, 4, 12),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("grenadeChamber",
                CubeListBuilder.create().texOffs(35, 20).addBox(-3F, -5F, 3F, 6, 6, 6),
                PartPose.offset(0F, 16F, 0F));

        root.addOrReplaceChild("grenadeShape1",
                CubeListBuilder.create().texOffs(0, 5).addBox(-1F, -6F, -7F, 2, 2, 4),
                PartPose.offset(0F, 16F, 0F));

        //土豆炮武器
        root.addOrReplaceChild("potatoBarrel",
                CubeListBuilder.create().texOffs(36, 0).addBox(-1F, -2F, -11F, 2, 3, 12),
                PartPose.offset(0F, 15F, 0F));

        root.addOrReplaceChild("potatoChamber",
                CubeListBuilder.create().texOffs(0, 4).addBox(-2F, -3F, 1F, 4, 4, 4),
                PartPose.offset(0F, 15F, 0F));

        //一次性物品炮塔武器
        root.addOrReplaceChild("disposableCannon",
                CubeListBuilder.create().texOffs(20, 0).addBox(-2F, -3F, -12F, 4, 4, 14),
                PartPose.offset(0F, 16F, 0F));

        return LayerDefinition.create(mesh, TEX_W, TEX_H);
    }

    public void renderBase(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        pole.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    public void renderIncendiaryBase(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        base.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        incendiaryPole.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    public void renderTurretBody(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        boxUnder.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        boxLeft.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        boxRight.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
        crossBar.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
    }

    public enum TurretType {
        LASER,
        MACHINE_GUN,
        INCENDIARY,
        ROCKET,
        GRENADE,
        RAIL_GUN,
        DISPOSABLE,
        POTATO_CANNON,
        RELATIVISTIC,
        TELEPORTER,
        ENERGY // 能量炮塔, 使用独立模型EnergyTurretModel, 此处仅作路由标记
    }

    public void renderWeapon(TurretType type, PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay) {
        switch (type) {
            case LASER -> {
                laserChamber.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                laserBarUnder.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                laserBarMiddle.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                laserBarTop.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                laserCounterWeight.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case MACHINE_GUN -> {
                machineGunStock.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                machineGunBarrel.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case INCENDIARY -> {
                incendiaryBarrel1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                incendiaryBarrel2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                incendiaryTank.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case ROCKET -> {
                rocketLauncher.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                rocketMissile1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                rocketMissile2.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case GRENADE -> {
                grenadeBarrel.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                grenadeChamber.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                grenadeShape1.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case POTATO_CANNON -> {
                potatoBarrel.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
                potatoChamber.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case DISPOSABLE -> {
                disposableCannon.render(poseStack, consumer, packedLight, packedOverlay, 1F, 1F, 1F, 1F);
            }
            case RAIL_GUN, RELATIVISTIC, TELEPORTER, ENERGY -> {}
        }
    }

    public void setWeaponRotation(TurretType type, float rotXY, float rotXZ) {
        switch (type) {
            case LASER -> {
                laserChamber.xRot = rotXY; laserChamber.yRot = rotXZ;
                laserBarUnder.xRot = rotXY; laserBarUnder.yRot = rotXZ;
                laserBarMiddle.xRot = rotXY; laserBarMiddle.yRot = rotXZ;
                laserBarTop.xRot = rotXY; laserBarTop.yRot = rotXZ;
                laserCounterWeight.xRot = rotXY; laserCounterWeight.yRot = rotXZ;
            }
            case MACHINE_GUN -> {
                machineGunStock.xRot = rotXY; machineGunStock.yRot = rotXZ;
                machineGunBarrel.xRot = rotXY; machineGunBarrel.yRot = rotXZ;
            }
            case INCENDIARY -> {
                incendiaryBarrel1.xRot = rotXY; incendiaryBarrel1.yRot = rotXZ;
                incendiaryBarrel2.xRot = rotXY; incendiaryBarrel2.yRot = rotXZ;
                incendiaryTank.xRot = rotXY; incendiaryTank.yRot = rotXZ;
            }
            case ROCKET -> {
                rocketLauncher.xRot = rotXY; rocketLauncher.yRot = rotXZ;
                rocketMissile1.xRot = rotXY; rocketMissile1.yRot = rotXZ;
                rocketMissile2.xRot = rotXY; rocketMissile2.yRot = rotXZ;
            }
            case GRENADE -> {
                grenadeBarrel.xRot = rotXY; grenadeBarrel.yRot = rotXZ;
                grenadeChamber.xRot = rotXY; grenadeChamber.yRot = rotXZ;
                grenadeShape1.xRot = rotXY; grenadeShape1.yRot = rotXZ;
            }
            case POTATO_CANNON -> {
                potatoBarrel.xRot = rotXY; potatoBarrel.yRot = rotXZ;
                potatoChamber.xRot = rotXY; potatoChamber.yRot = rotXZ;
            }
            case DISPOSABLE -> {
                disposableCannon.xRot = rotXY; disposableCannon.yRot = rotXZ;
            }
            case RAIL_GUN, RELATIVISTIC, TELEPORTER, ENERGY -> {}
        }
    }

    public void resetAllRotations() {
        base.xRot = 0; base.yRot = 0;
        pole.xRot = 0; pole.yRot = 0;
        incendiaryPole.xRot = 0; incendiaryPole.yRot = 0;
        boxUnder.xRot = 0; boxUnder.yRot = 0;
        boxLeft.xRot = 0; boxRight.xRot = 0;
        crossBar.xRot = 0; crossBar.yRot = 0;

        laserChamber.xRot = 0; laserChamber.yRot = 0;
        laserBarUnder.xRot = 0; laserBarUnder.yRot = 0;
        laserBarMiddle.xRot = 0; laserBarMiddle.yRot = 0;
        laserBarTop.xRot = 0; laserBarTop.yRot = 0;
        laserCounterWeight.xRot = 0; laserCounterWeight.yRot = 0;

        machineGunStock.xRot = 0; machineGunStock.yRot = 0;
        machineGunBarrel.xRot = 0; machineGunBarrel.yRot = 0;

        incendiaryBarrel1.xRot = 0; incendiaryBarrel1.yRot = 0;
        incendiaryBarrel2.xRot = 0; incendiaryBarrel2.yRot = 0;
        incendiaryTank.xRot = 0; incendiaryTank.yRot = 0;

        rocketLauncher.xRot = 0; rocketLauncher.yRot = 0;
        rocketMissile1.xRot = 0; rocketMissile1.yRot = 0;
        rocketMissile2.xRot = 0; rocketMissile2.yRot = 0;

        grenadeBarrel.xRot = 0; grenadeBarrel.yRot = 0;
        grenadeChamber.xRot = 0; grenadeChamber.yRot = 0;
        grenadeShape1.xRot = 0; grenadeShape1.yRot = 0;

        potatoBarrel.xRot = 0; potatoBarrel.yRot = 0;
        potatoChamber.xRot = 0; potatoChamber.yRot = 0;

        disposableCannon.xRot = 0; disposableCannon.yRot = 0;

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
    }
}
