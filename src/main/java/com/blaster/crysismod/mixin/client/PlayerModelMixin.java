package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.animations.PlayerAnimations;
import com.blaster.crysismod.mixin_interfaces.AnimatedHumanoid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Random;

@Mixin(PlayerModel.class)
public class PlayerModelMixin implements AnimatedHumanoid {

    @Unique
    public final Vector3f ANIMATION_CACHE = new Vector3f();
    @Unique
    public float animationTicks = 0;

    @Unique
    float lastPartialTick = 0;

    @Override
    public void setupAnim(LivingEntity entity, HumanoidModel<?> model) {
        if (!(entity instanceof Player))
            return;
        // animate the first and third person player model here
        // called from GameRendererMixin and Humanoid Model Mixin
        PlayerAnimationStates states = (PlayerAnimationStates) entity;

        if (!states.hasActiveAnimation())
            return;

        float partialTick = Minecraft.getInstance().getPartialTick();

        if (lastPartialTick > partialTick)
            lastPartialTick = 0;

        resetJunk: {
            model.head.resetPose();
            model.head.zRot = 0;
            model.body.resetPose();
        }

        this.animate(model, states.getPullUp(), PlayerAnimations.PULL_UP, 4.0f, true, ANIMATION_CACHE);
        this.animate(model, states.getAirStompBegin(), PlayerAnimations.BEGIN_AIRSTOMP, states.getAirstompSpeed(), false, ANIMATION_CACHE);
        this.animate(model, states.getAirStompEnd(), PlayerAnimations.END_AIRSTOMP, 1.75f, true, ANIMATION_CACHE);

        float difference = partialTick - lastPartialTick;

        animationTicks += difference;
        states.setAnimationTicks(animationTicks);

        lastPartialTick = partialTick;
    }

    @Override
    public float getAnimationTicks() {
        return animationTicks;
    }
}
