package com.blaster.crysismod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class CrysisModClientConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    private static final ForgeConfigSpec.ConfigValue<Double> NANOSUIT_2_HEXAGON_SIZE;
    private static final ForgeConfigSpec.ConfigValue<Double> NANOSUIT_2_HEXAGON_HOLE_SIZE;
    private static final ForgeConfigSpec.ConfigValue<Boolean> SHOW_NANOSUIT_2_HEXAGONS;

    private static float Nanosuit2HexagonSizeCache = 0.025f;
    private static float Nanosuit2HexagonHoleSizeCache = 1.25f;
    private static boolean ShowNanosuit2Hexagons = true;

    private static final ForgeConfigSpec.DoubleValue NANOSUIT_ENERGY_X_PERCENT;
    private static final ForgeConfigSpec.DoubleValue NANOSUIT_ENERGY_Y_PERCENT;
    private static final ForgeConfigSpec.DoubleValue NANOSUIT_ENERGY_WIDTH_PERCENT;

    private static float NanosuitEnergyXPercentCache = 0.05f;
    private static float NanosuitEnergyYPercentCache = 0.05f;
    private static float NanosuitEnergyWidthPercentCache = 0.2f;

    static {
        BUILDER.push("Client Configs for Crysis Mod");

        NANOSUIT_2_HEXAGON_SIZE = BUILDER
                .comment("how much percent of the screen should Nanosuit 2 hexagons be in size. On a range of 0.0 - 1.0")
                .defineInRange("hexagon size", Nanosuit2HexagonSizeCache, 0.0f, 1.0f);
        NANOSUIT_2_HEXAGON_HOLE_SIZE = BUILDER
                .comment("The size of the hole in the sea of hexagons that cover the screen On a range of 0.0 - 2.0.")
                .defineInRange("hexagon hole size", Nanosuit2HexagonHoleSizeCache, 0.0, 2.0f);
        SHOW_NANOSUIT_2_HEXAGONS = BUILDER
                .comment("Should there be Hexagons on the screen when Nanosuit 2 is using armor mode?")
                .define("show hexagons", ShowNanosuit2Hexagons);

        NANOSUIT_ENERGY_X_PERCENT = BUILDER
                .comment("how much percent of the window's width this element should be positioned from the bottom right corner, (can be adjusted in game through upgrade menu), (Range: 0.0 - 1.0 where 0.0 is 0%, 0.5 is 50%, 1.0 is 100%)")
                .defineInRange("nanosuit 1 energy x percent", NanosuitEnergyXPercentCache, 0.0f, 1.0f);
        NANOSUIT_ENERGY_Y_PERCENT = BUILDER
                .comment("how much percent of the window's height this element should be positioned from the bottom right corner, (can be adjusted in game through upgrade menu), (Range: 0.0 - 1.0 where 0.0 is 0%, 0.5 is 50%, 1.0 is 100%)")
                .defineInRange("nanosuit 1 energy y percent", NanosuitEnergyYPercentCache, 0.0f, 1.0f);
        NANOSUIT_ENERGY_WIDTH_PERCENT = BUILDER
                .comment("how much percent of the window's width this element should be, (can be adjusted in game through upgrade menu), (Range: 0.0 - 1.0 where 0.0 is 0%, 0.5 is 50%, 1.0 is 100%)")
                .defineInRange("nanosuit 1 energy width percent", NanosuitEnergyWidthPercentCache, 0.0f, 1.0f);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    public static void InitializeCache() {
        Nanosuit2HexagonSizeCache = (float) NANOSUIT_2_HEXAGON_SIZE.get().doubleValue();
        Nanosuit2HexagonHoleSizeCache = (float) NANOSUIT_2_HEXAGON_HOLE_SIZE.get().doubleValue();
        ShowNanosuit2Hexagons = SHOW_NANOSUIT_2_HEXAGONS.get();

        NanosuitEnergyXPercentCache = (float) NANOSUIT_ENERGY_X_PERCENT.get().doubleValue();
        NanosuitEnergyYPercentCache = (float) NANOSUIT_ENERGY_Y_PERCENT.get().doubleValue();
        NanosuitEnergyWidthPercentCache = (float) NANOSUIT_ENERGY_WIDTH_PERCENT.get().doubleValue();
    }

    public static float GetNanosuit2HexagonSizeCache() {
        return Nanosuit2HexagonSizeCache;
    }

    public static float GetNanosuit2HexagonHoleSizeCache() {
        return Nanosuit2HexagonHoleSizeCache;
    }

    public static boolean IsShowNanosuit2Hexagons() {
        return ShowNanosuit2Hexagons;
    }

    public static float GetNanosuitEnergyXPercentCache() {
        return NanosuitEnergyXPercentCache;
    }
    public static float GetNanosuitEnergyYPercentCache() {
        return NanosuitEnergyYPercentCache;
    }
    public static float GetNanosuitEnergyWidthPercentCache() {
        return NanosuitEnergyWidthPercentCache;
    }
    public static void SetNanosuitEnergyXPercentCache(float value) {
        NanosuitEnergyXPercentCache = value;
    }
    public static void SetNanosuitEnergyYPercentCache(float value) {
        NanosuitEnergyYPercentCache = value;
    }
    public static void SetNanosuitEnergyWidthPercentCache(float value) {
        NanosuitEnergyWidthPercentCache = value;
    }

    public static void CompleteNanosuitEnergyModification() {
        NANOSUIT_ENERGY_X_PERCENT.set((double) NanosuitEnergyXPercentCache);
        NANOSUIT_ENERGY_Y_PERCENT.set((double) NanosuitEnergyYPercentCache);
        NANOSUIT_ENERGY_WIDTH_PERCENT.set((double) NanosuitEnergyWidthPercentCache);
    }
}
