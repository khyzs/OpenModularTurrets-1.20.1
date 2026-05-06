package com.khyzs.openmodularturrets.client.render.turret;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.render.AbstractTurretHeadRenderer;
import com.khyzs.openmodularturrets.client.render.TurretHeadModel;
import com.khyzs.openmodularturrets.tileentity.turrets.BlockEntityGunTurret;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class MachineGunTurretRenderer extends AbstractTurretHeadRenderer<BlockEntityGunTurret> {
    private static final ResourceLocation TEXTURE = Reference.rl("textures/block/machine_gun_turret.png");

    public MachineGunTurretRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected TurretHeadModel.TurretType getTurretType() {
        return TurretHeadModel.TurretType.MACHINE_GUN;
    }

    @Override
    protected ResourceLocation getTexture() {
        return TEXTURE;
    }
}
