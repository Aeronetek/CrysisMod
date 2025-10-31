package com.blaster.crysismod.client.animations;

import net.minecraft.world.entity.AnimationState;

public class ReversibleAnimationState extends AnimationState {
    private boolean reverse = false;
    boolean paused = false;

    public boolean isReverse() {
        return reverse;
    }

    public void setReverse(boolean reverse) {
        this.reverse = reverse;
    }

    public void pause() {
        this.paused = true;
    }

    public void unpause() {
        this.paused = false;
    }

    @Override
    public void updateTime(float pAgeInTicks, float pSpeed) {
        if (paused)
            pSpeed = 0;
        if (reverse) {
            super.updateTime(pAgeInTicks, -pSpeed);
        } else {
            super.updateTime(pAgeInTicks, pSpeed);
        }
    }
}
