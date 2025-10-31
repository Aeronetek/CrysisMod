package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.effect.ModEffects;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

import java.util.Objects;

public class FlashBangScreen {

    private static final ResourceLocation FLASH_RESOURCE = new ResourceLocation(CrysisMod.MODID,
            "textures/hud/flash/flash.png");

    public static final IGuiOverlay FLASH_OVERLAY = ((gui, graphics, partialTick, width, height) -> {
        Minecraft instance = Minecraft.getInstance();
		Player player = instance.player;
        if (player != null && player.hasEffect(ModEffects.FLASH.get())) {
            int duration = player.getEffect(ModEffects.FLASH.get()).getDuration();
                RenderSystem.setShader(GameRenderer::getPositionTexShader);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, duration < 40 ? 1.0f / (40f / (duration + 0.00001f)) : 1.0f);
                RenderSystem.setShaderTexture(0, FLASH_RESOURCE);
                graphics.blit(FLASH_RESOURCE, 0, 0, width, height, width, height, width, height);
        }
    });
}
