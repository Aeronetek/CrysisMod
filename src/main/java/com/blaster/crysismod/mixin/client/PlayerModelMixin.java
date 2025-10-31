package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.animations.AnimatedHumanoid;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.animations.PlayerAnimations;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.SetPlayerRotationC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;

import java.util.Random;

@Mixin(PlayerModel.class)
public class PlayerModelMixin implements AnimatedHumanoid {

    public final Vector3f ANIMATION_CACHE = new Vector3f();
    public float animationTicks = 0;
    public Random random = new Random();

    float lastPartialTick = 0;

    @Override
    public void setupAnim(LivingEntity entity, HumanoidModel<?> model) {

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

        Player player = (Player) entity;

        this.animate(model, states.getClapState(), PlayerAnimations.CLAP, 1.0f, true, ANIMATION_CACHE);
        this.animate(model, states.getPullUp(), PlayerAnimations.PULL_UP, 4.0f, true, ANIMATION_CACHE);
        this.animate(model, states.getAirStompBegin(), PlayerAnimations.BEGIN_AIRSTOMP, states.getAirstompSpeed(), false, ANIMATION_CACHE);
        this.animate(model, states.getAirStompEnd(), PlayerAnimations.END_AIRSTOMP, 1.75f, true, ANIMATION_CACHE);

        boolean shouldHeadFollowAnimation = states.getLookAroundState().isStarted();

        if (shouldHeadFollowAnimation)
            model.head.resetPose();

            this.animate(model, states.getLookAroundState(), PlayerAnimations.LOOK_AROUND, 1.0f, true, ANIMATION_CACHE);

        if (shouldHeadFollowAnimation)
            Messages.sendToServer(new SetPlayerRotationC2SPacket((float) Math.toDegrees(model.head.xRot), (float) Math.toDegrees(model.head.yRot), player));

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
