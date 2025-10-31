package com.blaster.crysismod.block.custom;

import com.blaster.crysismod.block.entity.ArsenalBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

public class ArsenalBlock extends BaseEntityBlock {
    public ArsenalBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ArsenalBlockEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide()) {
            BlockEntity entity = level.getBlockEntity(pos);
            if(entity instanceof ArsenalBlockEntity) {
                NetworkHooks.openScreen(((ServerPlayer)player), (ArsenalBlockEntity)entity, pos);
            } else {
                throw new IllegalStateException("Failed to open menu for Arsenal Block. There is no blockEntity attached!");
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

//    @Nullable
//    @Override
//    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
//        return createTickerHelper(type, ModBlockEntities.ARSENAL.get(), ArsenalBlockEntity::tick);
//    }
}
