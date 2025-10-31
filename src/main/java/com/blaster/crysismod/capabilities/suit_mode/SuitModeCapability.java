package com.blaster.crysismod.capabilities.suit_mode;

import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.nbt.CompoundTag;

public class SuitModeCapability {
    private int mode;

    public SuitMode getMode() {
        return SuitMode.translateModeFromInt(mode);
    }

    public int getModeNumber(){
        return mode;
    }

    public void setMode(SuitMode mode){
        this.mode = SuitMode.translateModeToInt(mode);
    }
    public void copyFrom(SuitModeCapability source){
        this.mode = source.mode;
    }
    public void saveNBT(CompoundTag tag){
        tag.putInt("suit_mode", mode);
    }
    public void loadNBT(CompoundTag tag){
        mode = tag.getInt("suit_mode");
    }
}
