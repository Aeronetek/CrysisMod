package com.blaster.crysismod.item.interfaces;

import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.ItemSwitchModeC2SPacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface IModeSwitchable {
    default void switchModeFromClient(ItemStack stack, Player player) {
        Messages.sendToServer(new ItemSwitchModeC2SPacket());
        switchMode(stack, player);
    }

    void switchMode(ItemStack stack, Player player);
}
