package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.block.custom.ModContainerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class SixRowsContainerBlockEntity extends ModContainerBlockEntity {

    public SixRowsContainerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.SIX_ROW_CONTAINER.get(), pos, blockState);
    }

    public SixRowsContainerBlockEntity(BlockPos pos, BlockState blockState, ModContainerBlock block) {
        super(ModBlockEntities.SIX_ROW_CONTAINER.get(),pos, blockState, block);
    }

    @Override
    public MenuType getMenuType() {
        return MenuType.SIX_ROWS;
    }
}
