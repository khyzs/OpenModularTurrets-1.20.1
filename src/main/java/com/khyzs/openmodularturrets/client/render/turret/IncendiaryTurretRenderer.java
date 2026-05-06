package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityIncendiaryTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class IncendiaryTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityIncendiaryTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/incendiary_turret.png");

    public IncendiaryTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.INCENDIARY;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }

    @Override
    protected boolean isIncendiary() {
        return true;
    }
}
