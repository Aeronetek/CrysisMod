package com.blaster.crysismod.event;

import com.blaster.crysismod.entity.living.JungleFrogEntity;
import org.slf4j.Logger;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.custom.EntityHidingBushBlock;
import com.blaster.crysismod.capabilities.crysismod.CrysisModCapability;
import com.blaster.crysismod.capabilities.crysismod.CrysisModCapabilityProvider;
import com.blaster.crysismod.capabilities.energy.Energy;
import com.blaster.crysismod.capabilities.energy.EnergyProvider;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeCapability;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.explosive.ExplosiveBarrel;
import com.blaster.crysismod.entity.living.NanoSoldier;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.EnergySyncS2CPacket;
import com.mojang.logging.LogUtils;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ModEvents {
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID)
    public static class ForgeBusEvents {
    	public static Logger LOGGER = LogUtils.getLogger();

        @SubscribeEvent
        public static void playerTick(TickEvent.PlayerTickEvent event) {
            if (PlayerData.isProne(event.player)) {
                event.player.setForcedPose(Pose.SWIMMING);
                event.player.setSwimming(true);
            } else event.player.setForcedPose(null);
        }

        @SubscribeEvent
        public static void CantFindPlayerInBushes(LivingChangeTargetEvent event) {
            if (event.getNewTarget() != null && event.getEntity() instanceof Mob) {
                if (event.getNewTarget().level().getBlockState(new BlockPos(new Vec3i((int) event.getNewTarget().getEyePosition().x, (int) event.getNewTarget().getEyePosition().y, (int) event.getNewTarget().getEyePosition().z))).getBlock() instanceof EntityHidingBushBlock) {
                    event.setCanceled(true);
                }
            }
        }

        @SubscribeEvent
        public static void AttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player player) {
                if (!player.getCapability(EnergyProvider.ENERGY).isPresent()) {
                    event.addCapability(new ResourceLocation(CrysisMod.MODID, "energy"), new EnergyProvider());
                }
                if (!player.getCapability(SuitModeProvider.SUIT_MODE).isPresent()) {
                    event.addCapability(new ResourceLocation(CrysisMod.MODID, "suit_mode"), new SuitModeProvider());
                }
                if (!player.getCapability(CrysisModCapabilityProvider.VALUES).isPresent()) {
                    event.addCapability(new ResourceLocation(CrysisMod.MODID, "mod_data"), new CrysisModCapabilityProvider());
                }
            }
        }
        
        @SubscribeEvent
        public static void registerCapabilities(RegisterCapabilitiesEvent event) {
            event.register(Energy.class);
            event.register(SuitModeCapability.class);
            event.register(CrysisModCapability.class);
        }

        @SubscribeEvent
        public static void onPlayerJoinWorld(EntityJoinLevelEvent event) {
            if (!event.getLevel().isClientSide())
                if (event.getEntity() instanceof Player playerThatJoined) {
                    playerThatJoined.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> Messages.sendToPlayer(new EnergySyncS2CPacket(energy.getEnergy()), (ServerPlayer) playerThatJoined));
                    playerThatJoined.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> PlayerData.setMode(playerThatJoined, SuitMode.translateModeFromInt(suitModeCapability.getModeNumber())));
                }
        }
        @SubscribeEvent 
        public static void onClientTick(final ClientTickEvent event) {
        	if (!Minecraft.getInstance().isLocalServer())
        		CrysisMod.onGameTick(event);
        }
        @SubscribeEvent 
        public static void onServerTick(final ServerTickEvent event) {
            CrysisMod.onGameTick(event);
        }
        
    }
    
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        
        @SubscribeEvent
        public static void Attributes(EntityAttributeCreationEvent event) {
            event.put(ModEntityTypes.CLOAK_DUMMY.get(), CloakDummy.CreateAttributes().build());
            event.put(ModEntityTypes.PARACHUTE.get(), Parachute.CreateAttributes().build());
            event.put(ModEntityTypes.SOLDIER.get(), Soldier.CreateAttributes().build());
            event.put(ModEntityTypes.EXPLOSIVE_BARREL.get(), ExplosiveBarrel.CreateAttributes().build());
            event.put(ModEntityTypes.NANO_SOLDIER.get(), NanoSoldier.CreateAttributes().build());
            event.put(ModEntityTypes.JUNGLE_FROG.get(), JungleFrogEntity.CreateAttributes().build());
        }

    }
}

