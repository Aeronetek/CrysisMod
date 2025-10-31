package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.client.animations.AnimatedHumanoid;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, CrysisMod.MODID);

    public static final RegistryObject<BlockEntityType<OneRowContainerBlockEntity>> ONE_ROW_CONTAINER =
            BLOCK_ENTITIES.register("one_row_container_block_entity", () -> BlockEntityType.Builder.of(OneRowContainerBlockEntity::new,
                            ModBlocks.METAL_SHELF.get(), ModBlocks.GREEN_METAL_SHELF.get()).build(null));

    public static final RegistryObject<BlockEntityType<ThreeRowsContainerBlockEntity>> THREE_ROW_CONTAINER =
            BLOCK_ENTITIES.register("three_row_container_block_entity", () -> BlockEntityType.Builder.of(ThreeRowsContainerBlockEntity::new,
                           ModBlocks.WEAPON_CONTAINER.get(), ModBlocks.CRATE.get()).build(null));

    public static final RegistryObject<BlockEntityType<SixRowsContainerBlockEntity>> SIX_ROW_CONTAINER =
            BLOCK_ENTITIES.register("six_row_container_block_entity", () -> BlockEntityType.Builder.of(SixRowsContainerBlockEntity::new).build(null));

    public static final RegistryObject<BlockEntityType<IntelComputerBlockEntity>> INTEL_COMPUTER =
            BLOCK_ENTITIES.register("intel_computer", () -> BlockEntityType.Builder.of(IntelComputerBlockEntity::new,
                            ModBlocks.INTEL_COMPUTER.get()).build(null));

    public static final RegistryObject<BlockEntityType<CentrifugeBlockEntity>> CENTRIFUGE =
            BLOCK_ENTITIES.register("centrifuge", () -> BlockEntityType.Builder.of(CentrifugeBlockEntity::new,
                            ModBlocks.CENTRIFUGE.get()).build(null));

    public static final RegistryObject<BlockEntityType<ArsenalBlockEntity>> ARSENAL =
            BLOCK_ENTITIES.register("arsenal", () -> BlockEntityType.Builder.of(ArsenalBlockEntity::new,
                            ModBlocks.ARSENAL.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
