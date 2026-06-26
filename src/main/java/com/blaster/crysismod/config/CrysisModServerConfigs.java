package com.blaster.crysismod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class CrysisModServerConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    
    static {
        BUILDER.push("Server Configs for Crysis Mod");

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
