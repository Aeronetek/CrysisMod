package com.blaster.crysismod.inventory.upgrade_menu;

import com.blaster.crysismod.inventory.ModMenuTypes;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import com.blaster.crysismod.networking.packet.C2S.NanosuitUpgradeMenuSyncC2SPacket;
import com.blaster.crysismod.ui.NanosuitUpgradeButton;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;

import java.util.Map;
import java.util.logging.Logger;

public class NanosuitUpgradeMenu extends AbstractContainerMenu {

    public enum ButtonActions {
        Unlock,
        Enable,
        Disable
    }

    private NanosuitUpgradeScreen screen;
    private final Player player;
    private final Level level;

    public int selectedItem = -1;
    public int selectedUpgradeIndex = -1;
    public NanosuitArmorUpgrade armorUpgrade = null;
    public NanosuitUpgradeScreen.UpgradePage currentPage = NanosuitUpgradeScreen.UpgradePage.Suit;
    public boolean unlockConflicingUpgrades = false;

    public NanosuitUpgradeMenu(int id, Inventory inv, FriendlyByteBuf buf) {
        this(id, inv);
    }

    public NanosuitUpgradeMenu(int id, Inventory inv) {
        super(ModMenuTypes.NANOSUIT_UPGRADE_MENU.get(), id);
        checkContainerSize(inv, 3);
        this.player = inv.player;
        this.level = inv.player.level();
    }

    @Override
    public void removed(Player pPlayer) {
        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
        if (nanosuit != null)
            nanosuit.upgradeMenuClosedBothSides();
        super.removed(pPlayer);
    }

    //===================================================================
    // Network
    //===================================================================

    public void receivePacket(NanosuitUpgradeMenuSyncC2SPacket packet) {
        this.currentPage = packet.currentPage;
        this.selectedItem = packet.selectedItem;
        this.selectedUpgradeIndex = packet.selectedUpgradeIndex;
        this.unlockConflicingUpgrades = packet.unlockConflicingUpgrades;

        if (this.currentPage == NanosuitUpgradeScreen.UpgradePage.Armor) {
            this.armorUpgrade = packet.armorUpgrade;
        }
    }

    //===================================================================
    // Client Functions
    //===================================================================

    private void trySetScreenFlashing(NanosuitUpgradeScreen.UpgradeResult result) {
        if (this.screen != null) {
            this.screen.setScreenFlash(result);
        }
    }
    private void trySetScreenAndCatalystFlashing(NanosuitUpgradeScreen.UpgradeResult result) {
        if (this.screen != null) {
            this.screen.setCatalystCountFlashing(result);
            this.screen.setScreenFlash(result);
        }
    }

    //===================================================================
    // Server Functions
    //===================================================================

