package com.khyzs.openmodularturrets.api.turret;

import com.khyzs.openmodularturrets.api.permission.TrustedPlayer;
import com.khyzs.openmodularturrets.util.EnumMachineMode;
import com.khyzs.openmodularturrets.util.TargetingSettings;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;

import java.util.List;

public interface IBaseController extends ITurretBaseAddonTileEntity {
    boolean isEntityValidTarget(Entity target, float yaw, float pitch);

    boolean overridesMode();

    EnumMachineMode getOverriddenMode();

    BlockPos getPositionOfBlock();

    TargetingSettings getTargetingSettings();

    List<TrustedPlayer> getTrustedPlayerList();
}
