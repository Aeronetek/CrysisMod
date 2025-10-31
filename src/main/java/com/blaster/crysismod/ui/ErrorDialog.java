package com.blaster.crysismod.ui;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.inventory.upgrade_menu.NanosuitUpgradeScreen;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.awt.*;

public class ErrorDialog extends AbstractWidget {
    public static float ButtonWidthPercent = 0.5f;
    public static float ButtonHeightPercent = 0.2f;

    public NanosuitUpgradeButton[] buttons;
    public NanosuitUpgradeScreen parent;
    public float percentOpened = 0.0f;
    public boolean closing = false;

    public ErrorDialog(int pX, int pY, int pWidth, int pHeight, Component pMessage, NanosuitUpgradeScreen screen, NanosuitUpgradeButton... buttons) {
        super(pX, pY, pWidth, pHeight, pMessage);
        this.parent = screen;
        this.buttons = new NanosuitUpgradeButton[buttons.length + 1];

        System.arraycopy(buttons, 0, this.buttons, 0, buttons.length);

        this.buttons[buttons.length] = new NanosuitUpgradeButton(0, 0, 0, 0,  Component.literal("close"), (button)->{
            this.beginClosing();
        });
    }

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        pGuiGraphics.flush();
        pGuiGraphics.setColor(1.0F, 1.0F, 1.0F, this.alpha);
        RenderSystem.enableBlend();

        if (this.percentOpened < 1.0f || closing) {
            if (closing) {
                this.percentOpened -= CrysisMod.getDelta();
                if (this.percentOpened < 0.0f)
                    this.percentOpened = 0.0f;
            } else {
                this.percentOpened += CrysisMod.getDelta();
                if (this.percentOpened > 1.0f)
                    this.percentOpened = 1.0f;
            }
            float y = Mth.lerp(this.percentOpened, this.getY() + (this.getHeight() / 2), this.getY());
            float height = Mth.lerp(this.percentOpened, 0, this.getHeight());

            double scale = Minecraft.getInstance().getWindow().getGuiScale();
            RenderSystem.enableScissor((int) (this.getX() * scale), (int) (y * scale), (int) (this.getWidth() * scale), (int) (height * scale));

            Graphics2D.fillRect(
                    pGuiGraphics,
                    this.getX(),
                    (int) y,
                    this.getWidth(),
                    (int) height,
                    new Color(15, 15, 15, 175)
            );
            Graphics2D.drawCenteredXWordWrap(
                    pGuiGraphics,
                    Minecraft.getInstance().font,
                    this.getMessage(),
                    (int) (this.getX() + this.getWidth() * 0.5f),
                    (int) y,
                    this.getWidth(),
                    ModColors.MenuText.getRGB()
            );
            RenderSystem.disableScissor();

            return;
        }

        Graphics2D.fillRect(pGuiGraphics, this.getX(), this.getY(), this.getWidth(), this.getHeight(), ModColors.ErrorDialogColor);
        Graphics2D.drawCenteredXWordWrap(
                pGuiGraphics,
                Minecraft.getInstance().font,
                this.getMessage(),
                (int) (this.getX() + this.getWidth() * 0.5f),
                this.getY(),
                this.getWidth(),
                ModColors.MenuText.getRGB()
        );

        int numberOfButtonsToMoveBy = this.buttons.length - 1;

        float buttonWidth = this.getWidth() * 0.33f;
        float buttonHeight = buttonWidth * 0.1f;
        float buttonX = this.getX() + (this.getWidth() * 0.5f) - (buttonWidth * 0.5f) - (buttonWidth * 0.5f * numberOfButtonsToMoveBy * 1.1f);
        float buttonY = this.getY() + this.getHeight() - buttonHeight;

        for (NanosuitUpgradeButton button : this.buttons) {
            button.setX((int) buttonX);
            button.setY((int) buttonY);
            button.setWidth((int) buttonWidth);
            button.setHeight((int) buttonHeight);
            buttonX += buttonWidth * 1.1f;
            button.renderWidget(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        }

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    @Override
    public boolean mouseClicked(double pMouseX, double pMouseY, int buttonId) {
        for (NanosuitUpgradeButton button : this.buttons) {
            if (button.mouseClicked(pMouseX, pMouseY, buttonId))
                return true;
        }
        super.mouseClicked(pMouseX, pMouseY, buttonId);
        return true;
    }

    @Override
    public boolean mouseReleased(double pMouseX, double pMouseY, int buttonId) {
        for (NanosuitUpgradeButton button : this.buttons) {
            if (button.mouseReleased(pMouseX, pMouseY, buttonId))
                return true;
        }

        super.mouseReleased(pMouseX, pMouseY, buttonId);
        return true;
    }

    @Override
    public void mouseMoved(double pMouseX, double pMouseY) {
        for (NanosuitUpgradeButton button : this.buttons) {
            button.mouseMoved(pMouseX, pMouseY);
        }

        super.mouseMoved(pMouseX, pMouseY);
    }

    public void beginClosing() {
        this.closing = true;
    }

}
