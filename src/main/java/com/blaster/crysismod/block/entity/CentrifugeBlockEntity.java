package com.blaster.crysismod.block.entity;

import com.blaster.crysismod.block.custom.CentrifugeBlock;
import com.blaster.crysismod.inventory.centrifuge.CentrifugeMenu;
import com.blaster.crysismod.recipies.CentrifugeRecipe;
import com.blaster.crysismod.recipies.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CentrifugeBlockEntity extends BlockEntity implements MenuProvider {

    public final ItemStackHandler itemHandler = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    private int progress;

    private boolean running = false;

    public final ContainerData data;
    private LazyOptional<IItemHandler> lazyItemHandler = LazyOptional.empty();
    private CentrifugeRecipe currentRecipe = null;

    public CentrifugeBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.CENTRIFUGE.get(), pos, state);
        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return progress;
            }

            @Override
            public void set(int index, int value) {
                System.out.println("You can't set the Progress on the Centrifuge BlockEntity with ContainerData.set()!");
            }

            @Override
            public int getCount() {
                return 1;
            }
        };
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CentrifugeBlockEntity entity) {
        if (state.getBlock() instanceof CentrifugeBlock) {

            if (!entity.isRunning() && entity.hasRecipe()){
                entity.setRunning(true);
            }

            if (entity.isRunning()) {
                if (!entity.hasRecipe())
                    entity.setRunning(false);
                else if (!entity.isComplete()) {
                    entity.progress++;
                } else {
                    CentrifugeRecipe recipe = entity.getRecipe();

                    if (entity.itemHandler.getStackInSlot(1) != ItemStack.EMPTY)
                        entity.itemHandler.getStackInSlot(1).grow(1);
                    else
                        entity.itemHandler.setStackInSlot(1, recipe.getLeftOutputItem());
                    if (entity.itemHandler.getStackInSlot(2) != ItemStack.EMPTY)
                        entity.itemHandler.getStackInSlot(2).grow(1);
                    else
                        entity.itemHandler.setStackInSlot(2, recipe.getRightOutputItem());

                    entity.itemHandler.getStackInSlot(0).shrink(1);
                    entity.setRunning(false);
                }
            }
        }
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            return lazyItemHandler.cast();
        }
        return super.getCapability(cap, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        lazyItemHandler.invalidate();
    }

    @Override
    public void onLoad() {
        super.onLoad();
        lazyItemHandler = LazyOptional.of(() -> itemHandler);
    }

    @Override
    protected void saveAdditional(CompoundTag nbt) {
        nbt.put("inventory", itemHandler.serializeNBT());
        nbt.putInt("progress", this.getProgress());

        super.saveAdditional(nbt);
    }

    @Override
    public void load(CompoundTag nbt) {
        super.load(nbt);
        itemHandler.deserializeNBT(nbt.getCompound("inventory"));
        setProgress(nbt.getInt("progress"));
    }

    public void drops() {
        SimpleContainer inventory = new SimpleContainer(itemHandler.getSlots());
        for (int i = 0; i < itemHandler.getSlots(); i++) {
            inventory.setItem(i, itemHandler.getStackInSlot(i));
        }
        if (this.level != null)
            Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.centrifuge");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new CentrifugeMenu(id, inventory, this, this.data);
    }

    public boolean hasRecipe() {
        CentrifugeRecipe recipe = getRecipe();
        if (recipe == null)
            return false;
        ItemStack stack = itemHandler.getStackInSlot(1);
        if (stack == ItemStack.EMPTY)
            return true;
        if (stack.getItem() != recipe.getLeftOutputItem().getItem() || stack.getCount() >= stack.getItem().getMaxStackSize(stack))
            return false;
        stack = itemHandler.getStackInSlot(2);
        if (stack == ItemStack.EMPTY)
            return true;
        if (stack.getItem() != recipe.getRightOutputItem().getItem() || stack.getCount() >= stack.getItem().getMaxStackSize(stack))
            return false;
        return true;
    }

    public CentrifugeRecipe getRecipe(){
        if (currentRecipe != null)
            if (this.itemHandler.getStackInSlot(0).getItem() == this.currentRecipe.getInputItem())
                return currentRecipe;
        for (CentrifugeRecipe recipe : ModRecipes.CENTRIFUGE_RECIPES){
            if (this.itemHandler.getStackInSlot(0).getItem() == recipe.getInputItem())
                return recipe;
        }
        return null;
    }

    private boolean isComplete() {
        return (getProgress() >= getRecipe().getTicksLong());
    }

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        setProgress(0);
        this.running = running;
    }

    public int getProgress() {
        if (level != null && level.getBlockState(worldPosition).getBlock() instanceof CentrifugeBlock)
            return progress;
        return 0;
    }

    public void setProgress(int value) {
        if (level != null)
            if (level.getBlockState(worldPosition).getBlock() instanceof CentrifugeBlock)
                progress = value;
    }

}
