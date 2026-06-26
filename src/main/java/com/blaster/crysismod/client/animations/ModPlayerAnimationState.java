package com.blaster.crysismod.client.animations;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Player;

public class ModPlayerAnimationState extends AnimationState {

    public Lambda onStop;
    public Player player;

    public ModPlayerAnimationState() {
        this.onStop = (Player player)->{};
    }

    public ModPlayerAnimationState(Lambda lambda, Player player) {
        this.onStop = lambda;
        this.player = player;
    }

    @Override
    public void stop() {
        if (this.isStarted())
            this.onStop.apply(player);
        super.stop();
    }

    public interface Lambda {
        void apply(Player player);
    }
}
