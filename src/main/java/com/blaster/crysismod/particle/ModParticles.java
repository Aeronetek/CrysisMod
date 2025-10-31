package com.blaster.crysismod.particle;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, CrysisMod.MODID);

    public static final RegistryObject<SimpleParticleType> ZAP_PARTICLE =
    PARTICLES.register("zap_particle", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GAUSS_BLAST =
    PARTICLES.register("gauss_blast", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> GAUSS_GUN_FIRE =
    PARTICLES.register("gauss_gun_fire", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> BLAST =
    PARTICLES.register("blast", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> BLAST_EMITTER =
    PARTICLES.register("blast_emitter", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> FRAGMENT =
    PARTICLES.register("fragment", () -> new SimpleParticleType(true));
    public static final RegistryObject<SimpleParticleType> FRAGMENT_EMITTER =
    PARTICLES.register("fragment_emitter", () -> new SimpleParticleType(true));

    public static void register(IEventBus eventBus){
        PARTICLES.register(eventBus);
    }
}
