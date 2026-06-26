package com.blaster.crysismod.nanosuit_functions;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;

import java.util.function.Function;

public class NanosuitCallbacks {
    public static interface HurtCallback {
        // returns the amount of damage to deal to the player
        float onHurtServer(Nanosuit pSuit, DamageSource source, float amount);
    }

    public static class HurtServer {
        private HurtCallback callback = null;
        public HurtServer next = null;

        public HurtServer(HurtCallback callback) {
            this.callback = callback;
        }

        // returns the amount of damage to deal to the player
        public float onHurtServer(Nanosuit pSuit, DamageSource source, float amount) {
            if (next != null) {
                return next.onHurtServer(pSuit, source, callback.onHurtServer(pSuit, source, amount));
            } else {
                return callback.onHurtServer(pSuit, source, amount);
            }
        }
    }

    public static interface TickCallback {
        // returns the amount of damage to deal to the player
        void onTick(Nanosuit pSuit);
    }

    public static class Tick {
        private TickCallback callback = null;
        public Tick next = null;

        public Tick(TickCallback callback) {
            this.callback = callback;
        }

        // returns the amount of damage to deal to the player
        public void onTick(Nanosuit pSuit) {
            callback.onTick(pSuit);
            if (next != null)
                next.onTick(pSuit);
        }
    }
}
