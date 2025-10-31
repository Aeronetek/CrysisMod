package com.blaster.crysismod.world.feature;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.google.common.base.Suppliers;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FossilFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BushFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.function.Supplier;


public class ModConfiguredFeatures {

    private static final List<ResourceLocation> MYSTERIOUS_FOSSIL_STRUCTURES = List.of(new ResourceLocation(CrysisMod.MODID, "fossils/mysterious_fossil"));
    private static final List<ResourceLocation> MYSTERIOUS_FOSSIL_2_STRUCTURES = List.of(new ResourceLocation(CrysisMod.MODID, "fossils/mysterious_fossil"));


    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_TIN_ORE_KEY = registerKey("tin_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OVERWORLD_URANIUM_ORE_KEY = registerKey("uranium_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTERIOUS_FOSSIL_KEY = registerKey("mysterious_fossil");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MYSTERIOUS_STRUCTURE_FOSSIL_KEY = registerKey("mysterious_fossil_structure");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BUSH_KEY = registerKey("bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BUSH_SPAWN_KEY = registerKey("bush_spawn");

    public static final Supplier<List<OreConfiguration.TargetBlockState>> OVERWORLD_URANIUM_ORES = Suppliers.memoize(() -> List.of(
            OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.URANIUM_ORE.get().defaultBlockState()),
            OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_URANIUM_ORE.get().defaultBlockState())));

    public static final Supplier<List<OreConfiguration.TargetBlockState>> OVERWORLD_TIN_ORES = Suppliers.memoize(() -> List.of(
            OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES), ModBlocks.TIN_ORE.get().defaultBlockState()),
            OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES), ModBlocks.DEEPSLATE_TIN_ORE.get().defaultBlockState())));

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<StructureProcessorList> holdergetter1 = context.lookup(Registries.PROCESSOR_LIST);

        register(context, MYSTERIOUS_FOSSIL_KEY, Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(ModBlocks.MYSTERIOUS_FOSSIL.get())));
        register(context, MYSTERIOUS_STRUCTURE_FOSSIL_KEY, Feature.FOSSIL, new FossilFeatureConfiguration(MYSTERIOUS_FOSSIL_STRUCTURES, MYSTERIOUS_FOSSIL_2_STRUCTURES, holdergetter1.getOrThrow(ProcessorLists.FOSSIL_ROT), holdergetter1.getOrThrow(ProcessorLists.FOSSIL_COAL), 4));

        register(context, BUSH_KEY, Feature.TREE, (
                new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(Blocks.OAK_LOG),
                        new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.simple(ModBlocks.BUSH.get()),
                        new BushFoliagePlacer(UniformInt.of(2, 3), ConstantInt.of(1), 2),
                        new TwoLayersFeatureSize(0, 0, 0)
                )
                ).build()
        );

        register(context, BUSH_SPAWN_KEY, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(new WeightedPlacedFeature(placedFeatures.getOrThrow(ModPlacedFeatures.BUSH_CHECKED_KEY), 0.5F)),
                        placedFeatures.getOrThrow(ModPlacedFeatures.BUSH_CHECKED_KEY)
                )
        );

        register(context, OVERWORLD_URANIUM_ORE_KEY, Feature.ORE, new OreConfiguration(OVERWORLD_URANIUM_ORES.get(), 7));
        register(context, OVERWORLD_TIN_ORE_KEY, Feature.ORE, new OreConfiguration(OVERWORLD_TIN_ORES.get(), 7));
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
