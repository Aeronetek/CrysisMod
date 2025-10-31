package com.blaster.crysismod.item;

import java.util.List;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CrysisMod.MODID);

    public static RegistryObject<CreativeModeTab> CRYSIS_MOD = CREATIVE_MODE_TABS.register("crysismod", ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.NANO_CATALYST.get())).title(Component.translatable("itemGroup.crysismod")).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
    @SubscribeEvent
    public static void addCreativeStuff(BuildCreativeModeTabContentsEvent event) {

        if (event.getTab() == CRYSIS_MOD.get()) {
            event.accept(ModItems.NANOSUIT_1_HELMET);
            event.accept(ModItems.NANOSUIT_1_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_1_LEGGINGS);
            event.accept(ModItems.NANOSUIT_1_BOOTS);
            event.accept(ModItems.NANOSUIT_KPA_HELMET);
            event.accept(ModItems.NANOSUIT_KPA_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_KPA_LEGGINGS);
            event.accept(ModItems.NANOSUIT_KPA_BOOTS);
            event.accept(ModItems.NANO_CATALYST);
            event.accept(ModItems.NANOSUIT_2_HELMET);
            event.accept(ModItems.NANOSUIT_2_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_2_LEGGINGS);
            event.accept(ModItems.NANOSUIT_2_BOOTS);
            event.accept(ModItems.NANOSUIT_2B_HELMET);
            event.accept(ModItems.NANOSUIT_2B_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_2B_LEGGINGS);
            event.accept(ModItems.NANOSUIT_2B_BOOTS);
            event.accept(ModItems.NANO_FIBERS);
            event.accept(ModItems.NANOSUIT_REMASTERED_HELMET);
            event.accept(ModItems.NANOSUIT_REMASTERED_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_REMASTERED_LEGGINGS);
            event.accept(ModItems.NANOSUIT_REMASTERED_BOOTS);

            event.accept(ModItems.PREDATOR_BOW);
            event.accept(ModItems.CARBON_IMPACT_ARROW);
            event.accept(ModItems.AIR_BURST_FRAGMENT_ARROW);
            event.accept(ModItems.SUPER_THERMITE_ARROW);
            event.accept(ModItems.ELECTRO_ARROW);
            event.accept(ModItems.RECON_ARROW);

            event.accept(ModItems.BULLET);
            event.accept(ModItems.MISSILE);
            event.accept(ModItems.PISTOL);
            event.accept(ModItems.SCAR);
            event.accept(ModItems.FY71);
            event.accept(ModItems.SHOTGUN);
            event.accept(ModItems.PRECISION_RIFLE);
            event.accept(ModItems.SMG);
            event.accept(ModItems.GAUSS_RIFLE);
            event.accept(ModItems.MINIGUN);
            event.accept(ModItems.MISSILE_LAUNCHER);
            event.accept(ModItems.MOAC);
            event.accept(ModItems.TAC_CANNON);

            event.accept(ModItems.C4);
            event.accept(ModItems.DETONATOR);
            event.accept(ModItems.LAND_MINE);
            event.accept(ModItems.FRAG_GRENADE);
            event.accept(ModItems.FLASHBANG_GRENADE);

            event.accept(ModItems.RAW_URANIUM);
            event.accept(ModItems.ENRICHED_URANIUM);
            event.accept(ModItems.DEPLETED_URANIUM);

            event.accept(ModItems.RAW_TIN);
            event.accept(ModItems.TIN_INGOT);
            event.accept(ModItems.TIN_NUGGET);

            event.accept(ModItems.SOLDIER_SPAWN_EGG);
            event.accept(ModItems.NANO_SOLDIER_SPAWN_EGG);

            event.accept(ModBlocks.MYSTERIOUS_FOSSIL);
            event.accept(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK);
            event.accept(ModBlocks.BUSH);
            event.accept(ModBlocks.URANIUM_ORE);
            event.accept(ModBlocks.DEEPSLATE_URANIUM_ORE);
            event.accept(ModBlocks.TIN_ORE);
            event.accept(ModBlocks.DEEPSLATE_TIN_ORE);
            event.accept(ModBlocks.DEPLETED_URANIUM_BLOCK);
            event.accept(ModBlocks.ENRICHED_URANIUM_BLOCK);
            event.accept(ModBlocks.RAW_URANIUM_BLOCK);
            
            List<Block> panels = ModBlocks.METAL_PANEL_BLOCKS();
            for (Block panel : panels) 
            	event.accept(panel);
            
            List<Block> reinforcedPanels = ModBlocks.REINFORCED_METAL_PANEL_BLOCKS();
            for (Block reinforcedPanel : reinforcedPanels) 
            	event.accept(reinforcedPanel);
            
            List<Block> doors = ModBlocks.METAL_DOOR_BLOCKS();
            for (Block door : doors) 
            	event.accept(door);

            List<Block> shelves = ModBlocks.METAL_SHELF_BLOCKS();
            for (Block shelf : shelves) 
            	event.accept(shelf);

            event.accept(ModBlocks.TIN_PANEL);
            event.accept(ModBlocks.RUSTY_TIN_PANEL);
            event.accept(ModBlocks.SUPPORT_BEAM);

            event.accept(ModBlocks.METAL_DOOR);
            event.accept(ModBlocks.GREEN_METAL_DOOR);
            event.accept(ModBlocks.METAL_LADDER);
            event.accept(ModBlocks.METAL_BLOCK);
            
            event.accept(ModBlocks.WOODEN_FENCING);
            event.accept(ModBlocks.DRYWALL);
            event.accept(ModBlocks.REINFORCED_BRICKS);
            event.accept(ModBlocks.THICK_JUNGLE_PLANKS);

            event.accept(ModBlocks.METAL_SHELF);
            event.accept(ModBlocks.GREEN_METAL_SHELF);
            event.accept(ModBlocks.WEAPON_CONTAINER);
            event.accept(ModBlocks.CRATE);

            event.accept(ModBlocks.METAL_STAIRS);
            event.accept(ModBlocks.METAL_FENCING);
            event.accept(ModBlocks.BARBED_WIRE);
            event.accept(ModBlocks.SAND_BAG);

            event.accept(ModBlocks.INTEL_COMPUTER);
            event.accept(ModBlocks.CENTRIFUGE);
        }
    }
}