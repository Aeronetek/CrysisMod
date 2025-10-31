package com.blaster.crysismod.ui;

import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.inventory.arsenal.ArsenalScreen;
import com.blaster.crysismod.utilities.ModMath;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.awt.*;

public class RotatingItemDisplay extends AbstractWidget {
    public static final Texture GUN_CONTAINER = ArsenalScreen.ARSENAL_ASSETS.createSubImage(0, 0, 64, 64);

    ItemStack itemStack = ItemStack.EMPTY;
    String itemCountString;
    float rotationSpeed = 0.0f;
    float rotationDegrees = 0.0f;
    boolean rotatingBackToZero = false;

    //===================================================================
    // Initialization / Deinitialization
    //===================================================================

    public RotatingItemDisplay() {
        super(0, 0, 0, 0, Component.literal(""));
    }

    //===================================================================
    // Update
    //===================================================================

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        updateRotation(pPartialTick);

        int x = this.getX();
        int y = this.getY();
        int width = this.getWidth();
        int height = this.getHeight();

        Graphics2D.fillRect(pGuiGraphics, x, y, width, height, ModColors.FadedBlack);


        pGuiGraphics.pose().pushPose();

            RenderSystem.disableDepthTest();

            final float margin = 0.25f;
            final float doubleMargin = margin * 2;
            final float itemX = x + width * margin;
            final float itemY = y + height * margin;
            final float itemWidth = width * (1.f - doubleMargin);
            final float itemHeight = height * (1.f - doubleMargin);

            Graphics2D.renderItem(pGuiGraphics, itemStack, itemX, itemY, 10, itemWidth, itemHeight, 0.f, this.rotationDegrees, 0.f);
            pGuiGraphics.flush();
            RenderSystem.enableDepthTest();

        pGuiGraphics.pose().popPose();

        Graphics2D.draw(pGuiGraphics.pose(), GUN_CONTAINER, x, y, width, height);

        Font font = Minecraft.getInstance().font; {
            pGuiGraphics.drawString(font, itemCountString, (int) (itemX + itemWidth - font.width(itemCountString)), (int) (itemY + itemHeight - font.lineHeight), Color.WHITE.getRGB());
        }
    }

    private void updateRotation(float pPartialTick) {
        if (!this.rotatingBackToZero) {
            this.rotationDegrees += this.rotationSpeed * pPartialTick;

            if (rotationDegrees >= 360)
                this.rotationDegrees -= 360;
            else if (rotationDegrees < 0)
                this.rotationDegrees += 360;

            if (rotationSpeed > 0) {
                this.rotationSpeed -= 10 * pPartialTick;
                if (this.rotationSpeed < 0)
                    this.rotationSpeed = 0;
            } else if (rotationSpeed < 0) {
                this.rotationSpeed += 10 * pPartialTick;
                if (this.rotationSpeed > 0)
                    this.rotationSpeed = 0;
            }
        } else {
            this.rotationDegrees = ModMath.Increment(this.rotationDegrees, 0, Math.max(10, this.rotationDegrees / 4) * pPartialTick);
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    //===================================================================
    // Events
    //===================================================================

    @Override
    public boolean mouseDragged(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {
        if (this.rotatingBackToZero)
            this.rotatingBackToZero = false;
        this.rotationSpeed += pDragX;
        return super.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
    }

    //===================================================================
    // Utility Functions
    //===================================================================

    public boolean contains(double x, double y) {
        if (x < this.getX())
            return false;
        if (y < this.getY())
            return false;
        if (x > this.getX() + this.getWidth())
            return false;
        if (y > this.getY() + this.getHeight())
            return false;
        return true;
    }

    //===================================================================
    // Getters and Setters
    //===================================================================

    public void setItemStack(ItemStack stack) {
        this.itemStack = stack;
        this.itemCountString = String.valueOf(stack.getCount());
        this.rotatingBackToZero = true;
    }
}
