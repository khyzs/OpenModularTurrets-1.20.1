package com.khyzs.openmodularturrets.compatibility.jei;

import com.khyzs.openmodularturrets.Reference;
import com.khyzs.openmodularturrets.client.gui.screen.TurretBaseScreen;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public class OMTJEIPlugin implements IModPlugin {
    private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "main");

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiContainerHandler(TurretBaseScreen.class, new TurretBaseGuiHandler());
    }
}
