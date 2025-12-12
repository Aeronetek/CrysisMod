package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {

    boolean hasNanosuitChestplate = false;

    // an easy way to cast this to a PlayerRenderer
    PlayerRenderer getThis() {
        return (PlayerRenderer) (Object) this;
    }

    @ModifyVariable(method = "renderHand", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    public ModelPart modifyModelBeforeRenderHand(ModelPart pRendererArm, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, @NotNull AbstractClientPlayer pPlayer, ModelPart pRendererArmwear) {
        hasNanosuitChestplate = NanosuitUtilities.hasANanosuitChestplate(pPlayer);
        if (hasNanosuitChestplate) {
            if (pRendererArm == getThis().getModel().leftArm)
                return ClientProxy.getFirstPersonNanosuitModel().leftArm;
            return ClientProxy.getFirstPersonNanosuitModel().rightArm;
        }
        return pRendererArm;
    }

    @Inject(method = "renderHand", at = @At("HEAD"), cancellable = true)
    public void renderHand(PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, AbstractClientPlayer pPlayer, ModelPart pRendererArm, ModelPart pRendererArmwear, CallbackInfo ci){

        pRendererArm.zRot = 0.0F; // Deleteme
        pRendererArm.yRot = 0.0F;

        PlayerAnimationStates states = PlayerAnimationStates.get(pPlayer);
        // if we are not animating the hands then lets just render the arm normally but using the nanosuit model
        if (!states.hasActiveAnimation()) {
            ItemStack stack = NanosuitUtilities.getNanosuitChestItemStack(pPlayer);
            if (stack == null)
                return;

            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(pPlayer);
            if (nanosuit == null) {
                if (hasNanosuitChestplate) {
                    NanosuitItem item = (NanosuitItem) stack.getItem();
                    pRendererArm.xRot = 0.0F;
                    pRendererArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entitySolid(new ResourceLocation(item.getArmorTexture(stack, pPlayer, EquipmentSlot.CHEST, "")))), pCombinedLight, OverlayTexture.NO_OVERLAY);

                    ci.cancel();
                }
                return;
            }

            NanosuitItem item = (NanosuitItem) stack.getItem();

            pRendererArm.xRot = 0.0F;
            pRendererArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entitySolid(new ResourceLocation(item.getArmorTexture(stack, pPlayer, EquipmentSlot.CHEST, "")))), pCombinedLight, OverlayTexture.NO_OVERLAY);

            pRendererArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY); {

                Color color = nanosuit.getOverlayColor(PlayerData.getMode(pPlayer));
                pRendererArm.render(pPoseStack, pBuffer.getBuffer(NanosuitModel.getOverlayRendertype()), pCombinedLight, OverlayTexture.NO_OVERLAY, (float) color.getRed() / 255.0f, (float) color.getGreen() / 255.0f, (float) color.getBlue() / 255.0f, (float) color.getAlpha() / 255.0f);

            } pRendererArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);

            ci.cancel();
        } else if (hasNanosuitChestplate) {
            if (!pPoseStack.clear()) {
                // delete a pose
                pPoseStack.popPose();
                // add new ones to balance the stack
                pPoseStack.pushPose();
            }
            NanosuitItem item = NanosuitUtilities.getNanosuitChestplate(pPlayer);
            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(pPlayer);
            if (nanosuit == null)
                return;

            ResourceLocation texture = new ResourceLocation(NanosuitItem.getTexture(pPlayer.getItemBySlot(EquipmentSlot.CHEST), pPlayer, EquipmentSlot.CHEST, null));

            pPoseStack.mulPose(Axis.XP.rotationDegrees(200));
            pPoseStack.mulPose(Axis.YP.rotationDegrees(
            180 +
                    Mth.lerp(Minecraft.getInstance().getPartialTick(), pPlayer.yBodyRotO, pPlayer.yBodyRot) -
                    Mth.lerp(Minecraft.getInstance().getPartialTick(), pPlayer.yHeadRotO, pPlayer.yHeadRot)
                )
            );
            pPoseStack.translate(0, 0.25, 0.0f);

            SuitMode mode = PlayerData.getMode(pPlayer);
                                                                               // Purple \/. it indicates that we failed to retrieve the correct color
            Color color = item != null ? nanosuit.getOverlayColor(mode) : new Color(80, 37, 255, 255);

            ModelPart leftArm = ClientProxy.getFirstPersonNanosuitModel().leftArm; {
                leftArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entitySolid(texture)), pCombinedLight, OverlayTexture.NO_OVERLAY, 1.0f, 1.0f, 1.0f, 1.0f);
                leftArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY);
                leftArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(NanosuitModel.getOverLayLocation())), pCombinedLight, OverlayTexture.NO_OVERLAY, color.getRed()/255f, color.getGreen()/255f, color.getBlue()/255f, color.getAlpha()/255f);
                leftArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            }
            ModelPart rightArm = ClientProxy.getFirstPersonNanosuitModel().rightArm; {
                rightArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entitySolid(texture)), pCombinedLight, OverlayTexture.NO_OVERLAY, 1.0f, 1.0f, 1.0f, 1.0f);
                rightArm.offsetScale(NanosuitModel.SCALE_FACTOR_FOR_OVERLAY);
                rightArm.render(pPoseStack, pBuffer.getBuffer(RenderType.entityTranslucentEmissive(NanosuitModel.getOverLayLocation())), pCombinedLight, OverlayTexture.NO_OVERLAY, color.getRed()/255f, color.getGreen()/255f, color.getBlue()/255f, color.getAlpha()/255f);
                rightArm.offsetScale(NanosuitModel.INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            }

            ci.cancel();
        }

    }
}
