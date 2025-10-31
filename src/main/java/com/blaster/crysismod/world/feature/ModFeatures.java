package com.blaster.crysismod.world.feature;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.world.feature.custom.ModTreeFeature;
import com.blaster.crysismod.world.feature.custom.config.ModTreeConfiguration;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {

    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, CrysisMod.MODID);

    public static final RegistryObject<Feature<ModTreeConfiguration>> MOD_TREES = FEATURES.register("nano_catalyst",
            () -> new ModTreeFeature(ModTreeConfiguration.CODEC));

    public static void register(IEventBus eventBus){
        FEATURES.register(eventBus);
    }

}
