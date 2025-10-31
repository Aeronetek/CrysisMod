package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class RapidFireGunItem extends GunItem implements IModeSwitchable {

    public RapidFireGunItem(GunProperties properties) {
        super(properties);
        isRapidFire = true;
    }

    @Override
    public void switchMode(ItemStack stack, Player player) {
        isRapidFire = !isRapidFire;
        player.displayClientMessage(Component.literal("Pistol is now in " + (isRapidFire ? "Burst Mode" : "Single Fire Mode")).withStyle(ChatFormatting.AQUA), true);
    }
}
