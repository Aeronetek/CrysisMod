package com.blaster.crysismod.block.custom;

import com.mojang.logging.LogUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;

import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;


public class MetalPanelBlock extends DirectionalBlock {

    public static final BooleanProperty HAS_NORTH_PANEL = PipeBlock.NORTH;
    public static final BooleanProperty HAS_EAST_PANEL = PipeBlock.EAST;
    public static final BooleanProperty HAS_SOUTH_PANEL = PipeBlock.SOUTH;
    public static final BooleanProperty HAS_WEST_PANEL = PipeBlock.WEST;
    public static final BooleanProperty HAS_UP_PANEL = PipeBlock.UP;
    public static final BooleanProperty HAS_DOWN_PANEL = PipeBlock.DOWN;

    private static final VoxelShape north = Block.box(0, 0, 15, 16, 16, 16);
    private static final VoxelShape south = Block.box(0, 0, 0, 16, 16, 1);
    private static final VoxelShape east = Block.box(0, 0, 0, 1, 16, 16);
    private static final VoxelShape west = Block.box(15, 0, 0, 16, 16, 16);
    private static final VoxelShape up = Block.box(0, 0, 0, 16, 1, 16);
    private static final VoxelShape down = Block.box(0, 15, 0, 16, 16, 16);

    int tick = 0;
    boolean shouldTick = true;

