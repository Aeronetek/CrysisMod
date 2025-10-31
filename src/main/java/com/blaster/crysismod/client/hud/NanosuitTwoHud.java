package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.client.render.screen.OpenGLTexture;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.config.CrysisModClientConfigs;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.utilities.ModMath;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.gui.overlay.ForgeGui;

import java.awt.*;

import static com.blaster.crysismod.client.Data.PlayerData.getMode;

@SuppressWarnings("unused")
public class NanosuitTwoHud {

    private static final Texture VISOR_RESOURCE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_2/nanosuit_2_visor.png"), 528, 528);
    private static final Texture NANOSUIT_2_HUD = new Texture (new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_2/nanosuit_2_hud.png"), 256, 256);

    public static final Texture ENERGY_HOLDER_TEXTURE = NANOSUIT_2_HUD.createSubImage(0, 0, 256, 96);
    private static final Texture ARMOR_SIGNAL_TEXTURE = NANOSUIT_2_HUD.createSubImage(0, 107, 128, 16);
    private static final Texture CLOAK_SIGNAL_TEXTURE = NANOSUIT_2_HUD.createSubImage(144, 103, 112, 20);

    private static boolean hasHelmet(Player player) {
        return NanosuitUtilities.hasANanosuitHelmet(player);
    }

    private static class HexagonOverlay {
        private int width = -1, height = -1;
        public TextureTarget target = null;
        private final ResourceLocation location = new ResourceLocation(CrysisMod.MODID, "hexagonoverlay");

        public void drawHexagonOverlay(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height, Player player) {
            if (this.width != width || this.height != height) {
                if (this.target != null)
                    this.target.destroyBuffers();
                this.target = new TextureTarget(width, height, false, false);
                this.width = width;
                this.height = height;

                target.bindWrite(true);

                int hexagonSize = (int) (width * CrysisModClientConfigs.NANOSUIT_2_HEXAGON_SIZE.get());
                int screenHexagonsWide = (width / hexagonSize) / 2 + 2;
                int screenHexagonsHigh = (height / hexagonSize) / 2 + 2;
                Vec2 center = new Vec2(width / 2f, height / 2f);
                int dontDrawRadius = (int) (screenHexagonsWide * CrysisModClientConfigs.NANOSUIT_2_HEXAGON_HOLE_SIZE.get());

                for (int i = 0; i < screenHexagonsHigh; i++) {
                    for (int j = dontDrawRadius; j < screenHexagonsWide; j++) {
                        drawFirstSet:
                        {
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x - (j * hexagonSize)) - hexagonSize / 2,
                                    ((int) center.y - (i * hexagonSize)) - hexagonSize / 2,
                                    hexagonSize,
                                    hexagonSize
                            );
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x + (j * hexagonSize)) - hexagonSize / 2,
                                    ((int) center.y + (i * hexagonSize)) - hexagonSize / 2,
                                    hexagonSize,
                                    hexagonSize
                            );
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x + (j * hexagonSize)) - hexagonSize / 2,
                                    ((int) center.y - (i * hexagonSize)) - hexagonSize / 2,
                                    hexagonSize,
                                    hexagonSize
                            );
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x - (j * hexagonSize)) - hexagonSize / 2,
                                    ((int) center.y + (i * hexagonSize)) - hexagonSize / 2,
                                    hexagonSize,
                                    hexagonSize
                            );
                        }
                        drawSecondSet:
                        {

                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x - ((j - 1) * hexagonSize)) - hexagonSize,
                                    ((int) center.y - ((i) * hexagonSize)) - hexagonSize,
                                    hexagonSize,
                                    hexagonSize
                            );
                            if (j != screenHexagonsWide) {
                                Graphics2D.draw(graphics.pose(),
                                        NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                        ((int) center.x + ((j + 1) * hexagonSize)) - hexagonSize,
                                        ((int) center.y + ((i) * hexagonSize)) - hexagonSize,
                                        hexagonSize,
                                        hexagonSize
                                );
                            }
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x + (j * hexagonSize)) - hexagonSize,
                                    ((int) center.y - (i * hexagonSize)) - hexagonSize,
                                    hexagonSize,
                                    hexagonSize
                            );
                            Graphics2D.draw(graphics.pose(),
                                    NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                                    ((int) center.x - (j * hexagonSize)) - hexagonSize,
                                    ((int) center.y + (i * hexagonSize)) - hexagonSize,
                                    hexagonSize,
                                    hexagonSize
                            );


                        }
                    }
                    dontDrawRadius -= ModMath.sin(i * 5) * 7;
                    dontDrawRadius = Math.max(dontDrawRadius, 0);
                }
                Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
            }
        }

        public void draw(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height, Player player) {
            Graphics2D.draw(graphics.pose(), new OpenGLTexture(this.target), 0, 0, width, height);
        }
    }
    private static final HexagonOverlay overlay = new HexagonOverlay();

    public static final NanosuitHudElement ARMOR_OVERLAY = ((gui, graphics, partialTick, width, height, player) -> {
        if (!CrysisModClientConfigs.SHOW_NANOSUIT_2_HEXAGONS.get())
            return;
        if (player == null)
            return;
        if (hasHelmet(player) && getMode(player) == SuitMode.MAXIMUM_ARMOR) {
            overlay.drawHexagonOverlay(gui, graphics, partialTick, width, height, player);
            overlay.draw(gui, graphics, partialTick, width, height, player);
        }
    });

    public static final NanosuitHudElement ENERGY_HOLDER = ((gui, graphics, partialTick, width, height, player) -> {
        if (!hasHelmet(player))
            return;

        int holderX = (int) (width - (width * 0.35));
        int holderY = (int) (height - (height * 0.25));
        int holderWidth = (int) (width * 0.30);
        int holderHeight = height / 6;

        EnergyBar: {
            float percent = ClientEnergyData.getEnergy();

            float EnergyBarX = (holderX + (holderWidth * (13.0f/256.0f)));
            float EnergyBarWidth = (holderWidth * (240.0f/256.0f))-(EnergyBarX-holderX);
            float EnergyBarY = (holderY + holderHeight * (39.0f/96.0f));
            float EnergyBarHeight = holderHeight / 3.0f;

            int u = 13;
            int v = 129;
            int uWidth = 220;

            if (percent < 20)
                v+=32;

            if (percent < 100) {
                Graphics2D.fillRect(graphics, EnergyBarX, EnergyBarY, EnergyBarWidth, EnergyBarHeight, Color.darkGray);
                percent = ModMath.findClosestNumber((int) percent, 5)/100.0f;

                EnergyBarX += EnergyBarWidth - EnergyBarWidth * percent;
                EnergyBarWidth *= percent;
                u += uWidth - (uWidth*percent);
                uWidth*=percent;
            }

            Graphics2D.draw(graphics.pose(), NANOSUIT_2_HUD.createSubImage(u, v, uWidth, 30), EnergyBarX, EnergyBarY, EnergyBarWidth, EnergyBarHeight);
        }

        EnergyHolder: {
            Graphics2D.draw(graphics.pose(), ENERGY_HOLDER_TEXTURE, holderX, holderY, holderWidth, holderHeight);
        }

        SuitModeSignal: {
            if (getMode(player) == SuitMode.MAXIMUM_ARMOR) {

                float signalX = holderX + holderWidth * ( 14.0f / 256.0f);
                float signalY = holderY + holderHeight * ( 73.0f / 93.0f);
                float signalWidth = 128.0f / 256.0f * holderWidth;
                float signalHeight = 16.0f / 93.0f * holderHeight;

                Graphics2D.draw(graphics.pose(), ARMOR_SIGNAL_TEXTURE, (int) signalX, (int) signalY, (int) signalWidth, (int) signalHeight);
            } else if (getMode(player) == SuitMode.CLOAK_ENGAGED) {
                float signalX = holderX + holderWidth * ( 143.0f / 256.0f);
                float signalY = holderY + holderHeight * ( 69.0f / 93.0f);
                float signalWidth = 112.0f / 256.0f * holderWidth;
                float signalHeight = 20.0f / 93.0f * holderHeight;

                Graphics2D.draw(graphics.pose(), CLOAK_SIGNAL_TEXTURE, (int) signalX, (int) signalY, (int) signalWidth, (int) signalHeight);
            }
        }

    });

    public static final NanosuitHudElement VISOR_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.VISOR && hasHelmet(player)) {
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 0.25F);
            Graphics2D.draw(graphics.pose(), VISOR_RESOURCE, 0, 0, width, height);
        }
    });

}
