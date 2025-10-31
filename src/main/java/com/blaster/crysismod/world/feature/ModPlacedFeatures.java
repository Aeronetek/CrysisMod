package com.blaster.crysismod.world.feature;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;


public class ModPlacedFeatures {

    // ----------------------------------------------------------Placement-Modifiers----------------------------------------------------------------------------------------------

    public static List<PlacementModifier> MysteriousFossilPlacement() {
        return List.of(CountPlacement.of(6), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome(),  EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.matchesBlocks(Blocks.STONE), 12), RandomOffsetPlacement.vertical(ConstantInt.of(1)), BiomeFilter.biome());
    }
    public static List<PlacementModifier> MysteriousFossilStructurePlacement() {
        return List.of( RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()), BiomeFilter.biome());
    }
   public static List<PlacementModifier> BushPlacement() {
        return List.of(InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.top()), EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), 12), BiomeFilter.biome());
    }

    public static final ResourceKey<PlacedFeature> MYSTERIOUS_FOSSIL_PLACED_KEY = createKey("mysterious_fossil_placed");
    public static final ResourceKey<PlacedFeature> MYSTERIOUS_FOSSIL_STRUCTURE_PLACED_KEY = createKey("mysterious_fossil_structure_placed");
    public static final ResourceKey<PlacedFeature> BUSH_PLACED_KEY = createKey("bush_placed");
    public static final ResourceKey<PlacedFeature> BUSH_CHECKED_KEY = createKey("bush_checked");
    public static final ResourceKey<PlacedFeature> URANIUM_PLACED_KEY = createKey("uranium_ore_placed");
    public static final ResourceKey<PlacedFeature> TIN_PLACED_KEY = createKey("tin_ore_placed");


    public static void bootstrap(BootstapContext<PlacedFeature> context) {

        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, MYSTERIOUS_FOSSIL_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MYSTERIOUS_FOSSIL_KEY),
                MysteriousFossilPlacement());
        register(context, MYSTERIOUS_FOSSIL_STRUCTURE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.MYSTERIOUS_STRUCTURE_FOSSIL_KEY),
                MysteriousFossilStructurePlacement());

        register(context, BUSH_CHECKED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BUSH_KEY),
                PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));

        register(context, BUSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.BUSH_SPAWN_KEY),
                VegetationPlacements.treePlacement(RarityFilter.onAverageOnceEvery(1)/*PlacementUtils.countExtra(50, 0.05F, 1)*/));


        register(context, URANIUM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_URANIUM_ORE_KEY),
                commonOrePlacement(7 /* VeinsPerChunk */, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-80), VerticalAnchor.aboveBottom(80))));

        register(context, TIN_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.OVERWORLD_TIN_ORE_KEY),
                commonOrePlacement(9 /* VeinsPerChunk */, HeightRangePlacement.triangle(VerticalAnchor.aboveBottom(-80), VerticalAnchor.aboveBottom(120))));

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
