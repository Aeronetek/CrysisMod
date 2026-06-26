package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.io.filefilter.PathEqualsFileFilter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @ModifyVariable(method = "renderArmWithItem", at = @At("LOAD"), ordinal = 6)
    private float renderArmWithItem(float pOriginal, AbstractClientPlayer pPlayer, float pPartialTicks, float pPitch, InteractionHand pHand, float pSwingProgress, ItemStack pStack, float pEquippedProgress, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight) {
        Nanosuit suit = ICrysisModPlayer.Cast(pPlayer).getNanosuit();
        if (suit != null){
            float percent = suit.getCloakAnimationPercent();
            if (percent > 0)
                return percent * 2;
        }
        return pOriginal;
    }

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
                this.renderPlayerArm(pPoseStack, pBuffer, pCombinedLight, pEquippedProgress, pSwingProgress, humanoidarm);
                ci.cancel();
            }
        }
    }

    @Shadow
    protected abstract void renderPlayerArm(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, float pEquippedProgress, float pSwingProgress, HumanoidArm pSide);
}