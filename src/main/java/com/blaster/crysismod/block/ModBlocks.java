package com.blaster.crysismod.block;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.custom.BuriedMysteriousFossilBlock;
import com.blaster.crysismod.block.custom.MysteriousFossilBlock;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, CrysisMod.MODID);

    public static final RegistryObject<MysteriousFossilBlock> MYSTERIOUS_FOSSIL = registerBlock("mysterious_fossil",
    	() -> new MysteriousFossilBlock(BlockBehaviour.Properties.of()
    		.strength(6f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<BuriedMysteriousFossilBlock> BURIED_MYSTERIOUS_FOSSIL = registerBlock("buried_mysterious_fossil",
    	() -> new BuriedMysteriousFossilBlock(BlockBehaviour.Properties.of()
    		.strength(6f).requiresCorrectToolForDrops().noOcclusion().sound(SoundType.BONE_BLOCK)));
    public static final RegistryObject<RotatedPillarBlock> MYSTERIOUS_FOSSIL_BLOCK = registerBlock("mysterious_fossil_block",
    	() -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
    		.strength(6f).noOcclusion().requiresCorrectToolForDrops().sound(SoundType.BONE_BLOCK)));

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