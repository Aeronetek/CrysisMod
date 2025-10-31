package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.block.custom.ModContainerBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class OneRowContainerBlockEntity extends ModContainerBlockEntity {

    public OneRowContainerBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ONE_ROW_CONTAINER.get(), pos, blockState);
    }

    public OneRowContainerBlockEntity(BlockPos pos, BlockState blockState, ModContainerBlock block) {
        super(ModBlockEntities.ONE_ROW_CONTAINER.get(),pos, blockState, block);
    }

    @Override
    public MenuType getMenuType() {
        return MenuType.ONE_ROW;
    }
}
