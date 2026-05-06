package com.khyzs.openmodularturrets.init;

import com.khyzs.openmodularturrets.Reference;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Reference.MOD_ID);

    public static final RegistryObject<SoundEvent> TURRET_DEPLOY = register("turret_deploy");
    public static final RegistryObject<SoundEvent> TURRET_RETRACT = register("turret_retract");
    public static final RegistryObject<SoundEvent> WARNING = register("warning");
    public static final RegistryObject<SoundEvent> WINDUP = register("windup");
    public static final RegistryObject<SoundEvent> AMPED = register("amped");

    public static final RegistryObject<SoundEvent> BULLET_HIT = register("bullet_hit");
    public static final RegistryObject<SoundEvent> LASER_HIT = register("laser_hit");
    public static final RegistryObject<SoundEvent> RAIL_GUN_HIT = register("rail_gun_hit");

    public static final RegistryObject<SoundEvent> MACHINE_GUN_FIRE = register("machine_gun");
    public static final RegistryObject<SoundEvent> LASER_FIRE = register("laser");
    public static final RegistryObject<SoundEvent> ROCKET_FIRE = register("rocket");
    public static final RegistryObject<SoundEvent> GRENADE_FIRE = register("grenade");
    public static final RegistryObject<SoundEvent> INCENDIARY_FIRE = register("incendiary");
    public static final RegistryObject<SoundEvent> RAIL_GUN_FIRE = register("rail_gun");
    public static final RegistryObject<SoundEvent> RELATIVISTIC_FIRE = register("relativistic");
    public static final RegistryObject<SoundEvent> TELEPORT_FIRE = register("teleport");
    public static final RegistryObject<SoundEvent> POTATO_FIRE = register("potato");
    public static final RegistryObject<SoundEvent> DISPOSABLE_FIRE = register("disposable");
    public static final RegistryObject<SoundEvent> ENERGY_FIRE = register("energy");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUND_EVENTS.register(name, () ->
                SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, name)));
    }
}
