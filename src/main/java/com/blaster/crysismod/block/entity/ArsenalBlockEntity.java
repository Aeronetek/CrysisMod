package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.inventory.arsenal.ArsenalMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ArsenalBlockEntity extends BlockEntity implements MenuProvider {
    public ArsenalBlockEntity(BlockPos pPos, BlockState pBlockState) {
        super(ModBlockEntities.ARSENAL.get(), pPos, pBlockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, ArsenalBlockEntity entity) {

    }

        @Override
    public Component getDisplayName() {
        return Component.literal("");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new ArsenalMenu(pContainerId, pPlayerInventory, this);
    }
}
