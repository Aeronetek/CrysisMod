package com.blaster.crysismod;

import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.entity.ModBlockEntities;
import com.blaster.crysismod.config.CrysisModClientConfigs;
import com.blaster.crysismod.config.CrysisModServerConfigs;
import com.blaster.crysismod.effect.ModEffects;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.inventory.ModMenuTypes;
import com.blaster.crysismod.inventory.arsenal.ArsenalScreen;
import com.blaster.crysismod.inventory.centrifuge.CentrifugeScreen;
import com.blaster.crysismod.inventory.intel_computer.IntelComputerScreen;
import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeScreen;
import com.blaster.crysismod.item.ModCreativeModeTabs;
import com.blaster.crysismod.item.ModItemProperties;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.particle.ModParticles;
import com.blaster.crysismod.sound.ModSounds;
import com.blaster.crysismod.world.feature.ModFeatures;
import com.mojang.logging.LogUtils;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(CrysisMod.MODID)
public class CrysisMod {

    public static final String MODID = "crysismod";
    public static final Logger LOGGER = LogUtils.getLogger();
    
    public static final long NANOSECONDS_PER_SECOND = 1_000_000_000;
    private static long lastTime = 0;
    private static double delta = 0;

    private static IProxy proxy;

    public CrysisMod() {

        LOGGER.info("Preparing to Construct Crysis Mod!");

        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(eventBus);

        ModBlocks.register(eventBus);

        ModCreativeModeTabs.register(eventBus);

        ModSounds.register(eventBus);

        ModBlockEntities.register(eventBus);

        ModMenuTypes.register(eventBus);

        ModEntityTypes.register(eventBus);

        ModParticles.register(eventBus);

        ModEffects.register(eventBus);

        ModFeatures.register(eventBus);

        eventBus.addListener(this::serverSetup);
        eventBus.addListener(this::commonSetup);
        eventBus.addListener(this::clientSetup);

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, CrysisModClientConfigs.SPEC, "crysismod-client.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, CrysisModServerConfigs.SPEC, "crysismod-server.toml");
        MinecraftForge.EVENT_BUS.register(this);
        LOGGER.info("Crysis Mod has been Constructed!");
    }

    public static IProxy getProxy() {
        return proxy;
    }

    private void serverSetup(final FMLDedicatedServerSetupEvent event) {

        proxy = new ServerProxy();

    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    	Messages.register();

    }

    private void clientSetup(final FMLClientSetupEvent event) {

        proxy = new ClientProxy();

        ModItemProperties.addCustomItemProperties();

        MenuScreens.register(ModMenuTypes.INTEL_COMPUTER_MENU.get(), IntelComputerScreen::new);
        MenuScreens.register(ModMenuTypes.CENTRIFUGE.get(), CentrifugeScreen::new);
        MenuScreens.register(ModMenuTypes.ARSENAL.get(), ArsenalScreen::new);
        MenuScreens.register(ModMenuTypes.NANOSUIT_UPGRADE_MENU.get(), NanosuitUpgradeScreen::new);
    }

    // called from ModEvents onClientTick and onServerTick, this is not a registered forge event
    public static void onGameTick(final TickEvent event) {
    	if (event.phase == Phase.START) {
        	long now = System.nanoTime();
        	
        	CrysisMod.delta = ((double)(now - CrysisMod.lastTime)) / (double) NANOSECONDS_PER_SECOND;
        	
        	CrysisMod.lastTime = now;

        }
    }
    
    public static double getDelta() {
    	return delta;
    }

    public static ResourceLocation location(String name) {
        return new ResourceLocation(CrysisMod.MODID, name);
    }

}
