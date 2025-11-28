package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IRenderable;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Shadow @Final private Minecraft minecraft;

    // normally if a player has an item in his hand the 'renderPlayerArm()' method will never be called.
    // this is a problem for custom animations since we need to see the arm for them to play out.
    // this method rectifies that.
    @Inject(method = "renderArmWithItem", at = @At("HEAD"), cancellable = true)
    private void renderArmWithItem(AbstractClientPlayer pPlayer, float pPartialTicks, float pPitch, InteractionHand pHand, float pSwingProgress, ItemStack pStack, float pEquippedProgress, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, CallbackInfo ci) {
        if (!pStack.isEmpty()) { // if we are holding an item.
            PlayerAnimationStates states = PlayerAnimationStates.get(pPlayer);
            if (states.hasActiveAnimation()) { // and we are trying to animate
                // then let's perform the code that would have run if we were not holding an item
                // in other words: 'the following code is copied from vanilla's 'renderArmWithItem()''
                boolean flag = pHand == InteractionHand.MAIN_HAND;
                HumanoidArm humanoidarm = flag ? pPlayer.getMainArm() : pPlayer.getMainArm().getOpposite();
                renderPlayerArm(pPoseStack, pBuffer, pCombinedLight, pEquippedProgress, pSwingProgress, humanoidarm );
                ci.cancel();
            }
        }
    }
    @Inject(method = "renderItem", at = @At("RETURN"))
    private void renderItem(LivingEntity pEntity, ItemStack pItemStack, ItemDisplayContext pDisplayContext, boolean pLeftHand, PoseStack pPoseStack, MultiBufferSource pBuffer, int pSeed, CallbackInfo ci) {
        if (Minecraft.getInstance().options.getCameraType() != CameraType.FIRST_PERSON)
            return;
        if (Minecraft.getInstance().player != pEntity)
            return;
        if (pItemStack.getItem() instanceof IRenderable) {
            ICustomRenderer rendererInterface = ICustomRenderer.Get(pItemStack);
            if (rendererInterface == null)
                return;

            CustomItemRenderer renderer = rendererInterface.getCustomRenderer();

            AbstractClientPlayer player = minecraft.player;
            if (player == null)
                return;

            PlayerArmForCustomItemRenderer( player, renderer, pPoseStack, pBuffer, minecraft.getEntityRenderDispatcher().getPackedLightCoords(player, minecraft.getPartialTick()) );
        }
    }

    private void PlayerArmForCustomItemRenderer(@NotNull AbstractClientPlayer player, @NotNull CustomItemRenderer renderer, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight){
        if (renderer.rightArm == null)
            return;
        if (renderer.leftArm == null)
            return;
        RenderSystem.setShaderTexture(0, player.getSkinTextureLocation());
        PlayerRenderer playerrenderer = (PlayerRenderer) minecraft.getEntityRenderDispatcher().getRenderer(player);

        final float xOffset = 0.4f;

        final float rightArmX = ((renderer.rightArm.x - renderer.rightArm.getInitialPose().x) / 16);
        final float rightArmY = ((renderer.rightArm.y - renderer.rightArm.getInitialPose().y) / 16);
        final float rightArmZ = ((renderer.rightArm.z - renderer.rightArm.getInitialPose().z) / 16);
        final float leftArmX = ((renderer.leftArm.x - renderer.leftArm.getInitialPose().x) / 16);
        final float leftArmY = ((renderer.leftArm.y - renderer.leftArm.getInitialPose().y) / 16);
        final float leftArmZ = ((renderer.leftArm.z - renderer.leftArm.getInitialPose().z) / 16);

        pPoseStack.pushPose();
        {
            pPoseStack.translate(rightArmX, rightArmY, rightArmZ);

            pPoseStack.translate(-xOffset * renderer.scale, 0, 0);
            if (renderer.rightArm.xRot != 0.0F || renderer.rightArm.yRot != 0.0F || renderer.rightArm.zRot != 0.0F) {
                pPoseStack.mulPose((new Quaternionf()).rotationZYX(renderer.rightArm.zRot, renderer.rightArm.yRot, renderer.rightArm.xRot));
            }
            pPoseStack.translate(xOffset * renderer.scale, 0, -0);

            pPoseStack.scale(renderer.scale, renderer.scale, renderer.scale);

            playerrenderer.renderRightHand(pPoseStack, pBuffer, pCombinedLight, player);
        }
        pPoseStack.popPose();

        pPoseStack.pushPose();
        {
            pPoseStack.translate(leftArmX, leftArmY, leftArmZ);

            pPoseStack.translate(xOffset * renderer.scale, 0, 0);
            if (renderer.leftArm.xRot != 0.0F || renderer.leftArm.yRot != 0.0F || renderer.leftArm.zRot != 0.0F) {
                pPoseStack.mulPose((new Quaternionf()).rotationZYX(renderer.leftArm.zRot, renderer.leftArm.yRot, renderer.leftArm.xRot));
            }
            pPoseStack.translate(-xOffset * renderer.scale, 0, -0);

            pPoseStack.scale(renderer.scale, renderer.scale, renderer.scale);

            playerrenderer.renderLeftHand(pPoseStack, pBuffer, pCombinedLight, player);
        }
        pPoseStack.popPose();
    }

    // allow ourselves access to this private method
    @Shadow
    protected abstract void renderPlayerArm(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, float pEquippedProgress, float pSwingProgress, HumanoidArm pSide);
}
