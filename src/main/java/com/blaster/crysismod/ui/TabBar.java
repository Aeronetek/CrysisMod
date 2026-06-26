package com.blaster.crysismod.ui;

import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.CommonInputs;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import oshi.util.tuples.Pair;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class TabBar<T> extends AbstractWidget {
    //===================================================================
    // Nested Classes
    //===================================================================

    public interface OnOpenTab<T> {
        void open(T tab);
    }

    //===================================================================
    // Fields
    //===================================================================

    private ArrayList<Pair<T, Component>> tabs = new ArrayList<>();
    private OnOpenTab<T> openTab;
    private int selectedIndex = 0;

    //===================================================================
    // Initialization / Deinitialization
    //===================================================================

    public TabBar(OnOpenTab<T> openTab) {
        super(0, 0, 0, 0, Component.literal(""));
        this.openTab = openTab;
    }

    //===================================================================
    // Update
    //===================================================================

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int x = this.getX();
        int y = this.getY();
        int width = this.width / this.tabs.size();
        int height = this.height;

        if (this.active)
            Graphics2D.drawRect(pGuiGraphics, x, y, this.width, height, Color.WHITE);

        for (int i = 0; i < tabs.size(); i++) {
            Pair<T, Component> tab = tabs.get(i);
            Graphics2D.drawRect(pGuiGraphics, x, y, width, height, i == selectedIndex ? Color.WHITE : Color.GRAY);
            Graphics2D.fillRect(pGuiGraphics, x, y, width, height, ModColors.FADED_BLACK);
            pGuiGraphics.drawCenteredString(Minecraft.getInstance().font, tab.getB(), x + (int) (width * 0.5f), y + (int) (height * 0.25f), ModColors.MENU_TEXT.getRGB());
            x += width;
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    //===================================================================
    // Utility Functions
    //===================================================================

    public void addTab(T tab, MutableComponent component) {
        tabs.add(new Pair<>(tab, component));
    }

    private void openSelectedTab() {
        this.openTab.open(tabs.get(this.selectedIndex).getA());
    }

    //===================================================================
    // Events
    //===================================================================

    public void onClick(double pMouseX, double pMouseY) {
        float x = this.getX();
        float width = (float) this.getWidth() / (float) tabs.size();

        this.selectedIndex = (int) ((pMouseX - x) / width);

        openSelectedTab();
    }

    /**
     * Called when a keyboard key is pressed within the GUI element.
     * <p>
     * @return {@code true} if the event is consumed, {@code false} otherwise.
     * @param pKeyCode the key code of the pressed key.
     * @param pScanCode the scan code of the pressed key.
     * @param pModifiers the keyboard modifiers.
     */
    public boolean keyPressed(int pKeyCode, int pScanCode, int pModifiers) {
        if (this.active && this.visible) {
            if (CommonInputs.selected(pKeyCode)) {
                this.playDownSound(Minecraft.getInstance().getSoundManager());
                return true;
            } else if (pKeyCode == KeyEvent.VK_LEFT){
                if (this.selectedIndex > 0) {
                    this.selectedIndex--;
                    openSelectedTab();
                }
                return true;
            } else if (pKeyCode == KeyEvent.VK_RIGHT){
                if (this.selectedIndex < this.tabs.size() - 1) {
                    this.selectedIndex++;
                    openSelectedTab();
                }
                return true;
            } else if (pKeyCode == KeyEvent.VK_UP){
                if (this.selectedIndex > 0) {
                    this.selectedIndex = 0;
                    openSelectedTab();
                }
                return true;
            } else if (pKeyCode == KeyEvent.VK_DOWN){
                if (this.selectedIndex < this.tabs.size() - 1) {
                    this.selectedIndex = this.tabs.size() - 1;
                    openSelectedTab();
                }
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    //===================================================================
    // Getters and Setters
    //===================================================================

    public void setBounds(int pX, int pY, int pWidth, int pHeight) {
        this.setX(pX);
        this.setY(pY);
        this.setWidth(pWidth);
        this.setHeight(pHeight);
    }

    public T getSelected() {
        return this.tabs.get(selectedIndex).getA();
    }

}
