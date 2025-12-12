package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.capabilities.crysismod.CrysisModCapabilityProvider;
import com.blaster.crysismod.capabilities.energy.Energy;
import com.blaster.crysismod.capabilities.energy.EnergyProvider;
import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.EnergySyncS2CPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.*;
import java.util.logging.Logger;

public class NanosuitUtilities {

    private static final HashMap<UUID, Nanosuit> Nanosuits = new HashMap<>();

    public static final float RECHARGE_TIMER_MAX_VALUE = 3.0f;

    public static void useEnergy(Player player, float energyUsed) {
        gainEnergy(player, -energyUsed);
    }

    public static void gainEnergy(Player player, float energyGained) {
        Level level = player.level();
		if (!level.isClientSide) player.getCapability(EnergyProvider.ENERGY).ifPresent((energy) -> {
            energy.addEnergy(energyGained);
            if (player instanceof ServerPlayer server)
                Messages.sendToPlayer(new EnergySyncS2CPacket(energy.getEnergy()), server);
        });
        else Logger.getLogger("NanosuitUtilities.class").warning("trying to set Server Only energy on client");
    }

    public static boolean hasANanosuitArmorSet(Player player) {
        if (player != null) {
            if (player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof NanosuitItem headPiece)
            	if (player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof NanosuitItem bodyPiece)
            		if (player.getItemBySlot(EquipmentSlot.LEGS).getItem() instanceof NanosuitItem legPieces)
            			if (player.getItemBySlot(EquipmentSlot.FEET).getItem() instanceof NanosuitItem footPieces) {
                            return headPiece.getClass() ==  bodyPiece.getClass() &&
                                   legPieces.getClass() ==  footPieces.getClass() &&
                                   bodyPiece.getClass() ==  legPieces.getClass();
            }
        }
        return false;
    }
    public static boolean hasANanosuitHelmet(Player player) {
        if (player != null) {
            return player.getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof NanosuitItem;
        }
        return false;
    }
    public static boolean hasANanosuitChestplate(@NotNull Player player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof NanosuitItem;
    }


    public static void setNanosuit(Player player, @Nullable Nanosuit nanosuit) {
        ICrysisModPlayer.get(player).setNanosuit(nanosuit);
    }
    public static @Nullable Nanosuit getNanosuit(Player player) {
        return ICrysisModPlayer.get(player).getNanosuit();
    }

    public static NanosuitItem getNanosuitChestplate(Player player) {
        if (hasANanosuitArmorSet(player)) return (NanosuitItem) player.getItemBySlot(EquipmentSlot.CHEST).getItem();
        else return null;
    }
    public static ItemStack getNanosuitChestItemStack(Player player) {
        if (hasANanosuitArmorSet(player)) return player.getItemBySlot(EquipmentSlot.CHEST);
        else return null;
    }
    // Make sure you know the player is wearing one
    public static NanosuitItem forceGetNanosuitChestplate(Player player) {
        return (NanosuitItem) player.getItemBySlot(EquipmentSlot.CHEST).getItem();
    }
    // Make sure you know the player is wearing one
    public static ItemStack forceGetNanosuitChestItemStack(Player player) {
        return player.getItemBySlot(EquipmentSlot.CHEST);
    }
    public static boolean hasNanosuit1(Player player) {
        return getNanosuit(player) instanceof NanosuitOne;
    }

    private static final ItemStack[] EMPTY_NANOSUIT = new ItemStack[] {
            ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY
    };

    public static ItemStack[] getFullSuit(Player player) {
        if (hasANanosuitArmorSet(player)) {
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
    public static ItemStack[] forceGetFullSuit(Player player) {
        ItemStack[] nanosuit = new ItemStack[4];
            nanosuit[0] = player.getItemBySlot(EquipmentSlot.HEAD);
            nanosuit[1] = player.getItemBySlot(EquipmentSlot.CHEST);
            nanosuit[2] = player.getItemBySlot(EquipmentSlot.LEGS);
            nanosuit[3] = player.getItemBySlot(EquipmentSlot.FEET);
        return nanosuit;
    }

	public static float getEnergy(Player player) {
        if (player.level().isClientSide && CrysisMod.getProxy().isMainClientPlayer(player))
            return ClientEnergyData.getEnergy();
        else
            return getEnergyServer(player);
    }
    public static float getEnergyServer(Player player) {
		Optional<Energy> capability = player.getCapability(EnergyProvider.ENERGY).resolve();
        return capability.map(Energy::getEnergy).orElse(0F);
    }

    public static void setRechargeTimer(Player player) {
        setRechargeTimer(player, RECHARGE_TIMER_MAX_VALUE);
    }

    public static void setRechargeTimer(Player player, float amount) {
        Level level = player.level();
		if (!level.isClientSide) {
            player.getCapability(CrysisModCapabilityProvider.VALUES).ifPresent(crysisModCapability -> crysisModCapability.setRechargeTimer(amount));
        }
    }

    public static void setFallDistance(Player player, int fallDistance) {
        Level level = player.level();
		if (!level.isClientSide) {
            player.getCapability(CrysisModCapabilityProvider.VALUES).ifPresent(crysisModCapability -> {
                crysisModCapability.setFallDistance(fallDistance);
            });
        }
    }
}
