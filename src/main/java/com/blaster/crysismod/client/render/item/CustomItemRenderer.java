package com.blaster.crysismod.client.render.item;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public class CustomItemRenderer {

    public ModelPart rightArm;
    public ModelPart leftArm;
    public float scale = 1.0f;
    public float inverseScale = 1.0f;


    public CustomItemRenderer() {
        super();
    }

    public boolean render(ItemStack pItemStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, int pCombinedOverlay) {
        return false;
    }
    public boolean preRender(@Nullable LivingEntity pEntity, ItemStack pItemStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pCombinedLight, int pCombinedOverlay) {
        return false;
    }

    public void sendAnimationTrigger(int i) {

    }

}
