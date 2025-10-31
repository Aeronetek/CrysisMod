package com.blaster.crysismod.datagen;

import java.util.List;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.custom.IntelComputerBlock;
import com.blaster.crysismod.block.custom.MetalPanelBlock;
import com.blaster.crysismod.block.custom.SandBagBlock;

import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.MultiPartBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CrysisMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
    	try {
	    	cubeBlockStateAndModel(ModBlocks.METAL_BLOCK);
	    	cubeBlockStateAndModel(ModBlocks.THICK_JUNGLE_PLANKS);
	    	cubeBlockStateAndModel(ModBlocks.DEPLETED_URANIUM_BLOCK);    	
	    	cubeBlockStateAndModel(ModBlocks.RAW_URANIUM_BLOCK);    	
	    	cubeBlockStateAndModel(ModBlocks.URANIUM_ORE);    	
	    	cubeBlockStateAndModel(ModBlocks.DEEPSLATE_URANIUM_ORE);    	
	    	cubeBlockStateAndModel(ModBlocks.TIN_ORE);
	    	cubeBlockStateAndModel(ModBlocks.DEEPSLATE_TIN_ORE);
	    	cubeBlockStateAndModel(ModBlocks.DRYWALL);
	    	
	    	cubeColumnBlockStateAndModel(ModBlocks.ENRICHED_URANIUM_BLOCK);    
	    	cubeBlockStateAndModel(ModBlocks.REINFORCED_BRICKS);
	
	    	metalPanelStuff(ModBlocks.METAL_PANEL, parent(ModBlocks.METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.GREEN_METAL_PANEL, parent(ModBlocks.GREEN_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.RED_METAL_PANEL, parent(ModBlocks.RED_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.BLUE_METAL_PANEL, parent(ModBlocks.BLUE_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.LIGHT_BLUE_METAL_PANEL, parent(ModBlocks.LIGHT_BLUE_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.LIME_METAL_PANEL, parent(ModBlocks.LIME_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.CYAN_METAL_PANEL, parent(ModBlocks.CYAN_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.PURPLE_METAL_PANEL, parent(ModBlocks.PURPLE_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.MAGENTA_METAL_PANEL, parent(ModBlocks.MAGENTA_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.PINK_METAL_PANEL, parent(ModBlocks.PINK_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.ORANGE_METAL_PANEL, parent(ModBlocks.ORANGE_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.BLACK_METAL_PANEL, parent(ModBlocks.BLACK_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.BROWN_METAL_PANEL, parent(ModBlocks.BROWN_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.WHITE_METAL_PANEL, parent(ModBlocks.WHITE_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.YELLOW_METAL_PANEL, parent(ModBlocks.YELLOW_METAL_PANEL, "template_metal_panel"));
	    	metalPanelStuff(ModBlocks.GRAY_METAL_PANEL, parent(ModBlocks.GRAY_METAL_PANEL, "template_metal_panel"));
	
	    	metalPanelStuff(ModBlocks.REINFORCED_METAL_PANEL, parent(ModBlocks.REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.GREEN_REINFORCED_METAL_PANEL, parent(ModBlocks.GREEN_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.RED_REINFORCED_METAL_PANEL, parent(ModBlocks.RED_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.BLUE_REINFORCED_METAL_PANEL, parent(ModBlocks.BLUE_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.LIGHT_BLUE_REINFORCED_METAL_PANEL, parent(ModBlocks.LIGHT_BLUE_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.LIME_REINFORCED_METAL_PANEL, parent(ModBlocks.LIME_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.CYAN_REINFORCED_METAL_PANEL, parent(ModBlocks.CYAN_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.PURPLE_REINFORCED_METAL_PANEL, parent(ModBlocks.PURPLE_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.MAGENTA_REINFORCED_METAL_PANEL, parent(ModBlocks.MAGENTA_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.PINK_REINFORCED_METAL_PANEL, parent(ModBlocks.PINK_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.ORANGE_REINFORCED_METAL_PANEL, parent(ModBlocks.ORANGE_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.BLACK_REINFORCED_METAL_PANEL, parent(ModBlocks.BLACK_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.BROWN_REINFORCED_METAL_PANEL, parent(ModBlocks.BROWN_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.WHITE_REINFORCED_METAL_PANEL, parent(ModBlocks.WHITE_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.YELLOW_REINFORCED_METAL_PANEL, parent(ModBlocks.YELLOW_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	    	metalPanelStuff(ModBlocks.GRAY_REINFORCED_METAL_PANEL, parent(ModBlocks.GRAY_REINFORCED_METAL_PANEL, "template_reinforced_metal_panel"));
	
	    	metalPanelStuff(ModBlocks.TIN_PANEL, get(ModBlocks.TIN_PANEL));
	    	metalPanelStuff(ModBlocks.RUSTY_TIN_PANEL, get(ModBlocks.RUSTY_TIN_PANEL));
	    	{
				ResourceLocation woodenFenceTexture = new ResourceLocation(CrysisMod.MODID, "block/wooden_fencing");
				paneBlockItem((IronBarsBlock) ModBlocks.WOODEN_FENCING.get(), woodenFenceTexture, woodenFenceTexture);
	    	}
	    	{
				ResourceLocation metalFenceTexture = new ResourceLocation(CrysisMod.MODID, "block/metal_fencing");
				paneBlockItemWithRenderType((IronBarsBlock) ModBlocks.METAL_FENCING.get(), metalFenceTexture, metalFenceTexture, "translucent");
	    	}		
			simpleBlockWithItem(ModBlocks.SUPPORT_BEAM.get(), get(ModBlocks.SUPPORT_BEAM));
			simpleBlockWithItem(ModBlocks.CENTRIFUGE.get(), get(ModBlocks.CENTRIFUGE));
			simpleBlockWithItem(ModBlocks.CRATE.get(), get(ModBlocks.CRATE));
			simpleBlockWithItem(ModBlocks.BUSH.get(), get(ModBlocks.BUSH));
			
			stairsBlockItem(ModBlocks.METAL_STAIRS, get(ModBlocks.METAL_STAIRS), get("metal_stairs_inner"), get("metal_stairs_outer"));
			
			rotatedPillar(ModBlocks.BARBED_WIRE, parent(ModBlocks.BARBED_WIRE, new ResourceLocation("block/cube_column"))
					.renderType("translucent")
					.texture("end", new ResourceLocation(CrysisMod.MODID, "block/barbed_wire_top"))
					.texture("side", new ResourceLocation(CrysisMod.MODID, "block/barbed_wire_side"))
			);
			
			rotatedPillar(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK, parent(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK, new ResourceLocation("block/cube_column"))
					.texture("end", new ResourceLocation(CrysisMod.MODID, "block/mysterious_fossil_block_top"))
					.texture("side", new ResourceLocation(CrysisMod.MODID, "block/mysterious_fossil_block_side"))
					);
			
			rotatingBlock(ModBlocks.MYSTERIOUS_FOSSIL, get(ModBlocks.MYSTERIOUS_FOSSIL));
			
			rotatingBlock(ModBlocks.METAL_SHELF, get(ModBlocks.METAL_SHELF));
			
			List<Block> shelves = ModBlocks.METAL_SHELF_BLOCKS();
			for (Block block : shelves)
				rotatingBlock(block, parent(block, "template_metal_shelf"));

			rotatingBlock(ModBlocks.WEAPON_CONTAINER, parent(ModBlocks.GREEN_METAL_SHELF, "template_metal_shelf"));
	
			rotatingBlock(ModBlocks.METAL_LADDER, get(ModBlocks.METAL_LADDER));
			
			metalDoors();

			intelComputerBlock(ModBlocks.INTEL_COMPUTER, get(ModBlocks.INTEL_COMPUTER), get("intel_computer_downloading_1"), get("intel_computer_downloading_2"));
			
			sandBagBlock(ModBlocks.SAND_BAG,
				get("sand_bag"),
				get("sand_bags_2"),
				get("sand_bags_3"),
				get("sand_bags_4"),
				get("sand_bags_5")
			);
			
    	} catch (Exception exception) {
    		exception.printStackTrace();
    	}
    }

	private void metalDoors() {
		for (Block block : ModBlocks.METAL_DOOR_BLOCKS()) {
			tintableDoorBlockItem(block, 
				new ResourceLocation(CrysisMod.MODID, "block/template_metal_door_bottom"),
				new ResourceLocation(CrysisMod.MODID, "block/template_metal_door_top"),
				new ResourceLocation(CrysisMod.MODID, "item/metal_door")
			);
		}
	}

	private ResourceLocation key(Block block) {
        return ForgeRegistries.BLOCKS.getKey(block);
    }
    private String name(Block block) {
        return key(block).getPath();
    }
    
    public ModelFile get(RegistryObject<Block> block) {
    	return new ModelFile.UncheckedModelFile(CrysisMod.MODID + ":block/" + 
    		ForgeRegistries.BLOCKS.getKey(block.get()).getPath()
    	);
    }
    public ModelFile get(String name) {
    	return new ModelFile.UncheckedModelFile(CrysisMod.MODID + ":block/" + name);    	
    }
    public ModelFile get(ResourceLocation location) {
    	return new ModelFile.UncheckedModelFile(location);
    }
    public BlockModelBuilder parent(RegistryObject<Block> block, ResourceLocation parentLocation) {
    	return parent(block.get(), parentLocation);
    }
    public BlockModelBuilder parent(RegistryObject<Block> block, String parentName) {
    	return parent(block.get(), parentName);
    }
    public BlockModelBuilder parent(Block block, ResourceLocation parentLocation) {
    	return this.models().withExistingParent(name(block), parentLocation);
    }
    public BlockModelBuilder parent(Block block, String parentName) {
    	return this.models().withExistingParent(name(block), new ResourceLocation(CrysisMod.MODID, "block/" + parentName));
    }

    protected void cubeBlockStateAndModel(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
    protected void cubeBlockStateAndModel(RegistryObject<Block> blockRegistryObject, String textureName) {
    	simpleBlockWithItem(blockRegistryObject.get(), models().cubeAll(name(blockRegistryObject.get()), new ResourceLocation(CrysisMod.MODID, "block/" + textureName)));
    }
    protected void cubeColumnBlockStateAndModel(RegistryObject<Block> blockRegistryObject) {
    	String name = name(blockRegistryObject.get());
    	simpleBlockWithItem(blockRegistryObject.get(), models().cubeColumn(name, new ResourceLocation(CrysisMod.MODID, "block/" + name + "_side"), new ResourceLocation(CrysisMod.MODID, "block/" + name + "_top")));
    }
    protected void cubeColumnBlockStateAndModel(RegistryObject<Block> blockRegistryObject, String sideTextureName, String topTextureName) {
    	simpleBlockWithItem(blockRegistryObject.get(), models().cubeColumn(name(blockRegistryObject.get()), new ResourceLocation(CrysisMod.MODID, "block/" + sideTextureName), new ResourceLocation(CrysisMod.MODID, "block/" + topTextureName)));
    }

	public void tintableDoorBlockItem(Block block, ResourceLocation bottomTexture, ResourceLocation topTexture, ResourceLocation itemTexture){
		{
	        ModelFile bottomLeft = getTemplateDoorModel(block, "bottom_left", bottomTexture, topTexture);
	        ModelFile bottomLeftOpen = getTemplateDoorModel(block, "bottom_left_open", bottomTexture, topTexture);
	        ModelFile bottomRight = getTemplateDoorModel(block, "bottom_right", bottomTexture, topTexture);
	        ModelFile bottomRightOpen = getTemplateDoorModel(block, "bottom_right_open", bottomTexture, topTexture);
	        ModelFile topLeft = getTemplateDoorModel(block, "top_left", bottomTexture, topTexture);
	        ModelFile topLeftOpen = getTemplateDoorModel(block, "top_left_open", bottomTexture, topTexture);
	        ModelFile topRight = getTemplateDoorModel(block, "top_right", bottomTexture, topTexture);
	        ModelFile topRightOpen = getTemplateDoorModel(block, "top_right_open", bottomTexture, topTexture);
	        
	        doorBlock((DoorBlock) block, bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen);
		}
		itemModels().getBuilder(key(block).getPath())
			.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("item/generated")))
			.texture("layer0", itemTexture);
	}
	public void doorBlockItem(RegistryObject<Block> block, ResourceLocation bottomTexture, ResourceLocation topTexture, ResourceLocation itemTexture){
		    
	    doorBlock((DoorBlock) block.get(), bottomTexture, topTexture);
		
		itemModels().getBuilder(key(block.get()).getPath())
			.parent(new ModelFile.UncheckedModelFile(new ResourceLocation("item/generated")))
			.texture("layer0", itemTexture);

	}
	private ModelFile getTemplateDoorModel(Block block, String suffix, ResourceLocation bottomTexture, ResourceLocation topTexture) {
		String baseName = key(block).toString();
		String doorTemplates = "block/templates/door/";
		return models().withExistingParent(baseName + '_' + suffix, new ResourceLocation(CrysisMod.MODID, doorTemplates + "door_" + suffix))
	        .texture("bottom", bottomTexture)
	        .texture("top", topTexture)
	        .renderType(new ResourceLocation("cutout"));
	}
    public void stairsBlockItem(RegistryObject<Block> block, ModelFile stairs, ModelFile stairsInner, ModelFile stairsOuter) {
		itemModels().getBuilder(key(block.get()).getPath()).parent(stairs);
    	stairsBlock((StairBlock) block.get(), stairs, stairsInner, stairsOuter);
	}
    public void paneBlockItem(IronBarsBlock block, ResourceLocation pane, ResourceLocation edge) {
		itemModels().getBuilder(key(block).getPath())
			.parent(get(new ResourceLocation("minecraft:item/generated")))
			.texture("layer0", pane);
        paneBlock(block, pane, edge);
    }
    public void paneBlockItemWithRenderType(IronBarsBlock block, ResourceLocation pane, ResourceLocation edge, String renderType) {
		itemModels().getBuilder(key(block).getPath())
			.parent(get(new ResourceLocation("minecraft:item/generated")))
			.texture("layer0", pane)
			.renderType(renderType);
        paneBlockWithRenderType(block, pane, edge, renderType);
    }

	 public void rotatedPillar(RegistryObject<Block> block, ModelFile file) {
			itemModels().getBuilder(key(block.get()).getPath()).parent(file);

	    	getVariantBuilder(block.get()).forAllStates((state) -> {
	    		int rotationX = 0;
	    		int rotationY = 0;
	    		switch(state.getValue(BlockStateProperties.AXIS)){
	    		case X -> { rotationX = 90; rotationX = 90; }
	    		case Y -> {  }
	    		case Z -> { rotationX = 90; }	    		
	    		}
	    		
	    		ConfiguredModel model = new ConfiguredModel(file, rotationX, rotationY, false);

	    		return new ConfiguredModel[] {
	    			model
	    		};
	    	});
		}
	
	protected void rotatingBlock(RegistryObject<Block> block, ModelFile file) {
		rotatingBlock(block.get(), file);
	}
    protected void rotatingBlock(Block block, ModelFile file) {
		itemModels().getBuilder(key(block).getPath()).parent(file);

    	getVariantBuilder(block).forAllStates((state) -> {
        	int rotationDegreesX = 0;
        	int rotationDegreesY = 0;
        	DirectionProperty facing = null;
        	
        	if (state.hasProperty(BlockStateProperties.FACING)) 
        		facing = BlockStateProperties.FACING;
        	else if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) 
        		facing = BlockStateProperties.HORIZONTAL_FACING;
        	else if (state.hasProperty(BlockStateProperties.FACING_HOPPER)) 
        		facing = BlockStateProperties.HORIZONTAL_FACING;
        	
        	if (facing != null)
	        	switch (state.getValue(facing)) {
		    		case UP -> { rotationDegreesX = 270; rotationDegreesY = 0; }
		    		case DOWN ->{  rotationDegreesX = 90; rotationDegreesY = 0; }
		    		case NORTH -> { rotationDegreesX = 0; rotationDegreesY = 0; }
		    		case SOUTH -> { rotationDegreesX = 0; rotationDegreesY = 180; }
		    		case EAST -> { rotationDegreesX = 0; rotationDegreesY = 90; }
		    		case WEST -> { rotationDegreesX = 0; rotationDegreesY = 270; }
	    		}
        	ConfiguredModel model = new ConfiguredModel(file, rotationDegreesX, rotationDegreesY, false);
    		return new ConfiguredModel[] {
    				model
    		};
    	});
	}

	protected void metalPanelStuff(RegistryObject<Block> blockRegistryObject, ModelFile file) {
		MultiPartBlockStateBuilder builder = getMultipartBuilder(blockRegistryObject.get());
		itemModels().getBuilder(key(blockRegistryObject.get()).getPath()).parent(file);
		
		builder.part().modelFile(file).rotationY(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.WEST)
			.end();
		builder.part().modelFile(file).addModel()
			.condition(MetalPanelBlock.FACING, Direction.WEST)
			.condition(MetalPanelBlock.HAS_NORTH_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(180).addModel()
			.condition(MetalPanelBlock.FACING, Direction.WEST)
			.condition(MetalPanelBlock.HAS_SOUTH_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.WEST)
			.condition(MetalPanelBlock.HAS_UP_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.WEST)
			.condition(MetalPanelBlock.HAS_DOWN_PANEL, true)
			.end();
		
		builder.part().modelFile(file).rotationY(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.EAST)
			.end();
		builder.part().modelFile(file).addModel()
			.condition(MetalPanelBlock.FACING, Direction.EAST)
			.condition(MetalPanelBlock.HAS_NORTH_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(180).addModel()
			.condition(MetalPanelBlock.FACING, Direction.EAST)
			.condition(MetalPanelBlock.HAS_SOUTH_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.EAST)
			.condition(MetalPanelBlock.HAS_UP_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.EAST)
			.condition(MetalPanelBlock.HAS_DOWN_PANEL, true)
			.end();

		builder.part().modelFile(file).addModel()
			.condition(MetalPanelBlock.FACING, Direction.NORTH)
			.end();
		builder.part().modelFile(file).rotationY(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.NORTH)
			.condition(MetalPanelBlock.HAS_WEST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.NORTH)
			.condition(MetalPanelBlock.HAS_EAST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.NORTH)
			.condition(MetalPanelBlock.HAS_UP_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.NORTH)
			.condition(MetalPanelBlock.HAS_DOWN_PANEL, true)
			.end();
		
		builder.part().modelFile(file).rotationY(180).addModel()
			.condition(MetalPanelBlock.FACING, Direction.SOUTH)
			.end();
		builder.part().modelFile(file).rotationY(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.SOUTH)
			.condition(MetalPanelBlock.HAS_EAST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.SOUTH)
			.condition(MetalPanelBlock.HAS_WEST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.SOUTH)
			.condition(MetalPanelBlock.HAS_UP_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationX(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.SOUTH)
			.condition(MetalPanelBlock.HAS_DOWN_PANEL, true)
			.end();
		
		builder.part().modelFile(file).rotationX(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.UP)
			.end();
		builder.part().modelFile(file).rotationY(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.UP)
			.condition(MetalPanelBlock.HAS_WEST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.UP)
			.condition(MetalPanelBlock.HAS_EAST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(180).addModel()
			.condition(MetalPanelBlock.FACING, Direction.UP)
			.condition(MetalPanelBlock.HAS_SOUTH_PANEL, true)
			.end();
		builder.part().modelFile(file).addModel()
			.condition(MetalPanelBlock.FACING, Direction.UP)
			.condition(MetalPanelBlock.HAS_NORTH_PANEL, true)
			.end();

		builder.part().modelFile(file).rotationX(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.DOWN)
			.end();
		builder.part().modelFile(file).rotationY(270).addModel()
			.condition(MetalPanelBlock.FACING, Direction.DOWN)			
			.condition(MetalPanelBlock.HAS_WEST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(90).addModel()
			.condition(MetalPanelBlock.FACING, Direction.DOWN)			
			.condition(MetalPanelBlock.HAS_EAST_PANEL, true)
			.end();
		builder.part().modelFile(file).rotationY(180).addModel()
			.condition(MetalPanelBlock.FACING, Direction.DOWN)			
			.condition(MetalPanelBlock.HAS_SOUTH_PANEL, true)
			.end();
		builder.part().modelFile(file).addModel()
			.condition(MetalPanelBlock.FACING, Direction.DOWN)
			.condition(MetalPanelBlock.HAS_NORTH_PANEL, true)
			.end();		
	}
	private void intelComputerBlock(RegistryObject<Block> block, ModelFile file, ModelFile downloading1, ModelFile downloading2) {
		itemModels().getBuilder(key(block.get()).getPath()).parent(file);

    	getVariantBuilder(block.get()).forAllStates((state) -> {
    		int rotationDegreesY = 0;
        	switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
	    		case UP -> { rotationDegreesY = 0; }
	    		case DOWN ->{ rotationDegreesY = 0; }
	    		case NORTH -> { rotationDegreesY = 0; }
	    		case SOUTH -> { rotationDegreesY = 180; }
	    		case EAST -> { rotationDegreesY = 90; }
	    		case WEST -> { rotationDegreesY = 270; }
    		}
    		
    		ConfiguredModel model;
    		if (state.getValue(IntelComputerBlock.DOWNLOADING)) {
    			if (state.getValue(IntelComputerBlock.DOWNLOAD_DISPLAY_INDEX) == 1) 
    				model = new ConfiguredModel(downloading1, 0, rotationDegreesY, false);
    			else 
    				model = new ConfiguredModel(downloading2, 0, rotationDegreesY, false);
    		} else {
    			model = new ConfiguredModel(file, 0, rotationDegreesY, false);
    		}
    		return new ConfiguredModel[] {
    			model
    		};
    	});		
	}
	
	  private void sandBagBlock(RegistryObject<Block> block, ModelFile oneBag, ModelFile twoBags, ModelFile threeBags, ModelFile fourBags, ModelFile fiveBags) {
		  
			itemModels().getBuilder(key(block.get()).getPath()).parent(oneBag);

	    	getVariantBuilder(block.get()).forAllStates((state) -> {
	    		
	    		ModelFile file;
	    		int rotationY = 0;
	    		
	    		
	    		switch (state.getValue(SandBagBlock.BAGS)) {
		    		case 1 -> file = oneBag;
		    		case 2 -> file = twoBags;
		    		case 3 -> file = threeBags;
		    		case 4 -> file = fourBags;
		    		case 5 -> file = fiveBags;
		    		default -> file = oneBag;
	    		}
	    		
	    		switch (state.getValue(SandBagBlock.FACING)) {
		    		case WEST -> { rotationY = 90; }
		    		case EAST -> { rotationY = 270; }
		    		case NORTH -> { rotationY = 0; }
		    		case SOUTH -> { rotationY = 180; }
					default -> {}
				}
	    		
	    		return new ConfiguredModel[] {
	        		new ConfiguredModel(file, 0, rotationY, false)
	        	};
	    	});
	}

}
