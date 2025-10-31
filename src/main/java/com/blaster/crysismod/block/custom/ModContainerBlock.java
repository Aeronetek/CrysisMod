package com.blaster.crysismod.block.custom;

import com.blaster.crysismod.block.entity.ModContainerBlockEntity;
import com.blaster.crysismod.block.entity.OneRowContainerBlockEntity;
import com.blaster.crysismod.block.entity.SixRowsContainerBlockEntity;
import com.blaster.crysismod.block.entity.ThreeRowsContainerBlockEntity;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.ItemStackSyncS2CPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;

public class ModContainerBlock extends BaseEntityBlock {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final BooleanProperty OPEN = BlockStateProperties.OPEN;
    // the following can be a field of each instance of ModContainerBlock because, remember, Blocks are instantiated once per unique type and BlockStates are used to reuse Block Types

    // for the text in the top right of the container menu
    public final String menuTranslationKey;
    // an enum to determine how many rows the block may have.
    public final ModContainerBlockEntity.MenuType menuType;
    // should objects inside the container be rendered on top?
    public final boolean rendersObjects;
    // sounds to play:      on open... and on close.
    public final SoundEvent openSound, closeSound;

    public ModContainerBlock(BlockBehaviour.Properties properties, String menuTranslationKey, ModContainerBlockEntity.MenuType menuType, SoundEvent openSound, SoundEvent closeSound) {
        this(properties, menuTranslationKey, menuType, openSound, closeSound, true);
    }
    public ModContainerBlock(BlockBehaviour.Properties properties, String menuTranslationKey, ModContainerBlockEntity.MenuType menuType, SoundEvent openSound, SoundEvent closeSound, boolean rendersObjects) {
        super(properties);
        this.menuTranslationKey = menuTranslationKey;
        this.menuType = menuType;
        this.rendersObjects = rendersObjects;
        this.openSound = openSound;
        this.closeSound = closeSound;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(OPEN, Boolean.valueOf(false)));
    }

    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        } else {
            BlockEntity blockentity = level.getBlockEntity(pos);
            if (blockentity instanceof ModContainerBlockEntity containerBlock) {
                player.openMenu(containerBlock);
                PiglinAi.angerNearbyPiglins(player, true);
            }
            return InteractionResult.CONSUME;
        }
    }

    @SuppressWarnings("deprecation")
	public void onRemove(BlockState state, Level level, BlockPos pos, BlockState blockState, boolean unKnown) {
        if (!state.is(blockState.getBlock())) {
            BlockEntity blockentity = level.getBlockEntity(pos);
            if (blockentity instanceof Container) {
                Containers.dropContents(level, pos, (Container)blockentity);
                level.updateNeighbourForOutputSignal(pos, this);
            }
            super.onRemove(state, level, pos, blockState, unKnown);
        }
    }

    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof ModContainerBlockEntity shelf) {
            shelf.recheckOpen();
            if (level.isClientSide)
                Messages.sendToClients(new ItemStackSyncS2CPacket(shelf.itemStackHandler, pos));
        }

    }

    @Override
    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return switch (menuType) {
            case ONE_ROW -> new OneRowContainerBlockEntity(pos, state, this);
            case THREE_ROWS -> new ThreeRowsContainerBlockEntity(pos, state, this);
            case SIX_ROWS -> new SixRowsContainerBlockEntity(pos, state, this);
        };
    }

    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity entity, ItemStack stack) {
        if (stack.hasCustomHoverName()) {
            BlockEntity blockentity = level.getBlockEntity(pos);
            if (blockentity instanceof ModContainerBlockEntity shelf) {
                shelf.setCustomName(stack.getHoverName());
            }
        }

    }

    public boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
    }

    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @SuppressWarnings("deprecation")
	public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, OPEN);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }
}