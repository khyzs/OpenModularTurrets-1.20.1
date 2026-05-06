package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityDisposableTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class DisposableTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityDisposableTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/disposable_item_turret.png");

    public DisposableTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.DISPOSABLE;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }
}
