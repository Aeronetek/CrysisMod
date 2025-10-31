package com.blaster.crysismod.capabilities.crysismod;

import net.minecraft.nbt.CompoundTag;

public class CrysisModCapability {

    private float rechargeTimer;
    private int fallDistance;

    public float getRechargeTimer() {
        return rechargeTimer;
    }

    public void setRechargeTimer(float rechargeTimer) {
        this.rechargeTimer = Math.max(rechargeTimer, 0);
    }

    public int getFallDistance() {
        return fallDistance;
    }

    public void setFallDistance(int fallDistance) {
        this.fallDistance = Math.max(fallDistance, 0);
    }

    public void copyFrom(CrysisModCapability source){
        this.rechargeTimer = source.rechargeTimer;
        this.fallDistance = source.fallDistance;
    }
    public void saveNBT(CompoundTag tag){
        tag.putFloat("recharge_timer", rechargeTimer);
        tag.putInt("fall_distance", fallDistance);
    }
    public void loadNBT(CompoundTag tag){
        rechargeTimer = tag.getFloat("recharge_timer");
        fallDistance = tag.getInt("fall_distance");
    }
}
