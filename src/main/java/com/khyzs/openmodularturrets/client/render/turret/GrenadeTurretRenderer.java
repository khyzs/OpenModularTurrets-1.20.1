package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityGrenadeTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class GrenadeTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityGrenadeTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/grenade_turret.png");

    public GrenadeTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.GRENADE;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }
}
