package com.blaster.crysismod.datagen;

import java.util.concurrent.CompletableFuture;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModBlockTagGenerator  extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CrysisMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                	ModBlocks.MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get(),

                	ModBlocks.TIN_PANEL.get(),
                	ModBlocks.RUSTY_TIN_PANEL.get(),

                	ModBlocks.METAL_DOOR.get(),
                	ModBlocks.GREEN_METAL_DOOR.get(),
                	
					ModBlocks.METAL_LADDER.get(),
					ModBlocks.METAL_BLOCK.get(),
					
					ModBlocks.METAL_SHELF.get(),
					ModBlocks.GREEN_METAL_SHELF.get(),
					ModBlocks.WEAPON_CONTAINER.get(),
					
					ModBlocks.METAL_STAIRS.get(),
					ModBlocks.METAL_FENCING.get(),
					ModBlocks.BARBED_WIRE.get(),

					ModBlocks.RAW_URANIUM_BLOCK.get(),
					ModBlocks.DEPLETED_URANIUM_BLOCK.get(),
					ModBlocks.URANIUM_ORE.get(),
					ModBlocks.DEEPSLATE_URANIUM_ORE.get(),

					ModBlocks.DEEPSLATE_TIN_ORE.get(),
					ModBlocks.TIN_ORE.get(),

					ModBlocks.INTEL_COMPUTER.get(),
					ModBlocks.CENTRIFUGE.get(),

					ModBlocks.REINFORCED_BRICKS.get()
                ).add(ModBlocks.METAL_PANEL_BLOCKS().toArray(new Block[0]))
                 .add(ModBlocks.REINFORCED_METAL_PANEL_BLOCKS().toArray(new Block[0]))
        		 .add(ModBlocks.METAL_DOOR_BLOCKS().toArray(new Block[0]))
        		 .add(ModBlocks.METAL_SHELF_BLOCKS().toArray(new Block[0]));
        this.tag(BlockTags.MINEABLE_WITH_AXE)
        		.add(
					ModBlocks.CRATE.get(),
					ModBlocks.SUPPORT_BEAM.get(),
					ModBlocks.WOODEN_FENCING.get(),

					ModBlocks.THICK_JUNGLE_PLANKS.get(),
					ModBlocks.DRYWALL.get()
        		);
        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
        		.add(
					ModBlocks.ENRICHED_URANIUM_BLOCK.get()
        		);
        this.tag(BlockTags.MINEABLE_WITH_HOE)
        		.add(
					ModBlocks.SAND_BAG.get(),
					ModBlocks.BUSH.get(),

					ModBlocks.DRYWALL.get()
        		);

        this.tag(BlockTags.FEATURES_CANNOT_REPLACE)
        		.add(
        			ModBlocks.METAL_LADDER.get()
        		);
        this.tag(BlockTags.FEATURES_CANNOT_REPLACE)
        		.add(
        			ModBlocks.MYSTERIOUS_FOSSIL.get(),
        			ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get()
        		);
        this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL);
//		        .add(
//		                
//		        );
        
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL);
//		        .add(
//		        	
//		        );
        this.tag(BlockTags.NEEDS_IRON_TOOL)
	        .add(ModBlocks.METAL_PANEL_BLOCKS().toArray(new Block[0]))
	        .add(ModBlocks.REINFORCED_METAL_PANEL_BLOCKS().toArray(new Block[0]));

        this.tag(BlockTags.NEEDS_STONE_TOOL)
		        .add(
                	ModBlocks.MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get(),
		        		
					ModBlocks.URANIUM_ORE.get(),
					ModBlocks.DEEPSLATE_URANIUM_ORE.get(),

					ModBlocks.DEEPSLATE_TIN_ORE.get(),
					ModBlocks.TIN_ORE.get(),

					ModBlocks.METAL_LADDER.get(),
					ModBlocks.METAL_BLOCK.get(),
					
					ModBlocks.METAL_STAIRS.get(),
					ModBlocks.INTEL_COMPUTER.get(),

                	ModBlocks.TIN_PANEL.get(),
                	ModBlocks.RUSTY_TIN_PANEL.get(),

					ModBlocks.REINFORCED_BRICKS.get(),
                	
					ModBlocks.RAW_URANIUM_BLOCK.get(),
					ModBlocks.DEPLETED_URANIUM_BLOCK.get(),
					
					ModBlocks.CENTRIFUGE.get(),
					
					ModBlocks.THICK_JUNGLE_PLANKS.get()
		        ).add(ModBlocks.METAL_SHELF_BLOCKS().toArray(new Block[0]))
				 .add(ModBlocks.METAL_DOOR_BLOCKS().toArray(new Block[0]));

		this.tag(BlockTags.CLIMBABLE)
				.add(ModBlocks.METAL_LADDER.get());
    }
}