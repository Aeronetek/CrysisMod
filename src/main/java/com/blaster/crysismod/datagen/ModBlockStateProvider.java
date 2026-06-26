package com.blaster.crysismod.datagen;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.custom.BuriedMysteriousFossilBlock;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CrysisMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
    	try {		
			
			this.rotatedPillar(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK, parent(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get(), new ResourceLocation("block/cube_column"))
					.texture("end", new ResourceLocation(CrysisMod.MODID, "block/mysterious_fossil_block_top"))
					.texture("side", new ResourceLocation(CrysisMod.MODID, "block/mysterious_fossil_block_side"))
					);
			
			this.rotatingBlock(ModBlocks.MYSTERIOUS_FOSSIL.get(), file(ModBlocks.MYSTERIOUS_FOSSIL));

			this.burriedMysteriousFossil(ModBlocks.BURIED_MYSTERIOUS_FOSSIL);

    	} catch (Exception exception) {
    		exception.printStackTrace();
    	}
    }

	void forAllStates(Block block, Function<BlockState, Void> function) {
        for (BlockState fullState : block.getStateDefinition().getPossibleStates()) {
			function.apply(fullState);
		}
	}

	private void burriedMysteriousFossil(RegistryObject<BuriedMysteriousFossilBlock> block) {
		ModelFile parent = this.file(ModBlocks.MYSTERIOUS_FOSSIL);
		itemModels().getBuilder(key(block.get()).getPath()).parent(parent);

		MultiPartBlockStateBuilder builder = this.getMultipartBuilder(block.get());

		BuriedMysteriousFossilBlock.FACING.getPossibleValues().forEach((Direction direction) -> {
			int rotationDegreesX = -1;
			int rotationDegreesY = -1;
			switch (direction) {
				case UP -> { rotationDegreesX = 270; rotationDegreesY = 0; }
				case DOWN ->{  rotationDegreesX = 90; rotationDegreesY = 0; }
				case NORTH -> { rotationDegreesX = 0; rotationDegreesY = 0; }
				case SOUTH -> { rotationDegreesX = 0; rotationDegreesY = 180; }
				case EAST -> { rotationDegreesX = 0; rotationDegreesY = 90; }
				case WEST -> { rotationDegreesX = 0; rotationDegreesY = 270; }
			}
			synchronized (builder) {
				builder.part()
					.modelFile(parent)
					.rotationX(rotationDegreesX)
					.rotationY(rotationDegreesY)
					.addModel()
					.condition(BuriedMysteriousFossilBlock.FACING, direction)
					.end();
			}
		});

		BuriedMysteriousFossilBlock.BURIED.getPossibleValues().forEach((Integer burried)-> {
			if (burried > 0) {
				ModelFile child = itemModels().getExistingFile(
						new ResourceLocation(CrysisMod.MODID, "block/rubble_" + burried)
				);
				synchronized (builder) {
					builder.part()
						.modelFile(child)
						.addModel()
						.condition(BuriedMysteriousFossilBlock.BURIED, burried)
						.end();
				}
			};
		});
	}

	private ResourceLocation key(Block block) {
        return ForgeRegistries.BLOCKS.getKey(block);
    }
    private String name(Block block) {
        return key(block).getPath();
    }
    
    public <T extends Block> ModelFile file(RegistryObject<T> block) {
    	return new ModelFile.UncheckedModelFile(CrysisMod.MODID + ":block/" + 
    		ForgeRegistries.BLOCKS.getKey(block.get()).getPath()
    	);
    }
    public ModelFile file(String name) {
    	return new ModelFile.UncheckedModelFile(CrysisMod.MODID + ":block/" + name);    	
    }
    public ModelFile file(ResourceLocation location) {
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

	 public <T extends Block> void rotatedPillar(RegistryObject<T> block, ModelFile file) {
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
}
