package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public class Hud {
    // loops through all the hud elements in NanosuitItem.getProperties().getHudElements(); and calls Render
    public static IGuiOverlay NANOSUIT_HUD = (gui, graphics, partialTick, width, height)->{
        Minecraft instance = Minecraft.getInstance();
		Player player = instance.player;

        if (player == null)
            return;

        if (!NanosuitUtilities.HasANanosuitHelmet(player))
            return;

        NanosuitItem nanosuit = NanosuitUtilities.ForceGetNanosuitHelmet(player);

        for (int i = 0; i < nanosuit.getProperties().getHudElements().size(); i++) {
            nanosuit.getProperties().getHudElements().get(i).render(gui, graphics, partialTick, width, height, player);
        }
    };
}
