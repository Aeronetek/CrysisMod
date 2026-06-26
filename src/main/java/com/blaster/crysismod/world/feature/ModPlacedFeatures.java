package com.blaster.crysismod.world.feature;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;


public class ModPlacedFeatures {

    // ----------------------------------------------------------Placement-Modifiers----------------------------------------------------------------------------------------------

    public static List<PlacementModifier> MysteriousFossilPlacement() {
        return List.of(
            CountPlacement.of(15),
            InSquarePlacement.spread(),
            PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT,
            EnvironmentScanPlacement.scanningFor(
                Direction.DOWN,
                BlockPredicate.allOf(
                    BlockPredicate.anyOf(
                        BlockPredicate.matchesTag(BlockTags.STONE_ORE_REPLACEABLES),
                        BlockPredicate.matchesTag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                    ),
                    BlockPredicate.not(
                        BlockPredicate.solid(new Vec3i(0, 1, 0))
                    )
                ),
                8
            ),
            RandomOffsetPlacement.vertical(ConstantInt.of(0)),
            BiomeFilter.biome()
        );
    }
    public static List<PlacementModifier> MysteriousFossilStructurePlacement() {
        return List.of(
            RarityFilter.onAverageOnceEvery(16),
            InSquarePlacement.spread(),
            HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()),
            BiomeFilter.biome()
        );
    }

    public static final ResourceKey<PlacedFeature> MYSTERIOUS_FOSSIL_PLACED_KEY = createKey("mysterious_fossil_placed");
    public static final ResourceKey<PlacedFeature> MYSTERIOUS_FOSSIL_STRUCTURE_PLACED_KEY = createKey("mysterious_fossil_structure_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {

        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, MYSTERIOUS_FOSSIL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MYSTERIOUS_FOSSIL_KEY),
                MysteriousFossilPlacement());
        register(context, MYSTERIOUS_FOSSIL_STRUCTURE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MYSTERIOUS_STRUCTURE_FOSSIL_KEY),
                MysteriousFossilStructurePlacement());
    }

    public static List<PlacementModifier> orePlacement(PlacementModifier placementModifierA, PlacementModifier placementModifierB) {
        return List.of(placementModifierA, InSquarePlacement.spread(), placementModifierB, BiomeFilter.biome());
    }

    public static List<PlacementModifier> commonOrePlacement(int veinsPerChunk, PlacementModifier placementModifier) {
        return orePlacement(CountPlacement.of(veinsPerChunk), placementModifier);
    }

    /// returns a list of PlacementModifiers which are common in vanilla ores with an extra added rarity
    /// - Parameters:
    ///  - rareness: this number is best between 1 and 10, (where 1 is no rareness and 10 is 10 times as rare), however numbers above 10 are acceptable
    ///  - placementModifier: a PlacementModifier of your own.
    public static List<PlacementModifier> rareOrePlacement(int rareness, PlacementModifier placementModifier) {
        return orePlacement(RarityFilter.onAverageOnceEvery(rareness), placementModifier);
    }

    private static ResourceKey<PlacedFeature> createKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(CrysisMod.MODID, name));
    }

    private static void register(BootstapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    private static void register(BootstapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration,
                                 PlacementModifier... modifiers) {
        register(context, key, configuration, List.of(modifiers));
    }

}