    public boolean trySpendNanocatalystBothSides(Player player, int price) {
        int nanoCatalystItemCount = this.getNanoCatalystItemCount(player);

        if (nanoCatalystItemCount < price) {
            this.trySetScreenAndCatalystFlashing(NanosuitUpgradeScreen.UpgradeResult.Failure);
            return false;
        }

        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if (itemStack.is(ModItems.NANO_CATALYST.get())) {
                if (itemStack.getCount() >= price) {
                    itemStack.shrink(price);
                    break;
                } else { // itemStack.getCount() < price
                    price -= itemStack.getCount();
                    itemStack.shrink(itemStack.getCount());
                }
            }
        }
        return true;
    }

    //===================================================================
    // Ui Callbacks
    //===================================================================

    @Override
    public boolean clickMenuButton(Player pPlayer, int pId) {
        ButtonActions button = ButtonActions.values()[pId];
        switch (button) {
            case Unlock -> this.unlockUpgradeBothSides();
            case Enable -> this.setUpgradeEnabledBothSides(true);
            case Disable -> this.setUpgradeEnabledBothSides(false);
        }
        return true;
    }

    public void unlockUpgradeBothSides() {
        Player player = this.player;

        if (!NanosuitUtilities.HasANanosuitArmorSet(this.player)) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            return;
        }

        ItemStack[] nanosuit = NanosuitUtilities.GetFullSuit(player);

        if (this.selectedItem == -1) return;

        ItemStack stack = nanosuit[this.selectedItem];
        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (this.currentPage == NanosuitUpgradeScreen.UpgradePage.Suit) {

            if (item.isSuitUpgradeUnlocked(stack, this.selectedUpgradeIndex))
                return;

            // calculate if the player has enough nanoCatalysts to purchase the upgrade
            int price = item.getUpgrades()[this.selectedUpgradeIndex].getPrice();

            if (!this.trySpendNanocatalystBothSides(player, price))
                return;

            item.unlockSuitUpgradeBothSides(player, stack, item.getEquipmentSlot(), this.selectedUpgradeIndex);

        } else {
            if (this.armorUpgrade == null)
                return;

            if (this.armorUpgrade.isUnlocked(stack))
                return;

            String conflicts = this.getConflicts(stack, armorUpgrade.upgrade);
            if (!conflicts.isEmpty()) {
                if (this.screen != null && !this.unlockConflicingUpgrades) {
                    this.screen.openErrorDialog("are you sure that you want to unlock the upgrade " + armorUpgrade.upgrade.getFullname(armorUpgrade.upgrade.getMaxLevel()).getString() + "? the following incompatible upgrades are currently enabled on this suit: " + conflicts + ". The upgrade will be unlocked but not enabled until the conflicts are resolved.",
                    new NanosuitUpgradeButton(0, 0, 0, 0, Component.literal("Proceed"), (button)->{
                        this.screen.unlockUpgrade(null, true);
                        this.screen.errorDialog.beginClosing();
                    }));
                }
                if (this.unlockConflicingUpgrades) {
                    // calculate if the player has enough nanoCatalysts to purchase the upgrade
                    int price = this.armorUpgrade.getPrice();

                    if (!this.trySpendNanocatalystBothSides(player, price))
                        return;

                    this.armorUpgrade.unlockArmorUpgradeClient(player, stack, item.getEquipmentSlot(), true);
                } else {
                    return;
                }
            } else {
                // calculate if the player has enough nanoCatalysts to purchase the upgrade
                int price = this.armorUpgrade.getPrice();

                if (!this.trySpendNanocatalystBothSides(player, price))
                    return;

                this.armorUpgrade.unlockArmorUpgradeClient(player, stack, item.getEquipmentSlot(), false);
            }
        }

        this.player.level().playSound(
                player,
                player, // entity location where the sound should be played
                item.getMaterial().getEquipSound(), // the sound to play
                SoundSource.PLAYERS, // what setting in options will control this sound
                2.0f, // volume
                1.0f // pitch
        );
        this.trySetScreenAndCatalystFlashing(NanosuitUpgradeScreen.UpgradeResult.Success);
    }

    public void setUpgradeEnabledBothSides(boolean enabled) {

        Player player = this.player;

        if (!NanosuitUtilities.HasANanosuitArmorSet(this.player)) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            return;
        }

        if (this.selectedItem == -1)
            return;

        ItemStack[] nanosuit = NanosuitUtilities.GetFullSuit(player);
        ItemStack stack = nanosuit[this.selectedItem];

        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (armorUpgrade != null) {
            if (!this.setArmorUpgradeEnabled(enabled, stack))
                return; // failed, conflicts I guess.
        } else {
            item.setUpgradeEnabledBothSides(
                player,
                stack, // item stack containing the nanosuit item
                item.getEquipmentSlot(), // the equipment slot contained thereby
                this.selectedUpgradeIndex, // the index of which upgrade is selected
                enabled // boolean telling the game whether to enable or disable it
            );
        }

        this.player.level().playSound(
                player,
                player, // entity location where the sound should be played
                item.getMaterial().getEquipSound(), // the sound to play
                SoundSource.PLAYERS, // what setting in options will control this sound
                2.0f, // volume
                1.0f // pitch
        );

        this.trySetScreenFlashing(
            enabled ? NanosuitUpgradeScreen.UpgradeResult.Success : NanosuitUpgradeScreen.UpgradeResult.Disable
        );
    }

    private boolean setArmorUpgradeEnabled(boolean enabled, ItemStack stack) {
        if (!enabled) {
            armorUpgrade.onDisable(stack);
        } else {
            String conflicts = this.getConflicts(stack, armorUpgrade.upgrade);
            if (conflicts.isEmpty())
                armorUpgrade.onEnable(stack);
            else {
                if (this.screen != null)
                    this.screen.openErrorDialog("could not enable upgrade " + armorUpgrade.upgrade.getFullname(armorUpgrade.upgrade.getMaxLevel()).getString() + " because the following incompatible upgrades were enabled: " + conflicts);

                return false;
            }
        }
        return true;
    }

    /*public void disableUpgradeBothSides() {

        Player player = this.player;

        if (!NanosuitUtilities.HasANanosuitArmorSet(this.player)) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            return;
        }

        if (this.selectedItem == -1)
            return;

        ItemStack[] nanosuit = NanosuitUtilities.GetFullSuit(player);
        ItemStack stack = nanosuit[this.selectedItem];

        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (armorUpgrade != null) {
            armorUpgrade.onDisable(stack);
        } else {

            item.setUpgradeEnabledBothSides(
                    player,
                    stack, // item stack containing the nanosuit item
                    item.getEquipmentSlot(), // the equipment slot contained thereby
                    this.selectedUpgradeIndex, // the index of which upgrade is selected
                    false // boolean telling the game whether to enable or disable it
            );

        }

        this.player.level().playSound(
                player,
                player, // entity location where the sound should be played
                item.getMaterial().getEquipSound(), // the sound to play
                SoundSource.PLAYERS, // what setting in options will control this sound
                2.0f, // volume
                1.0f // pitch
        );

        this.trySetScreenFlashing(NanosuitUpgradeScreen.UpgradeResult.Disable);
    }*/

    /*
    public void enableUpgradeBothSides() {

        Player player = this.player;

        if (!NanosuitUtilities.HasANanosuitArmorSet(this.player)) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            return;
        }

        if (this.selectedItem == -1) return;

        ItemStack[] nanosuit = NanosuitUtilities.GetFullSuit(player);
        ItemStack stack = nanosuit[this.selectedItem];

        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (armorUpgrade != null) {
            String conflicts = this.getConflicts(stack, armorUpgrade.upgrade);
            if (conflicts.isEmpty())
                armorUpgrade.onEnable(stack);
            else {
                if (this.screen != null)
                    this.screen.openErrorDialog("could not unlock upgrade " + armorUpgrade.upgrade.getFullname(armorUpgrade.upgrade.getMaxLevel()).getString() + " because the following incompatible upgrades were enabled: " + conflicts);

                return;
            }
        } else {
            item.setUpgradeEnabledBothSides(
                    player,
                    stack, // item stack containing the nanosuit item
                    item.getEquipmentSlot(), // the equipment slot contained thereby
                    this.selectedUpgradeIndex, // the index of which upgrade is selected
                    true // boolean telling the game whether to enable or disable it
            );
        }

        this.player.level().playSound(
                player,
                player, // entity location where the sound should be played
                item.getMaterial().getEquipSound(), // the sound to play
                SoundSource.PLAYERS, // what setting in options will control this sound
                2.0f, // volume
                1.0f // pitch
        );
        this.trySetScreenFlashing(NanosuitUpgradeScreen.UpgradeResult.Success);
    }
*/

    //===================================================================
    // Utility Functions
    //===================================================================

    private String getConflicts(ItemStack stack, Enchantment upgrade) {
        StringBuilder conflicts = new StringBuilder();
        int numberOfDetectedConflicts = 0;
        Map<Enchantment, Integer> upgrades = EnchantmentHelper.getEnchantments(stack);
        for (Enchantment other : upgrades.keySet()) {
            if (!upgrade.isCompatibleWith(other)) {
                numberOfDetectedConflicts++;
                if (numberOfDetectedConflicts == 1) {
                    conflicts.append(other.getFullname(other.getMaxLevel()).getString());
                } else if (numberOfDetectedConflicts == 2) {
                    conflicts.insert(0, other.getFullname(other.getMaxLevel()).getString() + ", and ");
                } else {
                    conflicts.insert(0, other.getFullname(other.getMaxLevel()).getString() + ", ");
                }
            }
        }
        return conflicts.toString();
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot sourceSlot = slots.get(index);
        if (!sourceSlot.hasItem()) return ItemStack.EMPTY;  //EMPTY_ITEM
        return sourceSlot.getItem();
    }

    public int getNanoCatalystItemCount(Player player) {
        int nanoCatalystItemCount = 0;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack itemStack = player.getInventory().getItem(i);
            if (itemStack.is(ModItems.NANO_CATALYST.get())) {
                nanoCatalystItemCount += itemStack.getCount();
            }
        }
        return nanoCatalystItemCount;
    }

    //===================================================================
    // Getters and Setters
    //===================================================================

    public Player getPlayer() {
        return player;
    }

    public Level getLevel() {
        return level;
    }

    public void setScreen(NanosuitUpgradeScreen screen) {
        this.screen = screen;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

}
