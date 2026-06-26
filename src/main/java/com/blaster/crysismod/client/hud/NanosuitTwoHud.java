package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.OpenGLTexture;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.config.CrysisModClientConfigs;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import org.joml.Vector2f;

import java.awt.*;

@SuppressWarnings("unused")
public class NanosuitTwoHud {

    private static final Texture VISOR_RESOURCE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_2/nanosuit_2_visor.png"), 528, 528);
    private static final Texture NANOSUIT_2_HUD = new Texture (new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_2/nanosuit_2_hud.png"), 256, 256);

    public static final Texture ENERGY_HOLDER_TEXTURE = NANOSUIT_2_HUD.createSubImage(0, 0, 256, 96);
    private static final Texture ARMOR_SIGNAL_TEXTURE = NANOSUIT_2_HUD.createSubImage(0, 107, 128, 16);
    private static final Texture CLOAK_SIGNAL_TEXTURE = NANOSUIT_2_HUD.createSubImage(144, 103, 112, 20);

    private static boolean HasHelmet(Player player) {
        return NanosuitUtilities.HasANanosuitHelmet(player);
    }

    private static class HexagonOverlay {
        private int width = -1, height = -1;
        public TextureTarget target = null;
        private final ResourceLocation location = new ResourceLocation(CrysisMod.MODID, "hexagonoverlay");

        public void drawHexagon(GuiGraphics graphics, float x, float y, float width, float height, Vector2f center, float dontDrawRadius) {
            float right = x+width;
            float bottom = y+height;

            Color topLeft =
                new Color(
                    1.f, 1.f, 1.f,
                    Mth.clamp(1.f - (dontDrawRadius * 12) / center.distance(x, y), 0.f, 1.f)
                );
            Color topRight =
                new Color(
                    1.f, 1.f, 1.f,
                    Mth.clamp(1.f - (dontDrawRadius * 12) / center.distance(x + width, y), 0.f, 1.f)
                );
            Color bottomLeft =
                new Color(
                    1.f, 1.f, 1.f,
                    Mth.clamp(1.f - (dontDrawRadius * 12) / center.distance(x, y + height), 0.f, 1.f)
                );
            Color bottomRight =
                new Color(
                    1.f, 1.f, 1.f,
                    Mth.clamp(1.f - (dontDrawRadius * 12) / center.distance(x + width, y + height), 0.f, 1.f)
                );

            Graphics2D.draw(graphics.pose(),
                NANOSUIT_2_HUD.createSubImage(0, 240, 16, 16),
                x, y, width, height,
                topLeft,
                topRight,
                bottomLeft,
                bottomRight
            );
        }

        public void drawHexagonOverlay(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height, Player player) {
            if (this.width != width || this.height != height) {
                if (this.target != null)
                    this.target.destroyBuffers();
                this.target = new TextureTarget(width, height, false, false);
                this.width = width;
                this.height = height;

                target.bindWrite(true);

                int hexagonSize = (int) (width * CrysisModClientConfigs.GetNanosuit2HexagonSizeCache());
                int screenHexagonsWide = (width / hexagonSize) / 2 + 2;
                int screenHexagonsHigh = (height / hexagonSize) / 2 + 2;
                Vector2f center = new Vector2f(width / 2f, height / 2f);
                int dontDrawRadius = (int) (screenHexagonsWide * CrysisModClientConfigs.GetNanosuit2HexagonHoleSizeCache());

                Color previous = new Color(1.f, 1.f, 1.f, 0.f);
                Color next = Color.WHITE;

                float halfScreenSize = center.length();

                for (int i = 0; i < screenHexagonsHigh; i++) {
                    float alpha = 0.f;
                    float alphaStep = Math.min(1.f / (screenHexagonsWide - dontDrawRadius), 0.1f);
                    for (int j = dontDrawRadius; j < screenHexagonsWide; j++) {
                        int x = j * hexagonSize;
                        int y = i * hexagonSize;

                        drawFirstSet:
                        {
                            this.drawHexagon(graphics,
                                (center.x - x) - hexagonSize / 2.f,
                                (center.y - y) - hexagonSize / 2.f,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x + x) - hexagonSize / 2.f,
                                (center.y + y) - hexagonSize / 2.f,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x + x) - hexagonSize / 2.f,
                                (center.y - y) - hexagonSize / 2.f,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x - x) - hexagonSize / 2.f,
                                (center.y + y) - hexagonSize / 2.f,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                        }
                        drawSecondSet:
                        {

                            this.drawHexagon(graphics,
                                (center.x - ((j - 1) * hexagonSize)) - hexagonSize,
                                (center.y - y) - hexagonSize,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x + ((j + 1) * hexagonSize)) - hexagonSize,
                                (center.y + y) - hexagonSize,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x + x) - hexagonSize,
                                (center.y - y) - hexagonSize,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );
                            this.drawHexagon(graphics,
                                (center.x - x) - hexagonSize,
                                (center.y + y) - hexagonSize,
                                hexagonSize,
                                hexagonSize,
                                center,
                                dontDrawRadius
                            );


                        }
                    }
                    dontDrawRadius -= (int) (ModMath.sin(i * 5) * 7);
                    dontDrawRadius = Math.max(dontDrawRadius, 0);
                }
                Minecraft.getInstance().getMainRenderTarget().bindWrite(true);
            }
        }

        public void draw(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height, Player player) {
            Graphics2D.draw(
                graphics.pose(), new OpenGLTexture(this.target),
                -width * 0.5f * NanosuitTwoHud.ArmorAnimation,
                -height * 0.5f * NanosuitTwoHud.ArmorAnimation,
                width + width * NanosuitTwoHud.ArmorAnimation,
                height + height * NanosuitTwoHud.ArmorAnimation
            );
        }
    }

    private static final float ARMOR_ANIMATION_END = 2.0f;

    private static float ArmorAnimation = ARMOR_ANIMATION_END;

    private static final HexagonOverlay Overlay = new HexagonOverlay();


    public static final NanosuitHudElement ARMOR_OVERLAY = ((gui, graphics, partialTick, width, height, player) -> {
        if (!CrysisModClientConfigs.IsShowNanosuit2Hexagons())
            return;
        if (player == null)
            return;
        Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
        if (suit != null && suit.getSuitMode() == SuitMode.MAXIMUM_ARMOR) {
            if (NanosuitTwoHud.ArmorAnimation > 0) {
                NanosuitTwoHud.ArmorAnimation -= partialTick * 0.25f;
                if (NanosuitTwoHud.ArmorAnimation < 0)
                    NanosuitTwoHud.ArmorAnimation = 0;
            }
        } else if (NanosuitTwoHud.ArmorAnimation < ARMOR_ANIMATION_END) {
            NanosuitTwoHud.ArmorAnimation += partialTick * 0.25f;
            if (NanosuitTwoHud.ArmorAnimation > ARMOR_ANIMATION_END)
                NanosuitTwoHud.ArmorAnimation = ARMOR_ANIMATION_END;
        }

        if (NanosuitTwoHud.ArmorAnimation < ARMOR_ANIMATION_END){
            Overlay.drawHexagonOverlay(gui, graphics, partialTick, width, height, player);
            Overlay.draw(gui, graphics, partialTick, width, height, player);
        }
    });

    public static final NanosuitHudElement ENERGY_HOLDER = ((gui, graphics, partialTick, width, height, player) -> {
        if (!HasHelmet(player))
            return;

        Nanosuit suit = NanosuitUtilities.GetNanosuit(player);

        int holderWidth = (int) (width * (CrysisModClientConfigs.GetNanosuitEnergyWidthPercentCache()));
        int holderHeight = (int) (holderWidth / 2.66666666667f);

        int holderX = (int) (width - holderWidth - (width * CrysisModClientConfigs.GetNanosuitEnergyXPercentCache()));
        int holderY = (int) (height - holderHeight - (height * CrysisModClientConfigs.GetNanosuitEnergyYPercentCache()));

        EnergyBar: if (suit != null) {
            float percent = suit.getEnergy();

            float energyBarX = (holderX + (holderWidth * (13.0f/256.0f)));
            float energyBarWidth = (holderWidth * (240.0f/256.0f))-(energyBarX-holderX);
            float energyBarY = (holderY + holderHeight * (39.0f/96.0f));
            float energyBarHeight = holderHeight / 3.0f;

            int u = 13;
            int v = 129;
            int uWidth = 220;

            if (percent < 20)
                v+=32;

            if (percent < 100) {
                Graphics2D.fillRect(graphics, energyBarX, energyBarY, energyBarWidth, energyBarHeight, Color.darkGray);
                percent = ModMath.findClosestNumber((int) percent, 5) / 100.0f;

                energyBarX += energyBarWidth - energyBarWidth * percent;
                energyBarWidth *= percent;
                u = (int) (u + (uWidth - (uWidth*percent)));
                uWidth = (int) (uWidth * percent);
            }

            Graphics2D.draw(graphics.pose(), NANOSUIT_2_HUD.createSubImage(u, v, uWidth, 30), energyBarX, energyBarY, energyBarWidth, energyBarHeight);
        }

        EnergyHolder: {
            Graphics2D.draw(graphics.pose(), ENERGY_HOLDER_TEXTURE, holderX, holderY, holderWidth, holderHeight);
        }

        SuitModeSignal: if (suit != null) {
            if (suit.getSuitMode() == SuitMode.MAXIMUM_ARMOR) {
                float signalX = holderX + holderWidth * ( 14.0f / 256.0f);
                float signalY = holderY + holderHeight * ( 73.0f / 93.0f);
                float signalWidth = 128.0f / 256.0f * holderWidth;
                float signalHeight = 16.0f / 93.0f * holderHeight;

                Graphics2D.draw(graphics.pose(), ARMOR_SIGNAL_TEXTURE, (int) signalX, (int) signalY, (int) signalWidth, (int) signalHeight);
            } else if (suit.getSuitMode() == SuitMode.CLOAK_ENGAGED) {
                float signalX = holderX + holderWidth * ( 143.0f / 256.0f);
                float signalY = holderY + holderHeight * ( 69.0f / 93.0f);
                float signalWidth = 112.0f / 256.0f * holderWidth;
                float signalHeight = 20.0f / 93.0f * holderHeight;

                Graphics2D.draw(graphics.pose(), CLOAK_SIGNAL_TEXTURE, (int) signalX, (int) signalY, (int) signalWidth, (int) signalHeight);
            }
        }

    });

    public static final NanosuitHudElement VISOR_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.VISOR && HasHelmet(player)) {
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 0.25F);
            Graphics2D.draw(graphics.pose(), VISOR_RESOURCE, 0, 0, width, height);
        }
    });

}