    public MetalPanelBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(HAS_WEST_PANEL, false)
                .setValue(HAS_EAST_PANEL, false)
                .setValue(HAS_NORTH_PANEL, false)
                .setValue(HAS_SOUTH_PANEL, false)
		        .setValue(HAS_DOWN_PANEL, false)
		        .setValue(HAS_UP_PANEL, false));
    }


    @Override
    public VoxelShape getShape(BlockState state, BlockGetter getter, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);

        VoxelShape shape = switch (direction) {
            case NORTH -> north;
            case SOUTH -> south;
            case EAST -> east;
            case WEST -> west;
            case DOWN -> down;
            case UP -> up;
        };
        if (getDirection(state) == Direction.WEST) {
            if (northHasPanel(state))
                shape = Shapes.or(shape, north);
            else if (southHasPanel(state))
                shape = Shapes.or(shape, south);
            if (hasUp(state, Direction.WEST)) 
                shape = Shapes.or(shape, up);
            else if (hasDown(state, Direction.WEST)) 
            	shape = Shapes.or(shape, up);
        } else if (getDirection(state) == Direction.EAST) {
            if (northHasPanel(state))
                shape = Shapes.or(shape, north);
            else if (southHasPanel(state))
                shape = Shapes.or(shape, south);
            if (hasUp(state, Direction.EAST)) 
                shape = Shapes.or(shape, up);
            else if (hasDown(state, Direction.EAST)) 
            	shape = Shapes.or(shape, up);
        } else if (getDirection(state) == Direction.NORTH) {
            if (westHasPanel(state))
                shape = Shapes.or(shape, west);
            else if (eastHasPanel(state))
                shape = Shapes.or(shape, east);
            if (hasUp(state, Direction.NORTH)) 
                shape = Shapes.or(shape, up);
            else if (hasDown(state, Direction.NORTH)) 
            	shape = Shapes.or(shape, up);
        } else if (getDirection(state) == Direction.SOUTH) {
            if (westHasPanel(state))
                shape = Shapes.or(shape, west);
            else if (eastHasPanel(state))
                shape = Shapes.or(shape, east);
            if (hasUp(state, Direction.SOUTH)) 
                shape = Shapes.or(shape, up);
            else if (hasDown(state, Direction.SOUTH)) 
            	shape = Shapes.or(shape, up);
        } else if (getDirection(state) == Direction.UP) {
            if (eastHasPanel(state))
                shape = Shapes.or(shape, east);
            if (westHasPanel(state))
                shape = Shapes.or(shape, west);
            if (northHasPanel(state))
                shape = Shapes.or(shape, north);
            if (southHasPanel(state))
                shape = Shapes.or(shape, south);
        } else if (getDirection(state) == Direction.DOWN) {
            if (eastHasPanel(state))
                shape = Shapes.or(shape, east);
            if (westHasPanel(state))
                shape = Shapes.or(shape, west);
            if (northHasPanel(state))
                shape = Shapes.or(shape, north);
            if (southHasPanel(state))
                shape = Shapes.or(shape, south);
        }
        return shape;
    }

    private boolean hasUp(BlockState state, Direction south2) {
		return state.getValue(HAS_UP_PANEL);
	}


	private boolean hasDown(BlockState state, Direction south2) {
		return state.getValue(HAS_DOWN_PANEL);
	}

	private boolean northHasPanel(BlockState state) {
        return state.getValue(HAS_NORTH_PANEL);
    }

    private boolean southHasPanel(BlockState state) {
        return state.getValue(HAS_SOUTH_PANEL);
    }

    private boolean eastHasPanel(BlockState state) {
        return state.getValue(HAS_EAST_PANEL);
    }

    private boolean westHasPanel(BlockState state) {
        return state.getValue(HAS_WEST_PANEL);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockGetter blockgetter = context.getLevel();
        
        BlockPos blockpos = context.getClickedPos();
        
        BlockPos northPos = blockpos.north();
        BlockPos southPos = blockpos.south();
        
        BlockPos westPos = blockpos.west();
        BlockPos eastPos = blockpos.east();
        
        BlockPos upPos = blockpos.above();
        BlockPos downPos = blockpos.below();
        
        BlockPos northWestPos = northPos.west();
        BlockPos northEastPos = northPos.east();
        
        BlockPos southWestPos = southPos.west();
        BlockPos southEastPos = southPos.east();
                
        BlockState northState = blockgetter.getBlockState(northPos);
        BlockState southState = blockgetter.getBlockState(southPos);
        
        BlockState westState = blockgetter.getBlockState(westPos);
        BlockState eastState = blockgetter.getBlockState(eastPos);
        
        BlockState upState = blockgetter.getBlockState(upPos);
        BlockState downState = blockgetter.getBlockState(downPos);
        
        BlockState northWestState = blockgetter.getBlockState(northWestPos);
        BlockState northEastState = blockgetter.getBlockState(northEastPos);
        
        BlockState southWestState = blockgetter.getBlockState(southWestPos);
        BlockState southEastState = blockgetter.getBlockState(southEastPos);
        
        boolean shouldHaveUpPanel = false;
        boolean shouldHaveDownPanel = false;
        
        Direction direction = context.getClickedFace();
        
        switch (direction) {
			
				case WEST:
					shouldHaveUpPanel = isMetalPanelFacingDirection(westState, Direction.UP) || isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(southState, Direction.UP);
					shouldHaveDownPanel = isMetalPanelFacingDirection(westState, Direction.DOWN) || isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(southState, Direction.DOWN);
					break;
				case EAST:
					shouldHaveUpPanel = isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(southState, Direction.UP);
					shouldHaveDownPanel = isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(southState, Direction.DOWN);
					break;
				case NORTH:
					shouldHaveUpPanel = isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(westState, Direction.UP);
					shouldHaveDownPanel = isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(westState, Direction.DOWN);
					break;
				case SOUTH:
					shouldHaveUpPanel = isMetalPanelFacingDirection(southState, Direction.UP) || isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(westState, Direction.UP);
					shouldHaveDownPanel = isMetalPanelFacingDirection(southState, Direction.DOWN) || isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(westState, Direction.DOWN);
					break;
				default:
					break;
        } 
        
        return this.defaultBlockState()
                .setValue(FACING, direction)
                .setValue(HAS_WEST_PANEL, 
                    		(isMetalPanelFacingDirection(northState, Direction.WEST) && direction==Direction.NORTH) ||
                            (isMetalPanelFacingDirection(southState, Direction.WEST) && direction==Direction.SOUTH) ||
                            (isMetalPanelFacingDirection(upState, Direction.WEST) && direction==Direction.UP) ||
                            (isMetalPanelFacingDirection(downState, Direction.WEST) && direction==Direction.DOWN) || 
                            (isMetalPanelFacingDirection(northEastState, direction) && direction == Direction.NORTH) || 
                            (isMetalPanelFacingDirection(southEastState, direction) && direction == Direction.SOUTH)
                        )
                .setValue(HAS_EAST_PANEL, 
                			(isMetalPanelFacingDirection(northState, Direction.EAST) && direction==Direction.NORTH) ||
                            (isMetalPanelFacingDirection(southState, Direction.EAST) && direction==Direction.SOUTH)||
                            (isMetalPanelFacingDirection(upState, Direction.EAST) && direction==Direction.UP) ||
                            (isMetalPanelFacingDirection(downState, Direction.EAST) && direction==Direction.DOWN) ||
                            (isMetalPanelFacingDirection(northWestState, direction) && direction == Direction.NORTH) || 
                            (isMetalPanelFacingDirection(southWestState, direction) && direction == Direction.SOUTH)
                        )
                .setValue(HAS_NORTH_PANEL, 
                			(isMetalPanelFacingDirection(westState, Direction.NORTH) && direction==Direction.WEST) ||
                            (isMetalPanelFacingDirection(eastState, Direction.NORTH) && direction==Direction.EAST) ||
                            (isMetalPanelFacingDirection(upState, Direction.NORTH) && direction==Direction.UP) ||
                            (isMetalPanelFacingDirection(downState, Direction.NORTH) && direction==Direction.DOWN) ||
                            (isMetalPanelFacingDirection(southEastState, direction) && direction == Direction.EAST) || 
                            (isMetalPanelFacingDirection(southWestState, direction) && direction == Direction.WEST)
                        )
                .setValue(HAS_SOUTH_PANEL, 
                    		(isMetalPanelFacingDirection(westState, Direction.SOUTH)&& direction==Direction.WEST) ||
                            (isMetalPanelFacingDirection(eastState, Direction.SOUTH)&& direction==Direction.EAST) ||
                            (isMetalPanelFacingDirection(upState, Direction.SOUTH) && direction==Direction.UP) ||
                            (isMetalPanelFacingDirection(downState, Direction.SOUTH) && direction==Direction.DOWN) ||
                            (isMetalPanelFacingDirection(northEastState, direction) && direction == Direction.EAST) || 
                            (isMetalPanelFacingDirection(northWestState, direction) && direction == Direction.WEST)
                        )
                .setValue(HAS_UP_PANEL, shouldHaveUpPanel)
                .setValue(HAS_DOWN_PANEL, shouldHaveDownPanel);
        		
    }

    public boolean isMetalPanelFacingDirection(BlockState panelBlockState, Direction direction) {
    	if (panelBlockState.getBlock() instanceof MetalPanelBlock panel)
    		return  panel.getDirection(panelBlockState) == direction || panel.hasDirection(panelBlockState, direction);
    	
    	return false;
    }
    
	@Override
    @SuppressWarnings("deprecation")
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
    	
    	updateShape(state, Direction.UP, state, level, pos, pos);
    	return super.use(state, level, pos, player, hand, result);
    }
    
	@Override
	@SuppressWarnings("deprecation")
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighbor) {
        BlockPos northPos = pos.north();
        BlockPos southPos = pos.south();
        
        BlockPos westPos = pos.west();
        BlockPos eastPos = pos.east();
        
        BlockPos upPos = pos.above();
        BlockPos downPos = pos.below();
        
        BlockPos northWestPos = northPos.west();
        BlockPos northEastPos = northPos.east();
        
        BlockPos southWestPos = southPos.west();
        BlockPos southEastPos = southPos.east();
                
        BlockState northState = level.getBlockState(northPos);
        BlockState southState = level.getBlockState(southPos);
        
        BlockState westState = level.getBlockState(westPos);
        BlockState eastState = level.getBlockState(eastPos);
        
        BlockState upState = level.getBlockState(upPos);
        BlockState downState = level.getBlockState(downPos);
        
        BlockState northWestState = level.getBlockState(northWestPos);
        BlockState northEastState = level.getBlockState(northEastPos);
        
        BlockState southWestState = level.getBlockState(southWestPos);
        BlockState southEastState = level.getBlockState(southEastPos);
                
        boolean shouldHaveUpPanel = false;
        boolean shouldHaveDownPanel = false;
                
        Direction oldDirection = getDirection(state);
        
        switch (oldDirection) {
				
			case WEST:
				shouldHaveUpPanel = isMetalPanelFacingDirection(westState, Direction.UP) || isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(southState, Direction.UP);
				shouldHaveDownPanel = isMetalPanelFacingDirection(westState, Direction.DOWN) || isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(southState, Direction.DOWN);
				break;
			case EAST:
				shouldHaveUpPanel = isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(southState, Direction.UP);
				shouldHaveDownPanel = isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(southState, Direction.DOWN);
				break;
			case NORTH:
				shouldHaveUpPanel = isMetalPanelFacingDirection(northState, Direction.UP) || isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(westState, Direction.UP);
				shouldHaveDownPanel = isMetalPanelFacingDirection(northState, Direction.DOWN) || isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(westState, Direction.DOWN);
				break;
			case SOUTH:
				shouldHaveUpPanel = isMetalPanelFacingDirection(southState, Direction.UP) || isMetalPanelFacingDirection(eastState, Direction.UP) || isMetalPanelFacingDirection(westState, Direction.UP);
				shouldHaveDownPanel = isMetalPanelFacingDirection(southState, Direction.DOWN) || isMetalPanelFacingDirection(eastState, Direction.DOWN) || isMetalPanelFacingDirection(westState, Direction.DOWN);
				break;
			default:
				break;
				
        } 
                
        if (level instanceof Level lvl) {
        	        	
            lvl.setBlock(pos, this.defaultBlockState()
                    .setValue(FACING, oldDirection)
                    .setValue(HAS_WEST_PANEL, 
	                    		(isMetalPanelFacingDirection(northState, Direction.WEST) && oldDirection==Direction.NORTH) ||
	                            (isMetalPanelFacingDirection(southState, Direction.WEST) && oldDirection==Direction.SOUTH) ||
	                            (isMetalPanelFacingDirection(upState, Direction.WEST) && oldDirection==Direction.UP) ||
	                            (isMetalPanelFacingDirection(downState, Direction.WEST) && oldDirection==Direction.DOWN) || 
	                            (isMetalPanelFacingDirection(northEastState, oldDirection) && oldDirection == Direction.NORTH) || 
	                            (isMetalPanelFacingDirection(southEastState, oldDirection) && oldDirection == Direction.SOUTH)
                            )
                    .setValue(HAS_EAST_PANEL, 
                    			(isMetalPanelFacingDirection(northState, Direction.EAST) && oldDirection==Direction.NORTH) ||
	                            (isMetalPanelFacingDirection(southState, Direction.EAST) && oldDirection==Direction.SOUTH)||
	                            (isMetalPanelFacingDirection(upState, Direction.EAST) && oldDirection==Direction.UP) ||
	                            (isMetalPanelFacingDirection(downState, Direction.EAST) && oldDirection==Direction.DOWN) ||
	                            (isMetalPanelFacingDirection(northWestState, oldDirection) && oldDirection == Direction.NORTH) || 
	                            (isMetalPanelFacingDirection(southWestState, oldDirection) && oldDirection == Direction.SOUTH)
                            )
                    .setValue(HAS_NORTH_PANEL, 
                    			(isMetalPanelFacingDirection(westState, Direction.NORTH) && oldDirection==Direction.WEST) ||
	                            (isMetalPanelFacingDirection(eastState, Direction.NORTH) && oldDirection==Direction.EAST) ||
	                            (isMetalPanelFacingDirection(upState, Direction.NORTH) && oldDirection==Direction.UP) ||
	                            (isMetalPanelFacingDirection(downState, Direction.NORTH) && oldDirection==Direction.DOWN) ||
	                            (isMetalPanelFacingDirection(southEastState, oldDirection) && oldDirection == Direction.EAST) || 
	                            (isMetalPanelFacingDirection(southWestState, oldDirection) && oldDirection == Direction.WEST)
                            )
                    .setValue(HAS_SOUTH_PANEL, 
	                    		(isMetalPanelFacingDirection(westState, Direction.SOUTH)&& oldDirection==Direction.WEST) ||
	                            (isMetalPanelFacingDirection(eastState, Direction.SOUTH)&& oldDirection==Direction.EAST) ||
	                            (isMetalPanelFacingDirection(upState, Direction.SOUTH) && oldDirection==Direction.UP) ||
	                            (isMetalPanelFacingDirection(downState, Direction.SOUTH) && oldDirection==Direction.DOWN) ||
	                            (isMetalPanelFacingDirection(northEastState, oldDirection) && oldDirection == Direction.EAST) || 
	                            (isMetalPanelFacingDirection(northWestState, oldDirection) && oldDirection == Direction.WEST)
                            )
                    .setValue(HAS_UP_PANEL, shouldHaveUpPanel)
                    .setValue(HAS_DOWN_PANEL, shouldHaveDownPanel)
                    , 3);
        }
                
        return super.updateShape(state, direction, neighborState, level, pos, neighbor);
    }
    
    private boolean hasDirection(BlockState state, Direction direction) {
    	switch(direction) {
			case DOWN:
				return state.getValue(HAS_DOWN_PANEL);
			case EAST:
				return state.getValue(HAS_EAST_PANEL);
			case NORTH:
				return state.getValue(HAS_NORTH_PANEL);
			case SOUTH:
				return state.getValue(HAS_SOUTH_PANEL);
			case UP:
				return state.getValue(HAS_UP_PANEL);
			case WEST:
				return state.getValue(HAS_WEST_PANEL);
			default:
				break;
    	}
		return false;
	}

    public Direction getDirection(BlockState state) {
        return state.getValue(BlockStateProperties.FACING);
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {    	
    	
    	boolean west = state.getValue(HAS_WEST_PANEL),
    			east = state.getValue(HAS_EAST_PANEL),
    			north = state.getValue(HAS_NORTH_PANEL),
    			south = state.getValue(HAS_SOUTH_PANEL);
    	
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)))
        			.setValue(HAS_WEST_PANEL, this.rotateExtension(Direction.WEST, rotation, west, east, north, south))
			        .setValue(HAS_EAST_PANEL, this.rotateExtension(Direction.EAST, rotation, west, east, north, south))
			        .setValue(HAS_NORTH_PANEL, this.rotateExtension(Direction.NORTH, rotation, west, east, north, south))
			        .setValue(HAS_SOUTH_PANEL, this.rotateExtension(Direction.SOUTH, rotation, west, east, north, south));
    }
    
    // direction is not which way the panel is facing,
    // direction is referring to which way the panel extension is to rotate
    // this is private because it requires the user to know exactly what it does in order to be useful
    @DontUseExceptByN2Blaster
    private boolean rotateExtension(Direction direction, Rotation rotation, boolean west, boolean east, boolean north, boolean south) {
    	
    	return switch (rotation) {
			case CLOCKWISE_180 -> switch(direction) {
				case WEST -> east;
				case EAST -> west;
				case NORTH -> south;
				case SOUTH -> north;
				default -> rotateExtensionError(direction);
			};
			case COUNTERCLOCKWISE_90 -> switch(direction) {
				case WEST -> north;
				case EAST -> south;
				case NORTH -> east;
				case SOUTH -> west;
				default -> rotateExtensionError(direction);
			};
			case CLOCKWISE_90 -> switch(direction) {
				case WEST -> south;
				case EAST -> north;
				case NORTH -> west;
				case SOUTH -> east;
				default -> rotateExtensionError(direction);
			};
			case NONE -> switch(direction) {
				case WEST -> west;
				case EAST -> east;
				case NORTH -> north;
				case SOUTH -> south;
				default -> rotateExtensionError(direction);
			};
			default->false;
		};
    	
    }
    
    public boolean rotateExtensionError(Direction direction) {
    	String facing = direction == Direction.UP ? "upward" : "downward";
    	String parameter = direction == Direction.UP ? "Direction.UP" : "Direction.Down";
    	LogUtils.getLogger().error("rotateExtension(); was called on an "+ facing +" facing extension because " + parameter + "was the first argument.\nthis effectivly means you we're trying to rotate around an invalid axis since Minecraft does not support rotating structures around the x or z axis.");
    	return true;
    }

	@Override
    @SuppressWarnings("deprecation")
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> stateBuilder) {
        stateBuilder.add(HAS_WEST_PANEL, HAS_EAST_PANEL, HAS_NORTH_PANEL, HAS_SOUTH_PANEL, HAS_UP_PANEL, HAS_DOWN_PANEL, FACING);
    }
    
    private static @interface DontUseExceptByN2Blaster {
    	
    }
}
