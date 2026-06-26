package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.mixin_interfaces.AnimatedHumanoid;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    // called before ItemInHandRendererMixin.java's renderArmWithItem() method
    // the point of this method is to update custom player animations if camera is first person.
    @Inject(method = "renderItemInHand", at=@At("HEAD"))
    private void renderItemInHand(PoseStack pPoseStack, Camera pActiveRenderInfo, float pPartialTicks, CallbackInfo ci) {
        AbstractClientPlayer player = Minecraft.getInstance().player;
        if (player == null)
            return;

        PlayerModel<AbstractClientPlayer> model = ((PlayerRenderer) Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(player)).getModel();
        AnimatedHumanoid humanoid = AnimatedHumanoid.get(model);

        if (NanosuitUtilities.HasANanosuitChestplate(player)) {
            NanosuitModel<LivingEntity> nanosuitModel = ClientProxy.GetFirstPersonNanosuitModel();
            nanosuitModel.leftArm.resetPose();
            nanosuitModel.rightArm.resetPose();
            humanoid.setupAnim(player, nanosuitModel);
        } else {
            humanoid.setupAnim(player, model);
        }
    }
}
