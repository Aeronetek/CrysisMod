package com.blaster.crysismod.recipies;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.awt.*;

public class CentrifugeRecipe {

    private final Item inputItem, leftOutputItem, rightOutputItem;
    private final int ticksLong;
    private final Color coolCircleFadeInColor;

    public CentrifugeRecipe(Item inputItem, Item leftOutputItem, Item rightOutputItem, int ticksLong, Color coolCircleFadeInColor){
        this.inputItem = inputItem;
        this.leftOutputItem = leftOutputItem;
        this.rightOutputItem = rightOutputItem;
        this.ticksLong = ticksLong;
        this.coolCircleFadeInColor = coolCircleFadeInColor;
    }
    public CentrifugeRecipe(Item inputItem, Item leftOutputItem, Item rightOutputItem, int ticksLong){
        this.inputItem = inputItem;
        this.leftOutputItem = leftOutputItem;
        this.rightOutputItem = rightOutputItem;
        this.ticksLong = ticksLong;
        this.coolCircleFadeInColor = Color.WHITE;
    }
    public CentrifugeRecipe(Item inputItem, Item leftOutputItem, int ticksLong, Color coolCircleFadeInColor){
        this.inputItem = inputItem;
        this.leftOutputItem = leftOutputItem;
        this.rightOutputItem = null;
        this.ticksLong = ticksLong;
        this.coolCircleFadeInColor = coolCircleFadeInColor;
    }


    public CentrifugeRecipe(Item inputItem, Item leftOutputItem, int ticksLong){
        this.inputItem = inputItem;
        this.leftOutputItem = leftOutputItem;
        this.rightOutputItem = null;
        this.ticksLong = ticksLong;
        this.coolCircleFadeInColor = Color.WHITE;
    }

    public Item getInputItem() {
        return inputItem;
    }

    public ItemStack getLeftOutputItem() {
        if (leftOutputItem == null)
            return ItemStack.EMPTY;
        return new ItemStack(leftOutputItem);
    }

    public ItemStack getRightOutputItem() {
        if (rightOutputItem == null)
            return ItemStack.EMPTY;
        return new ItemStack(rightOutputItem);
    }

    public int getTicksLong() {
        return ticksLong;
    }

    public Color getCoolCircleFadeInColor() {
        return coolCircleFadeInColor;
    }
}
