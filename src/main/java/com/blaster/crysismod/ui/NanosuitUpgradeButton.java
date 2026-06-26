package com.blaster.crysismod.ui;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.awt.*;

public class NanosuitUpgradeButton extends Button {
    private static final Texture UPGRADE_MENU_BUTTON_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_menu_button.png"), 512, 192);

    private boolean pressed = false;
    private Color color = new Color(1.0F, 1.0F, 1.0F, this.alpha);

    public NanosuitUpgradeButton(int x, int y, int width, int height, Component Text, OnPress onPress) {
        super(x, y, width, height, Text, onPress, Button.DEFAULT_NARRATION);
    }

    protected void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        graphics.setColor(1.0F, 1.0F, 1.0F, this.alpha);
        RenderSystem.enableBlend();

        isHovered = this.isMouseOver(mouseX, mouseY);

        Graphics2D.draw(graphics.pose(),
            UPGRADE_MENU_BUTTON_TEXTURE.createSubImage(
                    0, // u
                    getTextureY(), // v
                    512, // uWidth
                    64 // vHeight
            ),
            this.getX(), // x
            this.getY(), // y
            getWidth(), // width
            getHeight(), // height
            this.color
        );

        int color = getFGColor();
        this.renderString(graphics, minecraft.font, color | Mth.ceil(this.alpha * 255.0F) << 24);
    }

    private int getTextureY() {
        int i = 0;
        if (this.pressed) {
            i = 2;
        } else if (this.isHovered()) {
            i = 1;
        }

        return i * 64;
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (button == 0)
            if (this.isMouseOver(x, y))
                this.pressed = true;
        return super.mouseClicked(x, y, button);
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (button == 0)
            this.pressed = false;
        return super.mouseReleased(x, y, button);
    }

    @Override
    public void setAlpha(float pAlpha) {
        this.color = new Color(1.f, 1.f, 1.f, pAlpha);
        super.setAlpha(pAlpha);
    }
}
