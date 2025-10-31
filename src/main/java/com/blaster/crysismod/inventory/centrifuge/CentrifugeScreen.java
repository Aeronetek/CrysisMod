package com.blaster.crysismod.inventory.centrifuge;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.recipies.CentrifugeRecipe;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;

import java.awt.*;

public class CentrifugeScreen extends AbstractContainerScreen<CentrifugeMenu> {

    private static final Texture ATLAS = new Texture(new ResourceLocation(CrysisMod.MODID,"textures/gui/container/centrifuge_screen.png"), 512, 512);
    private static final Texture MENU = ATLAS.createSubImage(0, 0, 175, 165);
    private static final Texture EMPTY_PROGRESS = ATLAS.createSubImage(0, 166, 93, 73);
    private static final Texture FULL_PROGRESS = ATLAS.createSubImage(0, 239, 93, 36);
    private static final Texture COOL_CIRCLE_THINGY = ATLAS.createSubImage(176, 0, 52, 52); // honestly, I don't really even know what it is...
    private Color recipeColor = Color.WHITE;
    private int degrees = 0;

    public CentrifugeScreen(CentrifugeMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        CentrifugeRecipe recipe = menu.getBlockEntity().getRecipe();
        if (recipe != null) {
            recipeColor = new Color((int) Mth.clamp(255 - (255 - recipe.getCoolCircleFadeInColor().getRed())*menu.getProgressPercent(), 0, 255),
                    (int) Mth.clamp(255 - (255 - recipe.getCoolCircleFadeInColor().getGreen())*menu.getProgressPercent(), 0, 255),
                    (int) Mth.clamp(255 - (255 - recipe.getCoolCircleFadeInColor().getBlue())*menu.getProgressPercent(), 0, 255));
            degrees++;
            degrees%=360;
        } else recipeColor = Color.WHITE;

        Graphics2D.draw(graphics.pose(), MENU, x, y, imageWidth, imageHeight);

        renderCoolCircleThingy(graphics, x, y);

        int progressBarWidth = 93;
        int progressBarX = x+42;
        int progressBarHeight = 73;
        int progressBarY = (y + 7);

        Graphics2D.draw(graphics.pose(), EMPTY_PROGRESS, progressBarX, progressBarY, progressBarWidth, progressBarHeight);

        renderProgressBar(graphics, x, y);
    }

    private void renderCoolCircleThingy(GuiGraphics graphics, int x, int y) {
        int coolCircleThingySize = 52;
        int coolCircleThingyX = x + (imageWidth - coolCircleThingySize)/2;
        int coolCircleThingyY = (y + imageHeight/4 - coolCircleThingySize/2);

        Graphics2D.drawRotated(graphics.pose(), COOL_CIRCLE_THINGY, coolCircleThingyX, coolCircleThingyY, coolCircleThingySize, coolCircleThingySize, degrees, coolCircleThingyX+coolCircleThingySize/2, coolCircleThingyY+coolCircleThingySize/2, recipeColor);
    }

    private void renderProgressBar(GuiGraphics graphics, int x, int y) {
        if(menu.isRunning() && menu.getBlockEntity().getRecipe() != null) {
            int progressBarX = x+42;
            int progressBarHeight = 36;
            int progressBarY = (y + 25);

            float maxProgress = menu.getMaxProgress();
            float progress = menu.getProgress();
            int progressBarPhase = 0;
            float maxProgressPerPhase = (maxProgress / 3.0f);

            int u = 0, v = 0, uWidth = FULL_PROGRESS.getCutoutWidth(), vHeight = 0;

            float phaseProgress = (1.0f / maxProgressPerPhase * (progress % (maxProgressPerPhase)));
            progressBarPhase0: {
                if (progress > maxProgressPerPhase) {
                    progressBarPhase++;
                    break progressBarPhase0;
                }
                u = 46;
                uWidth -= 90;
                vHeight += (progressBarHeight * 0.61f) * (phaseProgress);
            }
            if (progressBarPhase == 1){
                progressBarPhase1: {
                    if (progress - maxProgressPerPhase > maxProgressPerPhase) {
                        progressBarPhase++;
                        break progressBarPhase1;
                    }
                    vHeight = (int) (progressBarHeight * 0.61f);
                    u = (int) (46 - 46 * phaseProgress);
                    uWidth -= 90 - 90 * phaseProgress;
                }

            } if (progressBarPhase == 2){

                vHeight = (int) (progressBarHeight*0.61f);
                vHeight += (progressBarHeight/0.39) * (phaseProgress);

            }

            Graphics2D.draw(graphics.pose(), FULL_PROGRESS.createSubImage(u, v, uWidth, vHeight), progressBarX+u, progressBarY+v, uWidth, vHeight, recipeColor);
        }
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, delta);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
