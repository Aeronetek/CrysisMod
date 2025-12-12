package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.event.GunEvents;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public class ScopeOverlay {

    private static final Texture SCOPE_RESOURCE = new Texture(
            new ResourceLocation(CrysisMod.MODID, "textures/hud/scopes/sniper_scope_overlay.png"), 1062, 1062
    );

    public static final IGuiOverlay SNIPER_SCOPE_OVERLAY = ((gui, graphics, partialTick, width, height) -> {
//        Minecraft instance = Minecraft.getInstance();
//		final Player player = instance.player;
//        if (player != null && GunEvents.UsingPrecisionRifleItem(player) && GunEvents.deleteMegunItem.renderOverlay) {
//
//            if (height < width) {
//                Graphics2D.draw(graphics.pose(), SCOPE_RESOURCE, width / 2.f - height / 2.f, 0, height, height);
//            } else {
//                Graphics2D.draw(graphics.pose(), SCOPE_RESOURCE, 0, height - width, width, width);
//            }
//        }
    });
}
