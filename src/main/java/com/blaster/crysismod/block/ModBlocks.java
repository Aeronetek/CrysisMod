package com.blaster.crysismod.block;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.custom.*;
import com.blaster.crysismod.block.entity.ModContainerBlockEntity;
import com.blaster.crysismod.item.ModItems;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;
import java.util.List;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, CrysisMod.MODID);

    public static final RegistryObject<Block> MYSTERIOUS_FOSSIL = registerBlock("mysterious_fossil",
    	() -> new MysteriousFossilBlock(BlockBehaviour.Properties.of()
    		.strength(6f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<Block> MYSTERIOUS_FOSSIL_BLOCK = registerBlock("mysterious_fossil_block",
    	() -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
    		.strength(6f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<Block> BUSH = registerBlock("bush",
    	() -> new EntityHidingBushBlock(BlockBehaviour.Properties.of().sound(SoundType.GRASS)
    		.strength(0.2f).noOcclusion().noCollission()));
    public static final RegistryObject<Block> URANIUM_ORE = registerBlock("uranium_ore",
    	() -> new Block(BlockBehaviour.Properties.of()
    		.strength(3f).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DEEPSLATE_URANIUM_ORE = registerBlock("deepslate_uranium_ore",
    	() -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE)
    		.strength(3f).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ENRICHED_URANIUM_BLOCK = registerBlock("enriched_uranium_block",
    	() -> new Block(BlockBehaviour.Properties.of().sound(SoundType.SAND)
    		.strength(0.85f)));
    public static final RegistryObject<Block> DEPLETED_URANIUM_BLOCK = registerBlock("depleted_uranium_block",
    	() -> new Block(BlockBehaviour.Properties.of()
    		.strength(4f).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> RAW_URANIUM_BLOCK = registerBlock("raw_uranium_block",
    	() -> new Block(BlockBehaviour.Properties.of()
    		.strength(5f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> TIN_ORE = registerBlock("tin_ore",
    	() -> new Block(BlockBehaviour.Properties.of()
    		.strength(3f).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore",
    	() -> new Block(BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE)
    		.strength(3f).requiresCorrectToolForDrops()));

   public static final RegistryObject<Block> METAL_PANEL = registerBlock("metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> GREEN_METAL_PANEL = registerBlock("green_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> RED_METAL_PANEL = registerBlock("red_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> BLUE_METAL_PANEL = registerBlock("blue_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> LIGHT_BLUE_METAL_PANEL = registerBlock("light_blue_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
   public static final RegistryObject<Block> LIME_METAL_PANEL = registerBlock("lime_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> CYAN_METAL_PANEL = registerBlock("cyan_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> PURPLE_METAL_PANEL = registerBlock("purple_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> MAGENTA_METAL_PANEL = registerBlock("magenta_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> PINK_METAL_PANEL = registerBlock("pink_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> ORANGE_METAL_PANEL = registerBlock("orange_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> BLACK_METAL_PANEL = registerBlock("black_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> BROWN_METAL_PANEL = registerBlock("brown_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> WHITE_METAL_PANEL = registerBlock("white_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> YELLOW_METAL_PANEL = registerBlock("yellow_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));
   public static final RegistryObject<Block> GRAY_METAL_PANEL = registerBlock("gray_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(10f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.METAL)));

   public static final RegistryObject<Block> REINFORCED_METAL_PANEL = registerBlock("reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> GREEN_REINFORCED_METAL_PANEL = registerBlock("green_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> RED_REINFORCED_METAL_PANEL = registerBlock("red_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> BLUE_REINFORCED_METAL_PANEL = registerBlock("blue_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> LIGHT_BLUE_REINFORCED_METAL_PANEL = registerBlock("light_blue_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> LIME_REINFORCED_METAL_PANEL = registerBlock("lime_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> CYAN_REINFORCED_METAL_PANEL = registerBlock("cyan_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> PURPLE_REINFORCED_METAL_PANEL = registerBlock("purple_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> MAGENTA_REINFORCED_METAL_PANEL = registerBlock("magenta_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> PINK_REINFORCED_METAL_PANEL = registerBlock("pink_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> ORANGE_REINFORCED_METAL_PANEL = registerBlock("orange_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> BLACK_REINFORCED_METAL_PANEL = registerBlock("black_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> BROWN_REINFORCED_METAL_PANEL = registerBlock("brown_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> WHITE_REINFORCED_METAL_PANEL = registerBlock("white_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> YELLOW_REINFORCED_METAL_PANEL = registerBlock("yellow_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   public static final RegistryObject<Block> GRAY_REINFORCED_METAL_PANEL = registerBlock("gray_reinforced_metal_panel",
    	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()
    		.strength(20f).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000).sound(SoundType.METAL)));
   
   public static final RegistryObject<Block> TIN_PANEL = registerBlock("tin_panel",
		   	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()		
				   .strength(7f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
   public static final RegistryObject<Block> RUSTY_TIN_PANEL = registerBlock("rusty_tin_panel",
		   	() -> new MetalPanelBlock(BlockBehaviour.Properties.of()		
				   .strength(7f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));

   public static final RegistryObject<Block> METAL_DOOR = registerBlock("metal_door",
    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
    		.strength(10f).sound(SoundType.METAL).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000)));
   public static final RegistryObject<Block> GREEN_METAL_DOOR = registerBlock("green_metal_door",
    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
    		.strength(10f).sound(SoundType.METAL).requiresCorrectToolForDrops().noOcclusion().explosionResistance(64000)));
	   public static final RegistryObject<Block> RED_METAL_DOOR = registerBlock("red_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> BLUE_METAL_DOOR = registerBlock("blue_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> LIGHT_BLUE_METAL_DOOR = registerBlock("light_blue_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> LIME_METAL_DOOR = registerBlock("lime_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> CYAN_METAL_DOOR = registerBlock("cyan_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> PURPLE_METAL_DOOR = registerBlock("purple_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> MAGENTA_METAL_DOOR = registerBlock("magenta_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> PINK_METAL_DOOR = registerBlock("pink_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> ORANGE_METAL_DOOR = registerBlock("orange_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> BLACK_METAL_DOOR = registerBlock("black_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> BROWN_METAL_DOOR = registerBlock("brown_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> WHITE_METAL_DOOR = registerBlock("white_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> YELLOW_METAL_DOOR = registerBlock("yellow_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));
	   public static final RegistryObject<Block> GRAY_METAL_DOOR = registerBlock("gray_metal_door",
	    	() -> new MetalDoorBlock(BlockBehaviour.Properties.of()
	    		.strength(10f).requiresCorrectToolForDrops().noOcclusion()));

  public static final RegistryObject<Block> METAL_LADDER = registerBlock("metal_ladder",
   	() -> new MetalLadderBlock(BlockBehaviour.Properties.of()
		   .strength(20f).sound(SoundType.METAL).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.COPPER)));
   public static final RegistryObject<Block> METAL_BLOCK = registerBlock("metal_block",
   	() -> new Block(BlockBehaviour.Properties.of()
		   .strength(3f).requiresCorrectToolForDrops().sound(SoundType.COPPER)));

   public static SoundEvent SHELF_OPEN_SOUND = SoundEvents.BARREL_OPEN;
   public static SoundEvent SHELF_CLOSE_SOUND = SoundEvents.BARREL_CLOSE;
   
   public static final RegistryObject<Block> METAL_SHELF = registerBlock("metal_shelf",
   	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
		   .strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> GREEN_METAL_SHELF = registerBlock("green_metal_shelf",
   	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
		   .strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> LIGHT_GRAY_METAL_SHELF = registerBlock("light_gray_metal_shelf",
   	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
		   .strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
      public static final RegistryObject<Block> RED_METAL_SHELF = registerBlock("red_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of() 
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> BLUE_METAL_SHELF = registerBlock("blue_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> LIGHT_BLUE_METAL_SHELF = registerBlock("light_blue_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> LIME_METAL_SHELF = registerBlock("lime_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> CYAN_METAL_SHELF = registerBlock("cyan_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> PURPLE_METAL_SHELF = registerBlock("purple_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> MAGENTA_METAL_SHELF = registerBlock("magenta_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> PINK_METAL_SHELF = registerBlock("pink_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> ORANGE_METAL_SHELF = registerBlock("orange_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> BLACK_METAL_SHELF = registerBlock("black_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> BROWN_METAL_SHELF = registerBlock("brown_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> WHITE_METAL_SHELF = registerBlock("white_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> YELLOW_METAL_SHELF = registerBlock("yellow_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));
   public static final RegistryObject<Block> GRAY_METAL_SHELF = registerBlock("gray_metal_shelf",
    	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
    		.strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.shelf", ModContainerBlockEntity.MenuType.ONE_ROW, SHELF_OPEN_SOUND, SHELF_CLOSE_SOUND));

   public static final RegistryObject<Block> WEAPON_CONTAINER = registerBlock("weapon_container",
   	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
		   .strength(2f).requiresCorrectToolForDrops().noOcclusion(), "container.weapon_container", ModContainerBlockEntity.MenuType.ONE_ROW, SoundEvents.BARREL_OPEN, SoundEvents.BARREL_CLOSE));
   public static final RegistryObject<Block> CRATE = registerBlock("crate",
   	() -> new ModContainerBlock(BlockBehaviour.Properties.of()
		   .strength(2f).noOcclusion().sound(SoundType.WOOD), "container.crate", ModContainerBlockEntity.MenuType.THREE_ROWS, SoundEvents.BARREL_OPEN, SoundEvents.BARREL_CLOSE, false));

   public static final RegistryObject<Block> METAL_STAIRS = registerBlock("metal_stairs",
   	() -> new StairBlock(Blocks.OAK_STAIRS::defaultBlockState, BlockBehaviour.Properties.of()
		   .strength(4f).requiresCorrectToolForDrops().dynamicShape().noOcclusion().sound(SoundType.COPPER)));
   public static final RegistryObject<Block> METAL_FENCING = registerBlock("metal_fencing",
   		() -> new IronBarsBlock(BlockBehaviour.Properties.of()
		   .strength(3f).requiresCorrectToolForDrops().noOcclusion()));
   public static final RegistryObject<Block> WOODEN_FENCING = registerBlock("wooden_fencing",
   		() -> new IronBarsBlock(BlockBehaviour.Properties.of()
		   .strength(.75f).noOcclusion().sound(SoundType.WOOD)));
   public static final RegistryObject<Block> BARBED_WIRE = registerBlock("barbed_wire",
   		() -> new BarbedWireBlock(BlockBehaviour.Properties.of()
		   .strength(3f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.CHAIN)));

   public static final RegistryObject<Block> SUPPORT_BEAM = registerBlock("support_beam",
   		() -> new SupportBeamBlock(BlockBehaviour.Properties.of()
		   .strength(3f).noOcclusion().sound(SoundType.COPPER)));
   public static final RegistryObject<Block> SAND_BAG = registerBlock("sand_bag",
   		() -> new SandBagBlock(BlockBehaviour.Properties.of()
		   .strength(0.8f).sound(SoundType.WOOL).noOcclusion()));
   
   public static final RegistryObject<Block> DRYWALL = registerBlock("drywall",
   		() -> new Block(BlockBehaviour.Properties.of()
		   .strength(0.25f).sound(SoundType.MOSS).noOcclusion()));
   public static final RegistryObject<Block> REINFORCED_BRICKS = registerBlock("reinforced_bricks",
		() -> new Block(BlockBehaviour.Properties.of()
			.strength(0.3f, 6.0f).sound(SoundType.STONE).noOcclusion().requiresCorrectToolForDrops()));
   public static final RegistryObject<Block> THICK_JUNGLE_PLANKS = registerBlock("thick_jungle_planks",
		() -> new Block(BlockBehaviour.Properties.of()
			.strength(0.2f, 3.0f).sound(SoundType.WOOD).noOcclusion()));
   
   public static final RegistryObject<Block> INTEL_COMPUTER = registerBlock("intel_computer",
   		() -> new IntelComputerBlock(BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
		   .strength(0.8f).sound(SoundType.METAL).noOcclusion()));
   public static final RegistryObject<Block> CENTRIFUGE = registerBlock("centrifuge",
   		() -> new CentrifugeBlock(BlockBehaviour.Properties.of().requiresCorrectToolForDrops()
		   .strength(0.8f).sound(SoundType.METAL).noOcclusion()));
   public static final RegistryObject<Block> ARSENAL = registerBlock("arsenal",
		   () -> new ArsenalBlock(BlockBehaviour.Properties.of().strength(0.8f).sound(SoundType.METAL).noOcclusion()));

	public static List<Item> METAL_PANEL_ITEMS() {
		return List.of(
			METAL_PANEL.get().asItem(),
	    	GREEN_METAL_PANEL.get().asItem(),
	    	RED_METAL_PANEL.get().asItem(),
	    	BLUE_METAL_PANEL.get().asItem(),
	    	LIGHT_BLUE_METAL_PANEL.get().asItem(),
	    	LIME_METAL_PANEL.get().asItem(),
	    	CYAN_METAL_PANEL.get().asItem(),
	    	PURPLE_METAL_PANEL.get().asItem(),
	    	MAGENTA_METAL_PANEL.get().asItem(),
	    	PINK_METAL_PANEL.get().asItem(),
	    	ORANGE_METAL_PANEL.get().asItem(),
	    	BLACK_METAL_PANEL.get().asItem(),
	    	BROWN_METAL_PANEL.get().asItem(),
	    	WHITE_METAL_PANEL.get().asItem(),
	    	YELLOW_METAL_PANEL.get().asItem(),
	    	GRAY_METAL_PANEL.get().asItem()
		);
	}
	public static List<Block> METAL_PANEL_BLOCKS() {
		return List.of(
			METAL_PANEL.get(),
	    	GREEN_METAL_PANEL.get(),
	    	RED_METAL_PANEL.get(),
	    	BLUE_METAL_PANEL.get(),
	    	LIGHT_BLUE_METAL_PANEL.get(),
	    	LIME_METAL_PANEL.get(),
	    	CYAN_METAL_PANEL.get(),
	    	PURPLE_METAL_PANEL.get(),
	    	MAGENTA_METAL_PANEL.get(),
	    	PINK_METAL_PANEL.get(),
	    	ORANGE_METAL_PANEL.get(),
	    	BLACK_METAL_PANEL.get(),
	    	BROWN_METAL_PANEL.get(),
	    	WHITE_METAL_PANEL.get(),
	    	YELLOW_METAL_PANEL.get(),
	    	GRAY_METAL_PANEL.get()
		);
	}
	public static List<Item> REINFORCED_METAL_PANEL_ITEMS() {
		return List.of(
			REINFORCED_METAL_PANEL.get().asItem(),
	    	GREEN_REINFORCED_METAL_PANEL.get().asItem(),
	    	RED_REINFORCED_METAL_PANEL.get().asItem(),
	    	BLUE_REINFORCED_METAL_PANEL.get().asItem(),
	    	LIGHT_BLUE_REINFORCED_METAL_PANEL.get().asItem(),
	    	LIME_REINFORCED_METAL_PANEL.get().asItem(),
	    	CYAN_REINFORCED_METAL_PANEL.get().asItem(),
	    	PURPLE_REINFORCED_METAL_PANEL.get().asItem(),
	    	MAGENTA_REINFORCED_METAL_PANEL.get().asItem(),
	    	PINK_REINFORCED_METAL_PANEL.get().asItem(),
	    	ORANGE_REINFORCED_METAL_PANEL.get().asItem(),
	    	BLACK_REINFORCED_METAL_PANEL.get().asItem(),
	    	BROWN_REINFORCED_METAL_PANEL.get().asItem(),
	    	WHITE_REINFORCED_METAL_PANEL.get().asItem(),
	    	YELLOW_REINFORCED_METAL_PANEL.get().asItem(),
	    	GRAY_REINFORCED_METAL_PANEL.get().asItem()
		);
	}
	public static List<Block> REINFORCED_METAL_PANEL_BLOCKS() {
		return List.of(
			REINFORCED_METAL_PANEL.get(),
	    	GREEN_REINFORCED_METAL_PANEL.get(),
	    	RED_REINFORCED_METAL_PANEL.get(),
	    	BLUE_REINFORCED_METAL_PANEL.get(),
	    	LIGHT_BLUE_REINFORCED_METAL_PANEL.get(),
	    	LIME_REINFORCED_METAL_PANEL.get(),
	    	CYAN_REINFORCED_METAL_PANEL.get(),
	    	PURPLE_REINFORCED_METAL_PANEL.get(),
	    	MAGENTA_REINFORCED_METAL_PANEL.get(),
	    	PINK_REINFORCED_METAL_PANEL.get(),
	    	ORANGE_REINFORCED_METAL_PANEL.get(),
	    	BLACK_REINFORCED_METAL_PANEL.get(),
	    	BROWN_REINFORCED_METAL_PANEL.get(),
	    	WHITE_REINFORCED_METAL_PANEL.get(),
	    	YELLOW_REINFORCED_METAL_PANEL.get(),
	    	GRAY_REINFORCED_METAL_PANEL.get()
		);
	}
	public static List<Item> METAL_DOOR_ITEMS() {
		return List.of(
			METAL_DOOR.get().asItem(),
	    	GREEN_METAL_DOOR.get().asItem(),
	    	RED_METAL_DOOR.get().asItem(),
	    	BLUE_METAL_DOOR.get().asItem(),
	    	LIGHT_BLUE_METAL_DOOR.get().asItem(),
	    	LIME_METAL_DOOR.get().asItem(),
	    	CYAN_METAL_DOOR.get().asItem(),
	    	PURPLE_METAL_DOOR.get().asItem(),
	    	MAGENTA_METAL_DOOR.get().asItem(),
	    	PINK_METAL_DOOR.get().asItem(),
	    	ORANGE_METAL_DOOR.get().asItem(),
	    	BLACK_METAL_DOOR.get().asItem(),
	    	BROWN_METAL_DOOR.get().asItem(),
	    	WHITE_METAL_DOOR.get().asItem(),
	    	YELLOW_METAL_DOOR.get().asItem(),
	    	GRAY_METAL_DOOR.get().asItem()
		);
	}
	public static List<Block> METAL_DOOR_BLOCKS() {
		return List.of(
			METAL_DOOR.get(),
	    	GREEN_METAL_DOOR.get(),
	    	RED_METAL_DOOR.get(),
	    	BLUE_METAL_DOOR.get(),
	    	LIGHT_BLUE_METAL_DOOR.get(),
	    	LIME_METAL_DOOR.get(),
	    	CYAN_METAL_DOOR.get(),
	    	PURPLE_METAL_DOOR.get(),
	    	MAGENTA_METAL_DOOR.get(),
	    	PINK_METAL_DOOR.get(),
	    	ORANGE_METAL_DOOR.get(),
	    	BLACK_METAL_DOOR.get(),
	    	BROWN_METAL_DOOR.get(),
	    	WHITE_METAL_DOOR.get(),
	    	YELLOW_METAL_DOOR.get(),
	    	GRAY_METAL_DOOR.get()
		);
	}
	public static List<Item> METAL_SHELF_ITEMS() {
		return List.of(
			METAL_SHELF.get().asItem(),
	    	GREEN_METAL_SHELF.get().asItem(),
	    	RED_METAL_SHELF.get().asItem(),
	    	BLUE_METAL_SHELF.get().asItem(),
	    	LIGHT_BLUE_METAL_SHELF.get().asItem(),
	    	LIME_METAL_SHELF.get().asItem(),
	    	CYAN_METAL_SHELF.get().asItem(),
	    	PURPLE_METAL_SHELF.get().asItem(),
	    	MAGENTA_METAL_SHELF.get().asItem(),
	    	PINK_METAL_SHELF.get().asItem(),
	    	ORANGE_METAL_SHELF.get().asItem(),
	    	BLACK_METAL_SHELF.get().asItem(),
	    	BROWN_METAL_SHELF.get().asItem(),
	    	WHITE_METAL_SHELF.get().asItem(),
	    	YELLOW_METAL_SHELF.get().asItem(),
	    	GRAY_METAL_SHELF.get().asItem()
		);
	}
	public static List<Block> METAL_SHELF_BLOCKS() {
		return List.of(
			LIGHT_GRAY_METAL_SHELF.get(),
	    	GREEN_METAL_SHELF.get(),
	    	RED_METAL_SHELF.get(),
	    	BLUE_METAL_SHELF.get(),
	    	LIGHT_BLUE_METAL_SHELF.get(),
	    	LIME_METAL_SHELF.get(),
	    	CYAN_METAL_SHELF.get(),
	    	PURPLE_METAL_SHELF.get(),
	    	MAGENTA_METAL_SHELF.get(),
	    	PINK_METAL_SHELF.get(),
	    	ORANGE_METAL_SHELF.get(),
	    	BLACK_METAL_SHELF.get(),
	    	BROWN_METAL_SHELF.get(),
	    	WHITE_METAL_SHELF.get(),
	    	YELLOW_METAL_SHELF.get(),
	    	GRAY_METAL_SHELF.get()
		);
	}
	public static List<Item> DYES() {
		 return List.of(
			Items.LIGHT_GRAY_DYE,
	    	Items.GREEN_DYE,
	    	Items.RED_DYE,
	    	Items.BLUE_DYE,
	    	Items.LIGHT_BLUE_DYE,
	    	Items.LIME_DYE,
	    	Items.CYAN_DYE,
	    	Items.PURPLE_DYE,
	    	Items.MAGENTA_DYE,
	    	Items.PINK_DYE,
	    	Items.ORANGE_DYE,
	    	Items.BLACK_DYE,
	    	Items.BROWN_DYE,
	    	Items.WHITE_DYE,
	    	Items.YELLOW_DYE,
	    	Items.GRAY_DYE
		);
	}
    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, 	() -> new BlockItem(block.get(), new Item.Properties()));
 	}

    public static void register(IEventBus eventbus) {
        BLOCKS.register(eventbus);
    }
}