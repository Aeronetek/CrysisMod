package com.blaster.crysismod.event;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.living.JungleFrogEntity;
import com.blaster.crysismod.entity.vehicle.Parachute;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID)
    public static class ForgeBusEvents {

        @SubscribeEvent
        public static void onClientTick(final ClientTickEvent event) {
        	if (!Minecraft.getInstance().isLocalServer())
        		CrysisMod.OnGameTick(event);
        }

        @SubscribeEvent 
        public static void onServerTick(final ServerTickEvent event) {
            CrysisMod.OnGameTick(event);
        }
        
    }
    
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        
        @SubscribeEvent
        public static void Attributes(EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.CLOAK_DUMMY.get(), CloakDummy.CreateAttributes().build());
            event.put(ModEntityTypes.PARACHUTE.get(), Parachute.CreateAttributes().build());
            event.put(ModEntityTypes.JUNGLE_FROG.get(), JungleFrogEntity.CreateAttributes().build());
        }

    }
}

