package com.blaster.crysismod.mixin_interfaces;

import com.blaster.crysismod.client.animations.ModPlayerAnimator;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;

public interface AnimatedHumanoid {

    static final float InverseOneThousand = 1.f / 1000.f;

    void setupAnim(LivingEntity entity, HumanoidModel<?> model);

    float getAnimationTicks();

    default void animate(HumanoidModel<?> model, AnimationState state, AnimationDefinition definition, float speed, boolean shouldStopOnFinish, Vector3f animationCache){
        state.updateTime(getAnimationTicks(), speed);
        state.ifStarted((animationState) -> {
            ModPlayerAnimator.animate(model, definition, animationState.getAccumulatedTime(), 1.0F, animationCache);
        });
        if (shouldStopOnFinish && state.isStarted())
            if ( (float) state.getAccumulatedTime() * AnimatedHumanoid.InverseOneThousand > definition.lengthInSeconds())
                state.stop();
    }

    static AnimatedHumanoid get(PlayerModel<?> player) {
        return (AnimatedHumanoid) player;
    }
    static AnimatedHumanoid get(HumanoidModel<?> humanoid) {
        if (isChild(humanoid))
            return (AnimatedHumanoid) humanoid;
        return null;
    }

    static boolean isChild(HumanoidModel<?> model) {
        return model instanceof AnimatedHumanoid;
    }


}
