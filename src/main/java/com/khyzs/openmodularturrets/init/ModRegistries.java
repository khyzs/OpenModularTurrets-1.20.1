package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import com.tterrag.registrate.Registrate;

public class ModRegistries {
    private static final Registrate REGISTRATE = Registrate.create(Reference.MOD_ID);

    public static Registrate get() {
        return REGISTRATE;
    }

    public static void register() {
        ModBlocks.register();
        ModBlockEntities.register();
        ModEntities.register();
    }
}
