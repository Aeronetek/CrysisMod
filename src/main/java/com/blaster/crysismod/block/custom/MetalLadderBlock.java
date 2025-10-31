package com.blaster.crysismod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MetalLadderBlock extends LadderBlock {
    public MetalLadderBlock(Properties properties) {    
    	super(properties);
    }

    protected boolean canAttachTo(BlockGetter getter, BlockPos pos, Direction direction) {
        BlockState blockstate = getter.getBlockState(pos);
            return !blockstate.is(Blocks.AIR);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader reader, BlockPos pos) {
        Direction direction = state.getValue(FACING);
        return this.canAttachTo(reader, pos.relative(direction.getOpposite()), direction);
    }
}
