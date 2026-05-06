package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityRocketTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class RocketTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityRocketTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/rocket_turret.png");

    public RocketTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.ROCKET;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }
}
