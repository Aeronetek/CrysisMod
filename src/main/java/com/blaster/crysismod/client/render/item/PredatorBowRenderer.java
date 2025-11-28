package com.blaster.crysismod.client.render.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.PredatorBowAnimations;
import com.blaster.crysismod.client.animations.ReversibleAnimationState;
import com.blaster.crysismod.client.model.item.PredatorBowModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public class PredatorBowRenderer extends CustomItemRenderer {
    public static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation(CrysisMod.MODID, "textures/item/predator_bow.png");

    public int tickCount;

    private final PredatorBowModel model = new PredatorBowModel();
    public final AnimationState idle = new AnimationState();
    public final AnimationState draw = new AnimationState();
    public final AnimationState fire = new AnimationState();
    public final AnimationState rise = new AnimationState();
    public final AnimationState fall = new AnimationState();
    public final ReversibleAnimationState startMoving = new ReversibleAnimationState();
    public final AnimationState move = new AnimationState();

    private InteractionHand hand;

    enum RiseState {
        None,
        Risen
    }
    enum MoveState {
        None,
        Moving
    }

    RiseState riseState = RiseState.None;
    MoveState moveState = MoveState.None;

    public PredatorBowRenderer() {
        super();
    }

    @Override
    public boolean render(ItemStack pStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        return false;
    }

    @Override
    public boolean preRender(@Nullable LivingEntity pEntity, ItemStack pItemStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        boolean firstPerson = Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON && Minecraft.getInstance().player == pEntity;
        if (firstPerson) {

            if (pEntity != null) {

                this.tickCount = pEntity.tickCount;
                this.updateAnimations(pItemStack, pEntity);

            }

            pPoseStack.translate(0.0f, 0.5f, 0.1f);
            pPoseStack.mulPose(Axis.ZP.rotationDegrees(180));

            model.setupAnim(this, pItemStack, pEntity);
        }

        model.renderToBuffer(pPoseStack, firstPerson, pBuffer.getBuffer(RenderType.entitySolid(PredatorBowRenderer.TEXTURE_LOCATION)), pPackedLight, pPackedOverlay, 1.0f, 1.0f, 1.0f, 1.0f);

        return true;
    }

    private void updateAnimations(ItemStack pItemStack, LivingEntity pEntity) {
        if (riseState == RiseState.Risen)
            this.updateAnimationsWhenRisen(pItemStack, pEntity);
        else if (riseState == RiseState.None)
            this.rise(pItemStack, pEntity);
    }

    private void rise(ItemStack pItemStack, LivingEntity pEntity) {
        if (pEntity.getMainHandItem() == pItemStack)
            this.hand = InteractionHand.MAIN_HAND;
        else
            this.hand = InteractionHand.OFF_HAND;

        if (pEntity == Minecraft.getInstance().player && Minecraft.getInstance().options.getCameraType().isFirstPerson()) {
            rise.start(this.tickCount);
        }
        riseState = RiseState.Risen;
    }

    private void updateAnimationsWhenRisen(ItemStack pItemStack, LivingEntity pEntity) {
        idle.startIfStopped(this.tickCount);
        if (pEntity.getItemInHand(this.hand).getItem() != pItemStack.getItem()) {
            this.riseState = RiseState.None;
        }

        if (pEntity.isUsingItem() && pEntity.getUseItem() == pItemStack) {
            this.stopMoving();
            if (fire.isStarted())
                fire.stop();
            draw.startIfStopped(tickCount);
            model.arrow.visible = false;
        } else if (draw.isStarted()) {
            draw.stop();
            fire.start(tickCount);
            model.arrow.visible = false;
        }

        if (pEntity.zza > 0 && pEntity.fallDistance < 3 && !pEntity.onClimbable() && !pEntity.isShiftKeyDown()) {
            updateMoveAnimation(pEntity);
        } else {
            stopMoving();
        }
    }

    private void updateMoveAnimation(LivingEntity pEntity) {
        if (this.draw.isStarted())
            return;

        if (this.moveState == MoveState.None && startMoving.getAccumulatedTime() <= 0) {
            startMoving.setReverse(false);
            startMoving.start(tickCount);
            this.moveState = MoveState.Moving;
        } else {
            if (startMoving.getAccumulatedTime() >= PredatorBowAnimations.LOWER_BOW_TO_WALK.lengthInSeconds() * 1000)
                startMoving.pause();
            move.startIfStopped(pEntity.tickCount);
        }
    }

    private void stopMoving() {
        if (this.moveState == MoveState.Moving) {
            this.moveState = MoveState.None;
            startMoving.setReverse(true);
            startMoving.unpause();
        }
        move.stop();
    }

    public float getAgeInTicks() {
        return this.tickCount + Minecraft.getInstance().getPartialTick();
    }
}
