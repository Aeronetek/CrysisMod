package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.animations.AnimatedHumanoid;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.animations.PlayerAnimations;
import com.blaster.crysismod.item.interfaces.IRenderable;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.SetPlayerRotationC2SPacket;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(PlayerModel.class)
public class PlayerModelMixin implements AnimatedHumanoid {

    public final Vector3f ANIMATION_CACHE = new Vector3f();
    public float animationTicks = 0;
    public Random random = new Random();

    float lastPartialTick = 0;

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("RETURN"))
    public void setupAnim(LivingEntity pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch, CallbackInfo ci) {
        boolean firstPerson = Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON && Minecraft.getInstance().player == pEntity;
        if (firstPerson && pEntity.getMainHandItem().getItem() instanceof IRenderable) {
            // for custom item renderers that render their own hands
            PlayerModel<?> self = ((PlayerModel<?>) (Object) this);
            self.rightArm.zRot = 0;
            self.rightArm.yRot = 0;
            self.rightSleeve.zRot = 0;
            self.rightSleeve.yRot = 0;
            self.leftArm.zRot = 0;
            self.leftArm.yRot = 0;
            self.leftSleeve.zRot = 0;
            self.leftSleeve.yRot = 0;
        }
    }

    @Override
    public void setupAnim(LivingEntity entity, HumanoidModel<?> model) {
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
