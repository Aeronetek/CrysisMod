package com.blaster.crysismod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public class SandBagBlock extends FallingBlock {

    private static final VoxelShape ONE_BAG_AABB_FACING_EAST_WEST = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 3.0D, 16.0D);
    private static final VoxelShape TWO_BAGS_AABB_FACING_EAST_WEST = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 6.0D, 16.0D);
    private static final VoxelShape THREE_BAGS_AABB_FACING_EAST_WEST = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 9.0D, 16.0D);
    private static final VoxelShape FOUR_BAGS_AABB_FACING_EAST_WEST = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 12.0D, 16.0D);
    private static final VoxelShape FIVE_BAGS_AABB_FACING_EAST_WEST = Block.box(2.0D, 0.0D, 0.0D, 14.0D, 12.0D, 16.0D);

    private static final VoxelShape ONE_BAG_AABB_FACING_NORTH_SOUTH = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 3.0D, 14.0D);
    private static final VoxelShape TWO_BAGS_AABB_FACING_NORTH_SOUTH = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 6.0D, 14.0D);
    private static final VoxelShape THREE_BAGS_AABB_FACING_NORTH_SOUTH = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 9.0D, 14.0D);
    private static final VoxelShape FOUR_BAGS_AABB_FACING_NORTH_SOUTH = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 12.0D, 14.0D);
    private static final VoxelShape FIVE_BAGS_AABB_FACING_NORTH_SOUTH = Block.box(0.0D, 0.0D, 2.0D, 16.0D, 12.0D, 14.0D);

    public static final IntegerProperty BAGS = IntegerProperty.create("bags", 1, 5);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public SandBagBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    private void decreaseBags(Level level, BlockPos pos, BlockState state) {
        level.playSound((Player)null, pos, SoundEvents.WOOL_BREAK, SoundSource.BLOCKS, 0.7F, 0.9F + level.random.nextFloat() * 0.2F);
        int i = state.getValue(BAGS);
        if (i <= 1) {
            level.destroyBlock(pos, false);
        } else {
            level.setBlock(pos, state.setValue(BAGS, Integer.valueOf(i - 1)), 2);
            level.gameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Context.of(state));
            level.levelEvent(2001, pos, Block.getId(state));
        }

    }
    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity entity, ItemStack stack) {
        super.playerDestroy(level, player, pos, state, entity, stack);
        this.decreaseBags(level, pos, state);
    }
    @SuppressWarnings("deprecation")
	@Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return !context.isSecondaryUseActive() && context.getItemInHand().is(this.asItem()) && state.getValue(BAGS) < 5 || super.canBeReplaced(state, context);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState blockstate = context.getLevel().getBlockState(context.getClickedPos());
        if (blockstate.is(this))
            return blockstate.setValue(BAGS, Integer.valueOf(Math.min(5, blockstate.getValue(BAGS) + 1)));
        else return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }
    @Override
    public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)){
            case EAST, WEST -> switch (state.getValue(BAGS)){
                default -> ONE_BAG_AABB_FACING_EAST_WEST;
                case 2 ->  TWO_BAGS_AABB_FACING_EAST_WEST;
                case 3 ->  THREE_BAGS_AABB_FACING_EAST_WEST;
                case 4 ->  FOUR_BAGS_AABB_FACING_EAST_WEST;
                case 5 -> FIVE_BAGS_AABB_FACING_EAST_WEST;
            };
            case NORTH, SOUTH -> switch (state.getValue(BAGS)){
                default -> ONE_BAG_AABB_FACING_NORTH_SOUTH;
                case 2 ->  TWO_BAGS_AABB_FACING_NORTH_SOUTH;
                case 3 ->  THREE_BAGS_AABB_FACING_NORTH_SOUTH;
                case 4 ->  FOUR_BAGS_AABB_FACING_NORTH_SOUTH;
                case 5 ->  FIVE_BAGS_AABB_FACING_NORTH_SOUTH;
            };
            default -> ONE_BAG_AABB_FACING_EAST_WEST;
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BAGS, FACING);
    }

}
