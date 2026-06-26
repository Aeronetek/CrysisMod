package com.blaster.crysismod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BuriedMysteriousFossilBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final IntegerProperty BURIED = IntegerProperty.create("burried", 1, 5);

    public BuriedMysteriousFossilBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
            this.defaultBlockState().setValue(BURIED, 5)
        );
    }

    private static final VoxelShape BURIED_5_SHAPE =
            Block.box(0, 0, 0, 16, 16, 16);
    private static final VoxelShape BURIED_4_SHAPE =
            Block.box(0, 0, 0, 16, 14, 16);
    private static final VoxelShape BURIED_3_SHAPE =
            Block.box(0, 0, 0, 16, 12, 16);
    private static final VoxelShape BURIED_1_2_SHAPE =
            Block.box(0, 0, 0, 16, 10, 16);

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pGetter, BlockPos pPos, CollisionContext pContext) {
        switch (pState.getValue(BURIED)) {
            case 3 -> { return BURIED_3_SHAPE; }
            case 4 -> { return BURIED_4_SHAPE; }
            case 5 -> { return BURIED_5_SHAPE; }
            default -> { return BURIED_1_2_SHAPE; }
        }
    }

    public SimpleWeightedRandomList<BlockState> genWorldGenStates() {
        SimpleWeightedRandomList.Builder<BlockState> builder = SimpleWeightedRandomList.builder();
        {
            for (Direction direction : FACING.getPossibleValues()) {
                builder.add(
                    this.defaultBlockState()
                        .setValue(FACING, direction),
                        1
                );
            }
        }
        return builder.build();
    }

    @Override
    public void destroy(LevelAccessor pLevel, BlockPos pPos, BlockState pState) {
        int burried = pState.getValue(BURIED);

        if (burried == 1) {
            super.destroy(pLevel, pPos, pState);
        } else {
            pLevel.setBlock(pPos, pState.setValue(BURIED, burried - 1), 2);
        }
    }


    @Override
    public void playerWillDestroy(Level pLevel, BlockPos pPos, BlockState pState, Player pPlayer) {
        int i = pState.getValue(BURIED);
        if (i <= 1) {
            super.playerWillDestroy(pLevel, pPos, pState, pPlayer);
        } else {
            this.spawnDestroyParticles(pLevel, pPlayer, pPos, pState);
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockState rotate(BlockState pState, Rotation pRotation) {
        return pState.setValue(FACING, pRotation.rotate(pState.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
	@Override
    public BlockState mirror(BlockState pState, Mirror pMirror) {
        return pState.rotate(pMirror.getRotation(pState.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, BURIED, BlockStateProperties.WATERLOGGED);
    }
}
