package com.blaster.crysismod.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class CrysisModServerConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    
    public static final ForgeConfigSpec.ConfigValue<Boolean> C4S_DAMAGE_TERRAIN;
    public static final ForgeConfigSpec.ConfigValue<Boolean> MISSILES_DAMAGE_TERRAIN;
    public static final ForgeConfigSpec.ConfigValue<Boolean> SUPER_THERMITE_DAMAGE_TERRAIN;
    public static final ForgeConfigSpec.ConfigValue<Boolean> TAC_CANNON_DAMAGE_TERRAIN;

    static {
        BUILDER.push("Server Configs for Crysis Mod");

        C4S_DAMAGE_TERRAIN = BUILDER.comment("Should C4s Damage Terrain.").define("c4s damage terrain", false);
        MISSILES_DAMAGE_TERRAIN = BUILDER.comment("Should Missiles Damage Terrain.").define("missiles damage terrain", false);
        SUPER_THERMITE_DAMAGE_TERRAIN = BUILDER.comment("Should Super Thermite Arrows Damage Terrain.").define("super thermite damage terrain", false);
        TAC_CANNON_DAMAGE_TERRAIN = BUILDER.comment("Should Tactical Nuclear Grenades Damage Terrain.").define("tac cannons damage terrain", false);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
