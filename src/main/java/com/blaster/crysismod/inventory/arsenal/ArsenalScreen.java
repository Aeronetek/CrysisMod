package com.blaster.crysismod.inventory.arsenal;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.ArsenalMenuSyncC2SPacket;
import com.blaster.crysismod.ui.ItemList;
import com.blaster.crysismod.ui.RotatingItemDisplay;
import com.blaster.crysismod.ui.TabBar;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import java.awt.*;
import java.util.List;

public class ArsenalScreen extends AbstractContainerScreen<ArsenalMenu> {

    //===================================================================
    // Static Fields
    //===================================================================

    public static final Texture ARSENAL_ASSETS = new Texture(new ResourceLocation(CrysisMod.MODID,"textures/gui/container/arsenal_screen.png"), 64, 64);

    //===================================================================
    // Fields
    //===================================================================

    private ArsenalRecipies.Group activeRecipies = ArsenalRecipies.GUN_RECIPIES;

    public RotatingItemDisplay gunDisplay = new RotatingItemDisplay();
    public Button craftDisplay = Button.builder(Component.translatable("buttons.craft"), this::craft).build();
    public Button nextButton = Button.builder(Component.translatable(">"), this::nextItem).build();
    public Button previousButton = Button.builder(Component.translatable("<"), this::previousItem).build();
    public TabBar<ArsenalRecipies.Tab> tabs = new TabBar<>(this::openTab);
    public ItemList list = new ItemList();

    //===================================================================
    // Initialization / Deinitialization
    //===================================================================

    public ArsenalScreen(ArsenalMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
        this.loadUi();
    }

    //===================================================================
    // Ui
    //===================================================================

    private void loadUi() {
        this.tabs.addTab(ArsenalRecipies.Tab.GUNS, Component.translatable("tab.guns"));
        this.tabs.addTab(ArsenalRecipies.Tab.MUNITIONS, Component.translatable("tab.munitions"));
        this.tabs.addTab(ArsenalRecipies.Tab.ORDINANCE, Component.translatable("tab.ordinance"));
        this.addRenderableWidget(this.tabs);
        this.addRenderableWidget(this.gunDisplay);
        this.addRenderableWidget(this.nextButton);
        this.addRenderableWidget(this.previousButton);

        this.addRenderableWidget(this.list);
        this.list.setInventory(this.menu.getInventory());

        this.addRenderableWidget(this.craftDisplay);
    }

    @Override
    protected void repositionElements() {
        centerSquareByPercentWidth(gunDisplay, 0.3f, 0.4f, 0.35f); {
            final int tabBarHeight = (int) Math.max(gunDisplay.getY() * 0.8f, 25.0f); {
                tabs.setBounds(gunDisplay.getX(), (int) (gunDisplay.getY() - tabBarHeight), gunDisplay.getWidth(), tabBarHeight);
            }
            final float buttonWidth = Math.min(this.width * 0.055f, 25);
            final float buttonOffset = buttonWidth * 0.66f;
            final float gunCenterY = gunDisplay.getY() + gunDisplay.getHeight() * 0.5f;
            final float gunMinX = gunDisplay.getX();
            final float gunMaxX = gunDisplay.getX() + gunDisplay.getWidth();
            centerSquareByWidth(nextButton, gunMaxX + buttonOffset, gunCenterY , buttonWidth);
            centerSquareByWidth(previousButton, gunMinX - buttonOffset, gunCenterY, buttonWidth);
        }
        centerSquareByPercentWidth(list, 0.75f, 0.4f, 0.35f); {
            craftDisplay.setPosition(list.getX(), this.getHeightFromPercent(0.85f));
            craftDisplay.setWidth(list.getWidth());
        }
        craftDisplay.setHeight(this.getHeightFromPercent(0.125f));
    }

    @Override
    protected void init() {
        super.init();
        this.repositionElements();
        this.list.reloadListWithItems(this.activeRecipies.getCurrentlyViewedRecipe().ingredients);
        this.gunDisplay.setItemStack(this.activeRecipies.getCurrentlyViewedRecipe().stack);
    }

    @Override
    public void resize(Minecraft pMinecraft, int pWidth, int pHeight) {
        super.resize(pMinecraft, pWidth, pHeight);
        this.repositionElements();
    }

    //===================================================================
    // Rendering
    //===================================================================

