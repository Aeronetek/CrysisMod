package com.blaster.crysismod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class CrysisModClientConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Double> NANOSUIT_2_HEXAGON_SIZE;
    public static final ForgeConfigSpec.ConfigValue<Double> NANOSUIT_2_HEXAGON_HOLE_SIZE;
    public static final ForgeConfigSpec.ConfigValue<Boolean> SHOW_NANOSUIT_2_HEXAGONS;

    static {
        BUILDER.push("Client Configs for Crysis Mod");

        NANOSUIT_2_HEXAGON_SIZE = BUILDER.comment("how much percent of the screen should Nanosuit 2 hexagons be in size. On a range of 0.0 - 1.0").defineInRange("hexagon size", 0.025f, 0.0f, 1.0f);
        NANOSUIT_2_HEXAGON_HOLE_SIZE = BUILDER.comment("The size of the hole in the sea of hexagons that cover the screen On a range of 0.0 - 2.0.").defineInRange("hexagon hole size", 1.25f, 0.0, 2.0f);
        SHOW_NANOSUIT_2_HEXAGONS = BUILDER.comment("Should there be Hexagons on the screen when Nanosuit 2 is using armor mode?").define("show hexagons", true);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
