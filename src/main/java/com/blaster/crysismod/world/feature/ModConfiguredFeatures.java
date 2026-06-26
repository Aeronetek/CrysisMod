package com.blaster.crysismod.world.feature;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FossilFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.List;


public class ModConfiguredFeatures {

    private static final List<ResourceLocation> MYSTERIOUS_FOSSIL_STRUCTURES = List.of(new ResourceLocation(CrysisMod.MODID, "fossils/mysterious_fossil"));
    private static final List<ResourceLocation> MYSTERIOUS_FOSSIL_2_STRUCTURES = List.of(new ResourceLocation(CrysisMod.MODID, "fossils/mysterious_fossil"));


    public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTERIOUS_FOSSIL_KEY = registerKey("mysterious_fossil");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTERIOUS_STRUCTURE_FOSSIL_KEY = registerKey("mysterious_fossil_structure");

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<StructureProcessorList> holdergetter1 = context.lookup(Registries.PROCESSOR_LIST);

//        register(context, MYSTERIOUS_FOSSIL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.MYSTERIOUS_FOSSIL.get())));
        register(context, MYSTERIOUS_FOSSIL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider( ModBlocks.BURIED_MYSTERIOUS_FOSSIL.get().genWorldGenStates() )));
        register(context, MYSTERIOUS_STRUCTURE_FOSSIL_KEY, Feature.FOSSIL, new FossilFeatureConfiguration(MYSTERIOUS_FOSSIL_STRUCTURES, MYSTERIOUS_FOSSIL_2_STRUCTURES, holdergetter1.getOrThrow(ProcessorLists.FOSSIL_ROT), holdergetter1.getOrThrow(ProcessorLists.FOSSIL_COAL), 4));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(CrysisMod.MODID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration
    ) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

}
