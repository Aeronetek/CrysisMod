package com.blaster.crysismod.damagesource;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;

public class ModDamageTypes {

    public static ResourceKey<DamageType> BULLETs = registerKey("bullets");

    public static void bootstrap(BootstapContext<DamageType> context) {
        context.register(BULLETs, new DamageType("bullets", 0.1F, DamageEffects.HURT));
    }

    public static DamageType getDamageType(ResourceKey<DamageType> key, Level level){
        return level.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(key).get();
    }

    public static ResourceKey<DamageType> registerKey(String name) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(CrysisMod.MODID, name));
    }
}
