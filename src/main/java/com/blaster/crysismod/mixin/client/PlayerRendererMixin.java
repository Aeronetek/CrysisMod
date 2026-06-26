package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {

    // an easy way to cast this to a PlayerRenderer
    PlayerRenderer getThis() {
        return (PlayerRenderer) (Object) this;
    }

    @Inject(method = "renderHand", at = @At("HEAD"), cancellable = true)
    public void renderHand(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, AbstractClientPlayer pPlayer, ModelPart pRendererArm, ModelPart pRendererArmwear, CallbackInfo ci){
        if (NanosuitUtilities.HasANanosuitChestplate(pPlayer)) {
            PlayerAnimationStates states = PlayerAnimationStates.get(pPlayer);

            if (!states.hasActiveAnimation()) {
                ModelPart arm = pRendererArm == getThis().getModel().leftArm ? ClientProxy.GetFirstPersonNanosuitModel().leftArm : ClientProxy.GetFirstPersonNanosuitModel().rightArm;
                PlayerRendererMixin.RenderHandWithoutSpecialAnimation(pPoseStack, pBuffer, pCombinedLight, pPlayer, arm);
            } else {

                PlayerRendererMixin.RenderHandWithSpecialAnimation(pPoseStack, pBuffer, pCombinedLight, pPlayer);

            }

            ci.cancel();
        }
    }

    private static void RenderHandWithoutSpecialAnimation(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, AbstractClientPlayer pPlayer, ModelPart pRendererArm) {
        ItemStack stack = NanosuitUtilities.ForceGetNanosuitChestItemStack(pPlayer);

        pRendererArm.xRot = 0.0F;

        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(pPlayer);

        ResourceLocation texture = new ResourceLocation(NanosuitItem.GetTexture(stack, nanosuit));
        {
            VertexConsumer arm = pBuffer.getBuffer(RenderType.armorCutoutNoCull(texture));
            pRendererArm.render(pPoseStack, arm, pCombinedLight, OverlayTexture.NO_OVERLAY);
        }

        if (nanosuit == null)
            return;

        pRendererArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY);
        {
            NanosuitModel<LivingEntity> model = ClientProxy.GetFirstPersonNanosuitModel();

            Color color = nanosuit.getOverlayColor();
            model.overlayTexture = nanosuit.getOverlayTexture();

            VertexConsumer overlay = model.getOverlayVertexConsumer(pBuffer);
            pRendererArm.render(pPoseStack, overlay, pCombinedLight, OverlayTexture.NO_OVERLAY, (float) color.getRed() / 255.0f, (float) color.getGreen() / 255.0f, (float) color.getBlue() / 255.0f, (float) color.getAlpha() / 255.0f);

        }
        pRendererArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);
    }

    private static void RenderHandWithSpecialAnimation(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, AbstractClientPlayer pPlayer) {
        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(pPlayer);

        if (nanosuit == null)
            return;

        if (!pPoseStack.clear()) {
            // delete a pose
            pPoseStack.popPose();
            // add new ones to balance the stack
            pPoseStack.pushPose();
        }

        pPoseStack.mulPose(Axis.XP.rotationDegrees(200));
        pPoseStack.mulPose(Axis.YP.rotationDegrees(
        180 +
                Mth.lerp(Minecraft.getInstance().getPartialTick(), pPlayer.yBodyRotO, pPlayer.yBodyRot) -
                Mth.lerp(Minecraft.getInstance().getPartialTick(), pPlayer.yHeadRotO, pPlayer.yHeadRot)
            )
        );
        pPoseStack.translate(0, 0.25, 0.0f);

        ItemStack stack = NanosuitUtilities.ForceGetNanosuitChestItemStack(pPlayer);

        NanosuitModel<LivingEntity> model = ClientProxy.GetFirstPersonNanosuitModel();

        ModelPart leftArm = model.leftArm;
        ModelPart rightArm = model.rightArm;

        ResourceLocation texture = new ResourceLocation(NanosuitItem.GetTexture(stack, nanosuit));
        {
            VertexConsumer arm = pBuffer.getBuffer(RenderType.armorCutoutNoCull(texture));

            leftArm.render(pPoseStack, arm, pCombinedLight, OverlayTexture.NO_OVERLAY);
            rightArm.render(pPoseStack, arm, pCombinedLight, OverlayTexture.NO_OVERLAY);
        }

        model.overlayTexture = nanosuit.getOverlayTexture();
        VertexConsumer overlay = model.getOverlayVertexConsumer(pBuffer);
        {
            Color color = nanosuit.getOverlayColor(nanosuit.getSuitMode());
            float r = color.getRed() / 255.f;
            float g = color.getGreen() / 255.f;
            float b = color.getBlue() / 255.f;
            float a = color.getAlpha() / 255.f;

            leftArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY);
            {
                leftArm.render(pPoseStack, overlay, pCombinedLight, OverlayTexture.NO_OVERLAY, r, g, b, a);
            }
            leftArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);

            rightArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY);
            {
                rightArm.render(pPoseStack, overlay, pCombinedLight, OverlayTexture.NO_OVERLAY, r, g, b, a);
            }
            rightArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);
        }
    }

    @Inject(method = "setModelProperties", at = @At("RETURN"))
    private void setModelProperties(AbstractClientPlayer pClientPlayer, CallbackInfo ci) {
        if (NanosuitUtilities.HasNanosuit(pClientPlayer)) {
            getThis().getModel().setAllVisible(false);
        } else {
            if (NanosuitUtilities.HasANanosuitHelmet(pClientPlayer)) {
                getThis().getModel().head.visible = false;
                getThis().getModel().hat.visible = false;
            }
            if (NanosuitUtilities.HasANanosuitChestplate(pClientPlayer)) {
                getThis().getModel().body.visible = false;
                getThis().getModel().jacket.visible = false;
                getThis().getModel().leftArm.visible = false;
                getThis().getModel().leftSleeve.visible = false;
                getThis().getModel().rightArm.visible = false;
                getThis().getModel().rightSleeve.visible = false;
            }
            if (NanosuitUtilities.HasANanosuitLeggings(pClientPlayer) && NanosuitUtilities.HasANanosuitBoots(pClientPlayer)) {
                getThis().getModel().leftLeg.visible = false;
                getThis().getModel().leftPants.visible = false;
                getThis().getModel().rightLeg.visible = false;
                getThis().getModel().rightPants.visible = false;
            }
        }
    }
}
