package com.khyzs.openmodularturrets.compatibility.jei;

import com.khyzs.openmodularturrets.client.gui.screen.TurretBaseScreen;
import mezz.jei.api.gui.handlers.IGuiContainerHandler;
import net.minecraft.client.renderer.Rect2i;

import java.util.ArrayList;
import java.util.List;

public class TurretBaseGuiHandler implements IGuiContainerHandler<TurretBaseScreen> {
    @Override
    public List<Rect2i> getGuiExtraAreas(TurretBaseScreen screen) {
        List<Rect2i> areas = new ArrayList<>();
        int x = screen.getGuiLeft();
        int y = screen.getGuiTop();

        areas.add(new Rect2i(x + 150, y + 15, 20, 55));
        areas.add(new Rect2i(x + 176, y, 80, 100));

        return areas;
    }
}
