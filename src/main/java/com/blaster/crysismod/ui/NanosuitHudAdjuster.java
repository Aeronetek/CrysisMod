package com.blaster.crysismod.ui;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;

import java.util.function.Consumer;

public class NanosuitHudAdjuster extends AbstractWidget {

    public interface Setter {
        void set(float value);
    }
    public interface Completer {
        void complete();
    }

    boolean pressed = false;
    float xPercent = 0;
    float yPercent = 0;
    float widthPercent = 0;
    float xOffset;
    float yOffset;

    Setter setXPercent;
    Setter setYPercent;
    Setter setWidthPercent;
    Completer completer;

    public NanosuitHudAdjuster(
        MutableComponent message,
        float xPercent,
        Setter setXPercent,
        float yPercent,
        Setter setYPercent,
        float widthPercent,
        Setter setWidthPercent,
        Completer completer
    ) {
        super(0, 0, 0, 0, message);

        this.xPercent = xPercent;
        this.yPercent = yPercent;
        this.widthPercent = widthPercent;

        this.setXPercent = setXPercent;
        this.setYPercent = setYPercent;
        this.setWidthPercent = setWidthPercent;

        this.completer = completer;

        this.loadBounds();
    }

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int color = ModColors.MENU_TEXT.getRGB();
        pGuiGraphics.drawCenteredString(
            Minecraft.getInstance().font,
            this.getMessage(),
            (int) (this.getX() + this.getWidth() * 0.5f),
            (int) (this.getY() + this.getHeight() * 0.5f),
            color
        );
        pGuiGraphics.renderOutline(this.getX(), this.getY(), this.getWidth(), this.getHeight(), color);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    public void loadBounds() {
        Minecraft minecraft = Minecraft.getInstance();

        float windowWidth = minecraft.getWindow().getGuiScaledWidth();
        float windowHeight = minecraft.getWindow().getGuiScaledHeight();

        float width = windowWidth * widthPercent;
        float height = width * 0.5f;

        float x = windowWidth - width - (windowWidth * xPercent);
        float y = windowHeight - height - (windowHeight * yPercent);

        this.setX((int) x);
        this.setY((int) y);
        this.setWidth((int) width);
        this.setHeight((int) height);
    }

    private void loadPercentsAfterPositionChange() {
        Minecraft minecraft = Minecraft.getInstance();

        float windowWidth = minecraft.getWindow().getGuiScaledWidth();
        float windowHeight = minecraft.getWindow().getGuiScaledHeight();

        this.xPercent = Mth.clamp(
            1.f - ((this.getX() + this.width) / windowWidth),
            0.0f,
            1.0f
        );
        this.yPercent = Mth.clamp(
            1.f - ((this.getY() + this.height) / windowHeight),
            0.0f,
            1.0f
        );

        this.setXPercent.set(this.xPercent);
        this.setYPercent.set(this.yPercent);
    }

    private void loadPercentsAfterSizeAndPositionChange() {
        Minecraft minecraft = Minecraft.getInstance();

        float windowWidth = minecraft.getWindow().getGuiScaledWidth();
        float windowHeight = minecraft.getWindow().getGuiScaledHeight();

        this.xPercent = Mth.clamp(
            1.f - ((this.getX() + this.width) / windowWidth),
            0.0f,
            1.0f
        );
        this.yPercent = Mth.clamp(
            1.f - ((this.getY() + this.height) / windowHeight),
            0.0f,
            1.0f
        );
        this.widthPercent = Mth.clamp(
            this.getWidth() / windowWidth,
            0.0f,
            1.0f
        );

        this.setXPercent.set(this.xPercent);
        this.setYPercent.set(this.yPercent);
        this.setWidthPercent.set(this.widthPercent);
    }

    private void loadPercentsAfterSizeChange() {
        Minecraft minecraft = Minecraft.getInstance();

        float windowWidth = minecraft.getWindow().getGuiScaledWidth();

        this.widthPercent = Mth.clamp(
            this.getWidth() / windowWidth,
            0.0f,
            1.0f
        );
        this.setWidthPercent.set(this.widthPercent);
    }

    @Override
    public boolean mouseScrolled(double pMouseX, double pMouseY, double pDelta) {
        if (!this.isMouseOver(pMouseX, pMouseY))
            return false;

        pDelta *= 5;

        if (this.width == 10 && pDelta < 0)
            return true;

        if (this.width + pDelta < 10)
            pDelta = 10 - this.width;

        float windowHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();

        this.width = (int) (this.width + pDelta);
        this.height = (int) (this.width * 0.5f);
        this.setY(Mth.clamp(
            (int) (windowHeight - height - (windowHeight * yPercent)),
            0,
            Minecraft.getInstance().getWindow().getGuiScaledHeight() - this.height
        ));
        this.setX(Mth.clamp(
            (int) (this.getX() - (pDelta * 0.5f)),
            0,
            Minecraft.getInstance().getWindow().getGuiScaledWidth() - this.width
        ));

        this.completer.complete();

        this.loadPercentsAfterSizeAndPositionChange();
        return super.mouseScrolled(pMouseX, pMouseY, pDelta);

    }

    @Override
    public void onClick(double pMouseX, double pMouseY) {
        this.pressed = true;
        this.xOffset = (float) (pMouseX - this.getX());
        this.yOffset = (float) (pMouseY - this.getY());
        super.onClick(pMouseX, pMouseY);
    }

    @Override
    public void onRelease(double pMouseX, double pMouseY) {
        if (this.pressed) {
            this.pressed = false;
            this.completer.complete();
        }
        super.onRelease(pMouseX, pMouseY);
    }

    @Override
    public boolean mouseDragged(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {
        if (!this.pressed)
            return false;
        this.setX(Mth.clamp(
            (int) (pMouseX - xOffset),
            0,
            Minecraft.getInstance().getWindow().getGuiScaledWidth() - this.width
        ));
        this.setY(Mth.clamp(
            (int) (pMouseY - yOffset),
            0,
            Minecraft.getInstance().getWindow().getGuiScaledHeight() - this.height
        ));
        this.loadPercentsAfterPositionChange();
        return super.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
    }

}
