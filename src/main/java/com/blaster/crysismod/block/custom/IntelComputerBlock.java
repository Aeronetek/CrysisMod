package com.blaster.crysismod.block.custom;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.entity.IntelComputerBlockEntity;
import com.blaster.crysismod.block.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;


public class IntelComputerBlock extends BaseEntityBlock {

    public static final BooleanProperty DOWNLOADING = BooleanProperty.create("downloading");
    public static final IntegerProperty DOWNLOAD_DISPLAY_INDEX = IntegerProperty.create("display_index", 1, 2);
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;

    public IntelComputerBlock(Properties properties) {
        super(properties);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(DOWNLOADING, false).setValue(DOWNLOAD_DISPLAY_INDEX, 1).setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new IntelComputerBlockEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide()) {
            BlockEntity entity = level.getBlockEntity(pos);
            if(entity instanceof IntelComputerBlockEntity) {
                NetworkHooks.openScreen(((ServerPlayer)player), (IntelComputerBlockEntity)entity, pos);
            } else {
                throw new IllegalStateException("Failed to open menu for Intel Computer Block. There is no blockEntity attached!");
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    @SuppressWarnings("deprecation")
	@Override
    public void onRemove(BlockState pState, Level pLevel, BlockPos pPos, BlockState pNewState, boolean pIsMoving) {
        if (pState.getBlock() != pNewState.getBlock()) {
            BlockEntity blockEntity = pLevel.getBlockEntity(pPos);
            if (blockEntity instanceof IntelComputerBlockEntity entity) {
                entity.drops();
            }
        }
        super.onRemove(pState, pLevel, pPos, pNewState, pIsMoving);
    }
    
    public IntelComputerBlockEntity asEntity(BlockPos pos, Level level) {
    	return (IntelComputerBlockEntity) level.getBlockEntity(pos);
    }

    public void setDownloading(Level level, BlockPos pos, boolean downloading) {
        IntelComputerBlockEntity entity = (IntelComputerBlockEntity) level.getBlockEntity(pos);
        if (entity == null)
            CrysisMod.LOGGER.error("IntelComputerBlock.setDownloading() failed because there was no BlockEntity at the specified location: " + pos);
        else if (!downloading)
            entity.onDownloadComplete();
        level.setBlock(pos, level.getBlockState(pos).setValue(DOWNLOADING, downloading), 3);
    }

    public boolean isDownLoading(BlockState state){
        return state.getValue(DOWNLOADING);
    }

    public void setDownloadDisplayIndex(Level level, BlockPos pos, int index) {
    	BlockState state = level.getBlockState(pos);
    	if (state.getBlock() instanceof IntelComputerBlock)
    		level.setBlock(pos, state.setValue(DOWNLOAD_DISPLAY_INDEX, index), 3);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, DOWNLOADING, DOWNLOAD_DISPLAY_INDEX);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, ModBlockEntities.INTEL_COMPUTER.get(), IntelComputerBlockEntity::tick);
    }

}