    @Override
    protected void renderLabels(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY) {}

    @Override
    protected void renderBg(GuiGraphics pGuiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        Graphics2D.fillRect(pGuiGraphics, 0, 0, this.width, this.height, ModColors.FadedBlack);
    }
    //===================================================================
    // Utility Functions
    //===================================================================

    boolean canCraft() {
        Inventory inventory = menu.getInventory();

        for (ItemStack stack : this.getCurrentRecipe().ingredients) {
            if (inventory.countItem(stack.getItem()) < stack.getCount()) {
                return false;
            }
        }

        return true;
    }

    //===================================================================
    // Ui Callbacks
    //===================================================================

    private void craft(Button button) {
        if (this.canCraft()) {
            ArsenalRecipies.Recipe recipe = this.getCurrentRecipe();

            var packet = new ArsenalMenuSyncC2SPacket(this.tabs.getSelected(), this.activeRecipies.getCurrentlyViewedRecipeIndex());

            Messages.sendToServer(packet);
            this.menu.receivePacket(packet);

            if (this.menu.clickMenuButton(this.menu.getPlayer(), ArsenalMenu.ButtonActions.Craft.ordinal())) {
                if (this.minecraft != null && this.minecraft.gameMode != null)
                    this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, ArsenalMenu.ButtonActions.Craft.ordinal());
            }
        }
    }

    private void nextItem(Button button) {
        this.activeRecipies.nextRecipie();
        this.list.reloadListWithItems(this.activeRecipies.getCurrentlyViewedRecipe().ingredients);
        this.gunDisplay.setItemStack(this.activeRecipies.getCurrentlyViewedRecipe().stack);
    }
    private void previousItem(Button button) {
        this.activeRecipies.previousRecipie();
        this.list.reloadListWithItems(this.activeRecipies.getCurrentlyViewedRecipe().ingredients);
        this.gunDisplay.setItemStack(this.activeRecipies.getCurrentlyViewedRecipe().stack);
    }
    private void openTab(ArsenalRecipies.Tab tab) {
        this.setActiveRecipies (ArsenalRecipies.getGroup(tab));
        this.list.reloadListWithItems(this.activeRecipies.getCurrentlyViewedRecipe().ingredients);
        this.gunDisplay.setItemStack(this.activeRecipies.getCurrentlyViewedRecipe().stack);
    }

    //===================================================================
    // Events
    //===================================================================

    @Override
    public boolean mouseDragged(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {
        if (this.gunDisplay.isActive() || this.gunDisplay.contains(pMouseX, pMouseY))
            this.gunDisplay.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
        return super.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
    }


    //===================================================================
    // Getters and Setters
    //===================================================================

    ArsenalRecipies.Recipe getCurrentRecipe() {
        return this.activeRecipies.getCurrentlyViewedRecipe();
    }

    void setActiveRecipies(ArsenalRecipies.Group recipies) {
        this.activeRecipies = recipies;
    }

    void centerSquareByPercentWidth(Rectangle rectangle, float percentCenterX, float percentCenterY, float percentWidth) {
        float size = this.getWidthFromPercent(percentWidth);
        float percentHeight = size / this.height;
        rectangle.setBounds(
            getWidthFromPercent(percentCenterX - (percentWidth * 0.5f)),
            getHeightFromPercent(percentCenterY - (percentHeight * 0.5f)),
            (int) size,
            (int) size
        );
    }
    void centerSquareByPercentWidth(AbstractWidget widget, float percentCenterX, float percentCenterY, float percentWidth) {
        float size = this.getWidthFromPercent(percentWidth);
        float percentHeight = size / this.height;
        widget.setPosition(
            getWidthFromPercent(percentCenterX - (percentWidth * 0.5f)),
            getHeightFromPercent(percentCenterY - (percentHeight * 0.5f))
        );
        widget.setWidth((int) size);
        widget.setHeight((int) size);
    }
    void centerSquareByWidth(AbstractWidget widget, float centerX, float centerY, float width) {
        widget.setPosition(
            (int) (centerX - (width * 0.5f)),
            (int) (centerY - (width * 0.5f))
        );
        widget.setWidth((int) width);
        widget.setHeight((int) width);
    }

    int getWidthFromPercent(float percent) {
       return (int) (this.width * percent);
    }
    int getHeightFromPercent(float percent) {
        return (int) (this.height * percent);
    }
}
