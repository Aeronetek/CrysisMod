package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.block.custom.ModContainerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class ThreeRowsContainerBlockEntity extends ModContainerBlockEntity {

    public ThreeRowsContainerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.THREE_ROW_CONTAINER.get(), pos, blockState);
    }

    public ThreeRowsContainerBlockEntity(BlockPos pos, BlockState blockState, ModContainerBlock block) {
        super(ModBlockEntities.THREE_ROW_CONTAINER.get(), pos, blockState, block);
    }

    @Override
    public MenuType getMenuType() {
        return MenuType.THREE_ROWS;
    }
}
