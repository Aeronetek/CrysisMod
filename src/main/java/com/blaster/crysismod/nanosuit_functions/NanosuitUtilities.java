package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class NanosuitUtilities {

    /*
        sets the Nanosuit of the player
        - Parameters
            - player: the player to attach the suit to
            - nanosuit: the Nanosuit class to attach, (may be null).
     */
    public static void SetNanosuit(Player player, @Nullable Nanosuit nanosuit) {
        ICrysisModPlayer.Cast(player).setNanosuit(nanosuit);
    }
    /*
        returns the Nanosuit of the player, if he is wearing one
                null, if he is not wearing one.
        - Parameter player: the player to retrieve the suit from
     */
    public static @Nullable Nanosuit GetNanosuit(Player player) {
        return ICrysisModPlayer.Cast(player).getNanosuit();
    }
    /*
        returns true if the player has a nanosuit attached
        - Parameter player: the player to check
     */
    public static boolean HasNanosuit(Player player) {
        return ICrysisModPlayer.Cast(player).hasNanosuit();
    }
    /*
    returns true if each of the player's armor slots contains a NanosuitItem
    - Parameter player: the player to check the armor slots of
*/
    public static boolean HasANanosuitArmorSet(@NotNull Player player) {
        if (player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof NanosuitItem headPiece)
            if (player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof NanosuitItem bodyPiece)
                if (player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof NanosuitItem legPieces)
                    if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof NanosuitItem footPieces) {
                        return headPiece.getClass() ==  bodyPiece.getClass() &&
                                legPieces.getClass() ==  footPieces.getClass() &&
                                bodyPiece.getClass() ==  legPieces.getClass();
                    }
        return false;
    }
    /*
        returns true if the player's helmet is a NanosuitItem
        - Parameter player: the player to check the chestplate from
    */
    public static boolean HasANanosuitHelmet(@NotNull Player pPlayer) {
        return pPlayer.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof NanosuitItem;
    }
    /*
        returns true if the player's chestpiece is a NanosuitItem
        - Parameter player: the player to check the chestplate from
     */
    public static boolean HasANanosuitChestplate(@NotNull Player pPlayer) {
        return pPlayer.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof NanosuitItem;
    }
    /*
        returns true if the player's leg piece is a NanosuitItem
        - Parameter player: the player to check the chestplate from
     */
    public static boolean HasANanosuitLeggings(@NotNull Player pPlayer) {
        return pPlayer.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof NanosuitItem;
    }
    /*
        returns true if the player's leg piece is a NanosuitItem
        - Parameter player: the player to check the chestplate from
     */
    public static boolean HasANanosuitBoots(@NotNull Player pPlayer) {
        return pPlayer.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof NanosuitItem;
    }
    /*
        returns the Nanosuit Chestplate item the player is wearing, if he is wearing one.
                null, he is not wearing one.
        - Parameter player: the player to retrieve the chestplate from
     */
    @Nullable
    public static NanosuitItem GetNanosuitChestplate(Player player) {
        if (HasANanosuitChestplate(player)) return (NanosuitItem) player.getItemBySlot(EquipmentSlot.CHEST).getItem();
        else return null;
    }
    /*
        returns the Nanosuit Chestplate item the player is wearing,
                without checking to see if the player is truly wearing one.
        - Note: if you do not know if the player is wearing one, try GetNanosuitChestplate(player) instead, which returns null if the player is not wearing one
        - Note: if you want know if the player is wearing one, try HasNanosuitChestplate(player).
        - Parameter player: the player to retrieve the chestplate from
    */
    public static NanosuitItem ForceGetNanosuitChestplate(Player player) {
        return (NanosuitItem) player.getItemBySlot(EquipmentSlot.CHEST).getItem();
    }
    /*
        returns the ItemStack containing the Nanosuit Chestplate item the player is wearing, if he is wearing one.
                null, he is not wearing one.
        - Parameter player: the player to retrieve the chestplate from
     */
    public static ItemStack GetNanosuitChestItemStack(Player player) {
        if (HasANanosuitChestplate(player)) return player.getItemBySlot(EquipmentSlot.CHEST);
        else return null;
    }

    /*
        returns the ItemStack containing the Nanosuit Chestplate item the player is wearing,
                without checking to see if the player is truly wearing one.
        - Note: if you do not know if the player is wearing one, try GetNanosuitChestplate(player) instead, which returns null if the player is not wearing one
        - Note: if you want know if the player is wearing one, try HasNanosuitChestplate(player).
        - Parameter player: the player to retrieve the chestplate from
     */
    public static ItemStack ForceGetNanosuitChestItemStack(Player player) {
        return player.getItemBySlot(EquipmentSlot.CHEST);
    }

    public static NanosuitItem GetNanosuitHelmet(Player player) {
        if (HasANanosuitHelmet(player)) return (NanosuitItem) player.getItemBySlot(EquipmentSlot.HEAD).getItem();
        return null;
    }
    public static NanosuitItem ForceGetNanosuitHelmet(Player player) {
        return (NanosuitItem) player.getItemBySlot(EquipmentSlot.HEAD).getItem();
    }

    public static ItemStack GetNanosuitHelmetItemStack(Player player) {
        if (HasANanosuitHelmet(player)) return player.getItemBySlot(EquipmentSlot.HEAD);
        return null;
    }
    public static ItemStack ForceGetNanosuitHelmetItemStack(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD);
    }

    /*
        An array of Empty ItemStacks, meant to mitigate heap allocations in calls to GetFullSuit() if the player does not have a suit
    */
    private static final ItemStack[] EMPTY_NANOSUIT = new ItemStack[] {
            ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY
    };
    /*
        returns an ItemStack array containing the Nanosuit Armor items the player is wearing, if he is wearing one.
                an empty array if he is not wearing one.
        - Parameter player: the player to retrieve the chestplate from
     */
    public static ItemStack[] GetFullSuit(Player player) {
        if (HasANanosuitArmorSet(player)) {
            ItemStack[] nanosuit = new ItemStack[4];

            nanosuit[0] = player.getItemBySlot(EquipmentSlot.HEAD);
            nanosuit[1] = player.getItemBySlot(EquipmentSlot.CHEST);
            nanosuit[2] = player.getItemBySlot(EquipmentSlot.LEGS);
            nanosuit[3] = player.getItemBySlot(EquipmentSlot.FEET);

            return nanosuit;
        } else {
            return EMPTY_NANOSUIT;
        }

    }
    /*
        returns an ItemStack array containing the Nanosuit Armor items the player is wearing,
                without checking to see if the player is truly wearing one.
        - Note: if you do not know if the player is wearing one, try GetFullSuit(player) instead, which returns null if the player is not wearing one
        - Note: if you want know if the player is wearing one, try HasANanosuitArmorSet(player).
        - Parameter player: the player to retrieve the chestplate from
    */
    public static ItemStack[] ForceGetFullSuit(Player player) {
        ItemStack[] nanosuit = new ItemStack[4];
            nanosuit[0] = player.getItemBySlot(EquipmentSlot.HEAD);
            nanosuit[1] = player.getItemBySlot(EquipmentSlot.CHEST);
            nanosuit[2] = player.getItemBySlot(EquipmentSlot.LEGS);
            nanosuit[3] = player.getItemBySlot(EquipmentSlot.FEET);
        return nanosuit;
    }

}
