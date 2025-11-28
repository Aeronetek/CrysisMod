package com.blaster.crysismod.client.animations;

import net.minecraft.client.animation.AnimationDefinition;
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

    public void clamp(long animationMillisecondsLong) {
        if (this.getAccumulatedTime() >= animationMillisecondsLong && !reverse)
            this.pause();
        else if (this.getAccumulatedTime() <= 0 && reverse)
            this.pause();
    }

    public void animateBackAndForth(boolean condition, int tickCount, long animationMillisecondsLong){
        if (condition) {
            if (this.getAccumulatedTime() >= animationMillisecondsLong) {
                this.pause();
            } else {
                this.unpause();
                this.setReverse(false);
                this.startIfStopped(tickCount);
            }
        } else {
            if (this.getAccumulatedTime() >= 0) {
                this.setReverse(true);
                this.unpause();
            } else {
                this.pause();
            }
        }
    }
}
