package com.blaster.crysismod.item;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public class AccessibleItemStackHandler extends ItemStackHandler {
    public AccessibleItemStackHandler() {
    }

    public AccessibleItemStackHandler(int size) {
        super(size);
    }

    public AccessibleItemStackHandler(NonNullList<ItemStack> stacks) {
        super(stacks);
    }

    public NonNullList<ItemStack> getStacks(){
        return super.stacks;
    }
    public void setStacks(NonNullList<ItemStack> stacks){
        super.stacks = stacks;
    }
}
