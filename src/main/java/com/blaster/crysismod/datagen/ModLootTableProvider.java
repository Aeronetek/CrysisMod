package com.blaster.crysismod.datagen;

import java.util.Set;

import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.item.ModItems;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class ModLootTableProvider extends BlockLootSubProvider {
	
	static LootTableProvider create(PackOutput output) {
		return new LootTableProvider(output, Set.of(), List.of(
			new LootTableProvider.SubProviderEntry(ModLootTableProvider::new, LootContextParamSets.BLOCK)
		));
	}
	
    public ModLootTableProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
    	this.dropSelf(ModBlocks.MYSTERIOUS_FOSSIL.get());
        this.dropSelf(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get());
        this.add(ModBlocks.URANIUM_ORE.get(), block -> createSingleItemTable(ModItems.RAW_URANIUM.get()));
        this.add(ModBlocks.DEEPSLATE_URANIUM_ORE.get(), block -> createSingleItemTable(ModItems.RAW_URANIUM.get()));

        this.add(ModBlocks.TIN_ORE.get(), block -> createSingleItemTable(ModItems.RAW_TIN.get()));
        this.add(ModBlocks.DEEPSLATE_TIN_ORE.get(), block -> createSingleItemTable(ModItems.RAW_TIN.get()));

        this.dropSelf(ModBlocks.ENRICHED_URANIUM_BLOCK.get());
        this.dropSelf(ModBlocks.DEPLETED_URANIUM_BLOCK.get());
        this.dropSelf(ModBlocks.RAW_URANIUM_BLOCK.get());

        this.colorfulStuff();
           
        this.dropSelf(ModBlocks.TIN_PANEL.get());
        this.dropSelf(ModBlocks.RUSTY_TIN_PANEL.get());

        this.dropSelf(ModBlocks.METAL_DOOR.get());
        this.dropSelf(ModBlocks.GREEN_METAL_DOOR.get());

        this.dropSelf(ModBlocks.METAL_LADDER.get());
        this.dropSelf(ModBlocks.METAL_BLOCK.get());

        this.dropSelf(ModBlocks.METAL_SHELF.get());
        this.dropSelf(ModBlocks.GREEN_METAL_SHELF.get());
        this.dropSelf(ModBlocks.WEAPON_CONTAINER.get());
        this.dropSelf(ModBlocks.CRATE.get());

        this.dropSelf(ModBlocks.METAL_STAIRS.get());
        this.dropSelf(ModBlocks.METAL_FENCING.get());
        this.dropSelf(ModBlocks.WOODEN_FENCING.get());
        this.dropSelf(ModBlocks.BARBED_WIRE.get());

        this.dropSelf(ModBlocks.SUPPORT_BEAM.get());
        this.dropSelf(ModBlocks.SAND_BAG.get());
           
        this.dropSelf(ModBlocks.DRYWALL.get());
        this.dropSelf(ModBlocks.REINFORCED_BRICKS.get());
        this.dropSelf(ModBlocks.THICK_JUNGLE_PLANKS.get());
           
        this.dropSelf(ModBlocks.INTEL_COMPUTER.get());
        this.dropSelf(ModBlocks.CENTRIFUGE.get());
        this.dropSelf(ModBlocks.ARSENAL.get());

        this.add(ModBlocks.BUSH.get(), this.createMangroveLeavesDrops(ModBlocks.BUSH.get()));

    }
	
    private void colorfulStuff() {
    	List<Block> panels = ModBlocks.METAL_PANEL_BLOCKS();
    	List<Block> reinforcedPanels = ModBlocks.REINFORCED_METAL_PANEL_BLOCKS();
    	List<Block> doors = ModBlocks.METAL_DOOR_BLOCKS();
    	List<Block> shelves = ModBlocks.METAL_SHELF_BLOCKS();

    	for (int i = 0; i < panels.size(); i++) {
    		this.dropSelf(panels.get(i));
    		this.dropSelf(reinforcedPanels.get(i));
            this.add(doors.get(i), this::createDoorTable);
    		this.dropSelf(shelves.get(i));
    	}
	}

	@Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
