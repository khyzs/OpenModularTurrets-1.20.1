package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.gui.container.ExpanderInvMenu;
import com.khyzs.openmodularturrets.client.gui.container.TurretBaseMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, Reference.MOD_ID);

    public static final RegistryObject<MenuType<TurretBaseMenu>> TURRET_BASE = MENU_TYPES.register(
            "turret_base",
            () -> IForgeMenuType.create((windowId, inv, data) -> {
                BlockPos pos = data.readBlockPos();
                int tier = data.readInt();
                return new TurretBaseMenu(windowId, inv, pos, tier);
            })
    );

    public static final RegistryObject<MenuType<ExpanderInvMenu>> EXPANDER_INV = MENU_TYPES.register(
            "expander_inv",
            () -> IForgeMenuType.create((windowId, inv, data) -> {
                BlockPos pos = data.readBlockPos();
                return new ExpanderInvMenu(windowId, inv, pos);
            })
    );

    public static void register() {
    }
}
