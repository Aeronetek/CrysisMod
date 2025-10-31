package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.block.custom.ModContainerBlock;
import com.blaster.crysismod.inventory.mod_container.ModChestMenuGenerator;
import com.blaster.crysismod.item.AccessibleItemStackHandler;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.ItemStackSyncS2CPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public abstract class ModContainerBlockEntity extends RandomizableContainerBlockEntity {

    public AccessibleItemStackHandler itemStackHandler;

    public boolean rendersObjects;

    private String menuTranslationKey;
    private SoundEvent openSound, closeSound;

    private ContainerOpenersCounter openersCounter = new ContainerOpenersCounter() {
        @Override
        protected void onOpen(Level level, BlockPos blockPos, BlockState blockState) {
            ModContainerBlockEntity.this.playSound(blockState, openSound);
            ModContainerBlockEntity.this.updateBlockState(blockState, true);
        }

        @Override
        protected void onClose(Level level, BlockPos pos, BlockState state) {
            if (!level.isClientSide)
                Messages.sendToClients(new ItemStackSyncS2CPacket(itemStackHandler, worldPosition));

            ModContainerBlockEntity.this.playSound(state, closeSound);
            ModContainerBlockEntity.this.updateBlockState(state, false);
        }

        @Override
        protected void openerCountChanged(Level level, BlockPos blockPos, BlockState blockState, int Integer, int Integer1) {}

        @Override
        protected boolean isOwnContainer(Player player) {
            if (player.containerMenu instanceof ChestMenu) {
                Container container = ((ChestMenu) player.containerMenu).getContainer();
                return container == ModContainerBlockEntity.this;
            } else {
                return false;
            }
        }
    };

    public ModContainerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
        setChanged();
    }

    public ModContainerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState, ModContainerBlock block) {
        super(type, pos, blockState);
        setChanged();
        this.menuTranslationKey = block.menuTranslationKey;
        this.openSound = block.openSound;
        this.closeSound = block.closeSound;
        this.rendersObjects = block.rendersObjects;
        this.itemStackHandler = new AccessibleItemStackHandler(getContainerSize());
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        super.saveAdditional(nbt);
        if (!this.trySaveLootTable(nbt)) {
            nbt.put("ModContainerBlockEntity::itemStackHandler", this.itemStackHandler.serializeNBT());
        }
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        this.itemStackHandler = new AccessibleItemStackHandler(this.getContainerSize());
        if (!this.tryLoadLootTable(nbt)) {
            this.itemStackHandler.deserializeNBT(nbt.getCompound("ModContainerBlockEntity::itemStackHandler"));
        }
    }

    @Override
    public void setChanged() {
        if (level != null && level.isClientSide)
            Messages.sendToClients(new ItemStackSyncS2CPacket(itemStackHandler, worldPosition));
        super.setChanged();
    }

    @Override
    public int getContainerSize() {
        return getMenuType().slots;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.itemStackHandler.getStacks();
    }

    @Override
    protected void setItems(NonNullList<ItemStack> itemStacks) {
        this.itemStackHandler.setStacks(itemStacks);
    }

    @Override
    protected Component getDefaultName() {
        return Component.translatable(menuTranslationKey);
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return switch (getMenuType()) {
            case ONE_ROW -> ModChestMenuGenerator.oneRow(id, inventory, this);
            case THREE_ROWS -> ModChestMenuGenerator.threeRows(id, inventory, this);
            case SIX_ROWS -> ModChestMenuGenerator.sixRows(id, inventory, this);
        };
    }

    @Override
    public void startOpen(Player player) {
        if (!this.remove && !player.isSpectator()) {
            this.openersCounter.incrementOpeners(player, this.getLevel(), this.getBlockPos(), this.getBlockState());
        }
    }
    @Override
    public void stopOpen(Player player) {
        if (!this.remove && !player.isSpectator()) {
            this.openersCounter.decrementOpeners(player, this.getLevel(), this.getBlockPos(), this.getBlockState());
        }

    }

    public void recheckOpen() {
        if (!this.remove) {
            this.openersCounter.recheckOpeners(this.getLevel(), this.getBlockPos(), this.getBlockState());
        }

    }

    void updateBlockState(BlockState blockState, boolean b) {
        this.level.setBlock(this.getBlockPos(), blockState.setValue(ModContainerBlock.OPEN, Boolean.valueOf(b)), 3);
    }

    void playSound(BlockState blockState, SoundEvent soundEvent) {
        if (soundEvent == null)
            return;
        Vec3i vec3i = blockState.getValue(ModContainerBlock.FACING).getNormal();
        double d0 = (double) this.worldPosition.getX() + 0.5D + (double) vec3i.getX() / 2.0D;
        double d1 = (double) this.worldPosition.getY() + 0.5D + (double) vec3i.getY() / 2.0D;
        double d2 = (double) this.worldPosition.getZ() + 0.5D + (double) vec3i.getZ() / 2.0D;
        this.level.playSound(null, d0, d1, d2, soundEvent, SoundSource.BLOCKS, 0.5F, this.level.random.nextFloat() * 0.1F + 0.9F);
    }

    public abstract MenuType getMenuType();

    public enum MenuType {
        ONE_ROW(9), THREE_ROWS(27), SIX_ROWS(54);

        public final int slots;

        MenuType(int slots) {
            this.slots = slots;
        }
    }
}