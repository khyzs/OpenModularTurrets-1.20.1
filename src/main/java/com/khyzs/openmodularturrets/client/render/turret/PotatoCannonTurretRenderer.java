package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityPotatoCannonTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class PotatoCannonTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityPotatoCannonTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/potato_cannon_turret.png");

    public PotatoCannonTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.POTATO_CANNON;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }
}
