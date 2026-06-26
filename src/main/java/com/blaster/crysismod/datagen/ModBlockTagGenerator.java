package com.blaster.crysismod.datagen;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator  extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CrysisMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                	ModBlocks.BURIED_MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get()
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
        this.tag(BlockTags.NEEDS_IRON_TOOL);
//	           .add(
//	
//			   );
        this.tag(BlockTags.NEEDS_STONE_TOOL)
		        .add(
                	ModBlocks.BURIED_MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL.get(),
                	ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get()
		        );
    }
}