package com.blaster.crysismod.datagen;

import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.custom.BuriedMysteriousFossilBlock;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Set;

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
    	this.add(
                ModBlocks.BURIED_MYSTERIOUS_FOSSIL.get(),
                LootTable.lootTable()
                    .withPool(LootPool.lootPool()
                        .when(new LootItemBlockStatePropertyCondition.Builder(ModBlocks.BURIED_MYSTERIOUS_FOSSIL.get())
                            .setProperties(StatePropertiesPredicate.Builder.properties()
                                .hasProperty(BuriedMysteriousFossilBlock.BURIED, 1)
                            )
                        )
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(ModBlocks.MYSTERIOUS_FOSSIL.get()))
                    )
                    .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(LootItem.lootTableItem(Blocks.COBBLESTONE))
                    )
        );
        this.dropSelf(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get());
    }
	
	@Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
