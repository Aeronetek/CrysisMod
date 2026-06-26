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
import org.lwjgl.glfw.GLFW;

import java.awt.*;

public class ErrorDialog extends AbstractWidget {
    public static final int PROCEED_BUTTON_INDEX = 0;
    public static final int CANCEL_BUTTON_INDEX = 1;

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

        final float padding = this.getHeight() * 0.2f;

        if (this.percentOpened < 1.0f || closing) {
            if (closing) {
                this.percentOpened -= (float) (CrysisMod.GetDelta() * 2.f);
                if (this.percentOpened < 0.0f)
                    this.percentOpened = 0.0f;
            } else {
                this.percentOpened += (float) (CrysisMod.GetDelta() * 2.f);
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
                    (int) (y + padding),
                    this.getWidth(),
                    ModColors.MENU_TEXT.getRGB()
            );
            RenderSystem.disableScissor();

            return;
        }

        Graphics2D.fillRect(pGuiGraphics, this.getX(), this.getY(), this.getWidth(), this.getHeight(), ModColors.ERROR_DIALOG_COLOR);
        Graphics2D.drawCenteredXWordWrap(
                pGuiGraphics,
                Minecraft.getInstance().font,
                this.getMessage(),
                (int) (this.getX() + this.getWidth() * 0.5f),
                (int) (this.getY() + padding),
                this.getWidth(),
                ModColors.MENU_TEXT.getRGB()
        );

        final int numberOfButtonsToMoveBy = this.buttons.length - 1;

        final float buttonSpacing = 15;

        float buttonWidth = this.getWidth() * 0.25f;
        float buttonHeight = buttonWidth * 0.1f;
        float buttonX = this.getX()
                + (this.getWidth() * 0.5f)
                - (buttonWidth * numberOfButtonsToMoveBy)
                - (buttonSpacing * numberOfButtonsToMoveBy);
        float buttonY = this.getY() + this.getHeight() - buttonHeight - padding;

        for (NanosuitUpgradeButton button : this.buttons) {
            button.setX((int) buttonX);
            button.setY((int) buttonY);
            button.setWidth((int) buttonWidth);
            button.setHeight((int) buttonHeight);
            buttonX += buttonWidth + buttonSpacing;
            button.renderWidget(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        }

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    NanosuitUpgradeButton getProceedButton() {
        return this.buttons[PROCEED_BUTTON_INDEX];
    }
    NanosuitUpgradeButton getCancelButton() {
        return this.buttons[CANCEL_BUTTON_INDEX];
    }

    public boolean checkKeyForResponse(int pKeyCode) {
        if (this.closing)
            return true;
        if (pKeyCode == GLFW.GLFW_KEY_ENTER) {
            this.getProceedButton().onPress();
            return true;
        }
        if (pKeyCode == GLFW.GLFW_KEY_ESCAPE) {
            this.getCancelButton().onPress();
            return true;
        }
        return false;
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
