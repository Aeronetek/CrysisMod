package com.blaster.crysismod.datagen;

import java.util.concurrent.CompletableFuture;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.tags.ModItemTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
    	   CompletableFuture<TagLookup<Block>> lookup, ExistingFileHelper existingFileHelper) {
    		super(output, lookupProvider, lookup, CrysisMod.MODID, existingFileHelper);
	}
	
	@Override
	protected void addTags(HolderLookup.Provider pProvider) {		
		this.tag(ModItemTags.PREDATOR_ARROWS)
				.add(
					ModItems.CARBON_IMPACT_ARROW.get(),
					ModItems.AIR_BURST_FRAGMENT_ARROW.get(),
					ModItems.SUPER_THERMITE_ARROW.get(),
					ModItems.ELECTRO_ARROW.get(),
					ModItems.RECON_ARROW.get()
				);
	}
}
