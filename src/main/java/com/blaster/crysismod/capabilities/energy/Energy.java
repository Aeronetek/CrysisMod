package com.blaster.crysismod.capabilities.energy;

import net.minecraft.nbt.CompoundTag;

public class Energy {
    private float energy;
    private static final int MAX_ENERGY = 100;
    private static final int MIN_ENERGY = 0;
    public float getEnergy() {
        return energy;
    }
    public int getEnergyInt() {
        return (int) energy;
    }
    public void addEnergy(float add){
        this.energy = Math.min(energy + add, MAX_ENERGY);
    }
    public void subtractEnergy(float sub){
        this.energy = Math.max(energy - sub, MIN_ENERGY);
    }
    public void copyFrom(Energy source){
        this.energy = source.energy;
    }
    public void saveNBT(CompoundTag tag){
        tag.putFloat("energy", energy);
    }
    public void loadNBT(CompoundTag tag){
        energy = tag.getFloat("energy");
    }
}
