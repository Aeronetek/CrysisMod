package com.blaster.crysismod.effect;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.effect.types.ElectrificationEffect;
import com.blaster.crysismod.effect.types.FlashEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECT = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, CrysisMod.MODID);

    public static final RegistryObject<MobEffect> ELECTRIFICATION = MOB_EFFECT.register("electrification", () ->
            new ElectrificationEffect(MobEffectCategory.HARMFUL, 222588321));
    public static final RegistryObject<MobEffect> FLASH = MOB_EFFECT.register("flash", () ->
            new FlashEffect(MobEffectCategory.HARMFUL, 224566001));

    public static void register(IEventBus eventBus){
        MOB_EFFECT.register(eventBus);
    }
}
