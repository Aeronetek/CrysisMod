package com.blaster.crysismod.inventory.centrifuge;

import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.entity.CentrifugeBlockEntity;
import com.blaster.crysismod.inventory.ModMenuTypes;
import com.blaster.crysismod.inventory.slots.UnPlaceableSlot;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.SlotItemHandler;

public class CentrifugeMenu extends AbstractContainerMenu {

    private final CentrifugeBlockEntity blockEntity;
    private final Level level;
    @SuppressWarnings("unused")
    public static int inputSlotX = 81, inputSlotY = 7;
    public static int outPutSlotLeftX = 43, outPutSlotLeftY = 62;
    public static int outPutSlotRightX = 118, outPutSlotRightY = 62;

    public CentrifugeMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        this(id, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()), new SimpleContainerData(2));
    }

    public CentrifugeMenu(int id, Inventory inv, BlockEntity entity, ContainerData data) {
        super(ModMenuTypes.CENTRIFUGE.get(), id);
        checkContainerSize(inv, 3);
        blockEntity = (CentrifugeBlockEntity) entity;
        this.level = inv.player.level();

        addPlayerInventory(inv);
        addPlayerHotbar(inv);

        this.blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER).ifPresent(handler -> {
            this.addSlot(new SlotItemHandler(handler, 0, inputSlotX, inputSlotY));
            this.addSlot(new UnPlaceableSlot(handler, 1, outPutSlotLeftX, outPutSlotLeftY));
            this.addSlot(new UnPlaceableSlot(handler, 2, outPutSlotRightX, outPutSlotRightY));
        });

        addDataSlots(data);
    }



    // The Following code is from a tutorial somewhere: ****************************************************************

    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_COLUMN_COUNT * PLAYER_INVENTORY_ROW_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;
    private static final int VANILLA_FIRST_SLOT_INDEX = 0;
    private static final int BLOCK_ENTITY_INVENTORY_FIRST_SLOT_INDEX = VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT;

    // THIS YOU HAVE TO DEFINE!
    private static final int BLOCK_ENTITY_INVENTORY_SLOT_COUNT = 3;

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        ItemStack sourceStack = sourceSlot.getItem();
        ItemStack copyOfSourceStack = sourceStack.copy();

        // Check if the slot clicked is one of the vanilla container slots
        if (index < VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT) {
            // This is a vanilla container slot so merge the stack into the tile inventory
            if (!moveItemStackTo(sourceStack, BLOCK_ENTITY_INVENTORY_FIRST_SLOT_INDEX, BLOCK_ENTITY_INVENTORY_FIRST_SLOT_INDEX + 1, false)) {
                return ItemStack.EMPTY;  // EMPTY_ITEM
            }
        } else if (index < BLOCK_ENTITY_INVENTORY_FIRST_SLOT_INDEX + BLOCK_ENTITY_INVENTORY_SLOT_COUNT) {
            // This is a TE slot so merge the stack into the players inventory
            if (!moveItemStackTo(sourceStack, VANILLA_FIRST_SLOT_INDEX, VANILLA_FIRST_SLOT_INDEX + VANILLA_SLOT_COUNT, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            System.out.println("Invalid slotIndex:" + index);
            return ItemStack.EMPTY;
        }
        // If stack size == 0 (the entire stack was moved) set slot contents to null
        if (sourceStack.getCount() == 0) {
            sourceSlot.set(ItemStack.EMPTY);
        } else {
            sourceSlot.setChanged();
        }
        sourceSlot.onTake(player, sourceStack);
        return copyOfSourceStack;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(ContainerLevelAccess.create(level, blockEntity.getBlockPos()), player, ModBlocks.CENTRIFUGE.get());
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlot(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    // End of tutorial code: *******************************************************************************************


    public CentrifugeBlockEntity getBlockEntity() {
        return blockEntity;
    }

    public boolean isRunning() {
        return blockEntity.isRunning();
    }

    public float getProgressPercent(){
        if (blockEntity.getRecipe() == null)
            return 0;
        int progress = blockEntity.getProgress();
        int maxProgress = blockEntity.getRecipe().getTicksLong();
        return Mth.clamp((100.0f / maxProgress * progress)/100, 0, 1);
    }

    public int getMaxProgress() {
        if (blockEntity.getRecipe() == null)
            return 0;
        return blockEntity.getRecipe().getTicksLong();
    }
    public int getProgress() {
        return blockEntity.getProgress();
    }
}
