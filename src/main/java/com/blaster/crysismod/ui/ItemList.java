package com.blaster.crysismod.ui;

import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import java.awt.*;
import java.util.ArrayList;

public class ItemList extends AbstractWidget {

    private ArrayList<ItemStack> ingredients = new ArrayList<>();
    private ArrayList<Integer> playerItemCounts = new ArrayList<>();

    private static String SEPARATOR_STRING = " / ";

    private float scrollOffset = 0.0f;
    private Inventory inventory;

    //===================================================================
    // Initialization / Deinitialization
    //===================================================================

    public ItemList() {
        super(0, 0, 0, 0, Component.literal(""));
    }

    //===================================================================
    // Update
    //===================================================================

    @Override
    protected void renderWidget(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int x = this.getX();
        int y = this.getY();
        int width = this.width;
        int height = Math.min(25, this.height);

        Graphics2D.fillRect(pGuiGraphics, x, y, width, this.height, ModColors.FadedBlack);
        Graphics2D.drawRect(pGuiGraphics, x, y, width, this.height, Color.white);

        Title: {
            Graphics2D.drawRect(pGuiGraphics, x, y, width, height, Color.LIGHT_GRAY);
            pGuiGraphics.drawString(Minecraft.getInstance().font, Component.translatable("ui.ingredients"), (int) x, (int) (y + height * 0.5f), Color.WHITE.getRGB());
            y += height;
        }

        if (ingredients == null)
            return;

        pGuiGraphics.enableScissor(x, y, x + width, y + this.height - height);

            y -= (int) scrollOffset;

            for (int i = 0; i < ingredients.size(); i++) {
                ItemStack ingredient = ingredients.get(i);
                int playerItemCount = playerItemCounts.get(i);

                if (y >= this.getY() - height) {
                    Graphics2D.drawRect(pGuiGraphics, x, y, width, height, Color.LIGHT_GRAY);

                    pGuiGraphics.drawString(Minecraft.getInstance().font, ingredient.getItem().getName(ingredient), x, (int) (y + height * 0.5f), Color.WHITE.getRGB());

                    Graphics2D.renderItem(pGuiGraphics, ingredient, x + width - height, y, 0, height, height);

                    int stringX = x + width - height;
                    String count = ingredient.getCount() + "x"; {
                        final int stringWidth = Minecraft.getInstance().font.width(count);
                        stringX -= stringWidth;
                        pGuiGraphics.drawString(Minecraft.getInstance().font, count, stringX, (int) (y + height * 0.5f), Color.WHITE.getRGB());
                    }

                    Seperator: {
                        final int stringWidth = Minecraft.getInstance().font.width(SEPARATOR_STRING);
                        stringX -= stringWidth;
                        pGuiGraphics.drawString(Minecraft.getInstance().font, SEPARATOR_STRING, stringX, (int) (y + height * 0.5f), Color.WHITE.getRGB());
                    }

                    String playerItemCountString = playerItemCount + "x"; {
                        final Color color = playerItemCount < ingredient.getCount() ? Color.RED : Color.GREEN;

                        final int stringWidth = Minecraft.getInstance().font.width(playerItemCountString);
                        stringX -= stringWidth;
                        pGuiGraphics.drawString(Minecraft.getInstance().font, playerItemCountString, stringX, (int) (y + height * 0.5f), color.getRGB());
                    }
                }
                y += height;
            }

        pGuiGraphics.disableScissor();
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {

    }

    //===================================================================
    // Events
    //===================================================================

    @Override
    public boolean mouseScrolled(double pMouseX, double pMouseY, double pDelta) {
        final int optionHeight = Math.min(25, this.height);
        final int maxScrollHeight = optionHeight * this.ingredients.size() - this.height;

        this.scrollOffset = (float) Mth.clamp(this.scrollOffset + pDelta * 4, 0, Math.max(maxScrollHeight, 0));

        return super.mouseScrolled(pMouseX, pMouseY, pDelta);
    }

    //===================================================================
    // Utility Functions
    //===================================================================

    public static int FindItemStackInList(ArrayList<ItemStack> list, ItemStack searchFor) {
        for (int i = 0; i < list.size(); i++) {
            if (ItemStack.isSameItemSameTags(list.get(i), searchFor)) {
                return i;
            }
        }
        return -1;
    }

    public void reloadListWithItems(ItemStack[] ingredients) {
        this.ingredients.clear();
        this.playerItemCounts.clear();

        for (ItemStack ingredient : ingredients) {
            int index = FindItemStackInList(this.ingredients, ingredient);
            if (index != -1) {
                ItemStack stack = this.ingredients.get(index);
                stack.setCount(stack.getCount() + ingredient.getCount());
            } else {
                this.ingredients.add(ingredient.copy());
            }
        }

        if (this.inventory != null) {
            this.playerItemCounts.ensureCapacity(this.ingredients.size());
            for (ItemStack ingredient : this.ingredients) {
                int count = this.inventory.countItem(ingredient.getItem());
                this.playerItemCounts.add(count);
            }
        }
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
}
