package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IRenderable;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.PlayerItemInHandLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.util.Mth;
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
        if (pItemStack.getItem() instanceof IRenderable renderable) {
            ICustomRenderer rendererInterface = ICustomRenderer.Get(pItemStack);
            if (rendererInterface == null)
                return;

            CustomItemRenderer renderer = rendererInterface.getCustomRenderer();

            HumanoidArm humanoidarm = pLeftHand ? pEntity.getMainArm() : pEntity.getMainArm().getOpposite();
            AbstractClientPlayer player = minecraft.player;
            if (player == null)
                return;

            fakeRenderPlayerArmCopy( player, renderer, pPoseStack, pBuffer, minecraft.getEntityRenderDispatcher().getPackedLightCoords(player, minecraft.getPartialTick()), 0, 0, humanoidarm );
        }
    }

    private void fakeRenderPlayerArmCopy(@NotNull AbstractClientPlayer player, @NotNull CustomItemRenderer renderer, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, float pEquippedProgress, float pSwingProgress, HumanoidArm pSide){
        boolean flag = pSide != HumanoidArm.LEFT;
        RenderSystem.setShaderTexture(0, player.getSkinTextureLocation());
        PlayerRenderer playerrenderer = (PlayerRenderer) minecraft.getEntityRenderDispatcher().<AbstractClientPlayer>getRenderer(player);
        if (flag) {
            playerrenderer.renderRightHand(pPoseStack, pBuffer, pCombinedLight, player);
        } else {
            playerrenderer.renderLeftHand(pPoseStack, pBuffer, pCombinedLight, player);
        }
    }

    // allow ourselves access to this private method
    @Shadow
    protected abstract void renderPlayerArm(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, float pEquippedProgress, float pSwingProgress, HumanoidArm pSide);
}
