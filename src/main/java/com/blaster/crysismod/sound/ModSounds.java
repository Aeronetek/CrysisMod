package com.blaster.crysismod.sound;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.AnimatedHumanoid;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, CrysisMod.MODID);

    public static RegistryObject<SoundEvent> SHOTGUN_SHOOT = ModSounds.registerSoundEvent("shotgun_shoot");
    public static RegistryObject<SoundEvent> PISTOL_SHOOT = ModSounds.registerSoundEvent("pistol_shoot");
    public static RegistryObject<SoundEvent> MACHINE_GUN_SHOOT = ModSounds.registerSoundEvent("machine_gun_shoot");
    public static RegistryObject<SoundEvent> GAUSS_RIFLE_SHOOT = ModSounds.registerSoundEvent("gauss_rifle_shoot");
    public static RegistryObject<SoundEvent> PRECISION_RIFLE_SHOOT = ModSounds.registerSoundEvent("precision_rifle_shoot");

    public static RegistryObject<SoundEvent> FRAG_GRENADE_EXPLOSION = ModSounds.registerSoundEvent("frag_grenade_explosion");
    public static RegistryObject<SoundEvent> FRAG_OUT = ModSounds.registerSoundEvent("frag_out");

    public static RegistryObject<SoundEvent> RELOAD = ModSounds.registerSoundEvent("reload");

    private static RegistryObject<SoundEvent> registerSoundEvent(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(CrysisMod.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }


}
