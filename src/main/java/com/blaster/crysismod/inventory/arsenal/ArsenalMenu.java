package com.blaster.crysismod.inventory.arsenal;

import com.blaster.crysismod.inventory.ModMenuTypes;
import com.blaster.crysismod.networking.packet.C2S.ArsenalMenuSyncC2SPacket;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;

public class ArsenalMenu extends AbstractContainerMenu {

    //===================================================================
    // Data structures
    //===================================================================

    enum ButtonActions {
        Craft
    }

    //===================================================================
    // Fields
    //===================================================================

    private boolean open = true;
    private final Inventory inventory;
    private final Player player;

    private ArsenalRecipies.Tab recipieTab;
    private int recipieIndex;

    //===================================================================
    // Initialization / Deinitialization
    //===================================================================

    public ArsenalMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        this(id, inv, inv.player.level().getBlockEntity(extraData.readBlockPos()));
    }
    public ArsenalMenu(int id, Inventory inv, BlockEntity entity) {
        super(ModMenuTypes.ARSENAL.get(), id);
        this.inventory = inv;
        this.player = inv.player;
    }

    //===================================================================
    // Network
    //===================================================================

    public void receivePacket(ArsenalMenuSyncC2SPacket packet) {
        this.recipieTab = packet.tab;
        this.recipieIndex = packet.recipieIndex;
    }

    //===================================================================
    // Ui Callbacks
    //===================================================================

    void craft() {
        if (this.recipieTab == null)
            return;
        ArsenalRecipies.Group recipeGroup = ArsenalRecipies.getGroup(this.recipieTab);
        ArsenalRecipies.Recipe recipe = recipeGroup.recipes.get(this.recipieIndex);

        for (ItemStack ingredient : recipe.ingredients) {
            SpendIngredient(this.inventory, ingredient);
        }

        this.inventory.add(recipe.stack.copy());
    }

    private boolean SpendIngredient(NonNullList<ItemStack> items, ItemStack ingredient) {
        for (int i = 0; i < items.size(); i++) {
            ItemStack item = items.get(i);
            if (item.getItem() == ingredient.getItem()) {
                if (item.getCount() > ingredient.getCount()) {
                    item.shrink(ingredient.getCount());
                    return true;
                } else if (item.getCount() == ingredient.getCount()) {
                    items.set(i, ItemStack.EMPTY);
                    return true;
                } else {
                    items.set(i, ItemStack.EMPTY);
                    ingredient.shrink(item.getCount());
                }
            }
        }
        return false;
    }
    private void SpendIngredient(Inventory inventory, ItemStack ingredient) {
        ingredient = ingredient.copy();
        if (SpendIngredient(inventory.items, ingredient))
            return;
        SpendIngredient(inventory.offhand, ingredient);
    }

    @Override
    public boolean clickMenuButton(Player pPlayer, int pId) {
        ArsenalMenu.ButtonActions button = ArsenalMenu.ButtonActions.values()[pId];
        switch (button) {
            case Craft -> this.craft();
        }
        return true;
    }

    //===================================================================
    // Utility Functions
    //===================================================================

    @Override
    public ItemStack quickMoveStack(Player pPlayer, int pIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return this.open;
    }

    //===================================================================
    // Getters and Setters
    //===================================================================

    public Inventory getInventory() {
        return inventory;
    }

    public Player getPlayer() {
        return player;
    }
}
