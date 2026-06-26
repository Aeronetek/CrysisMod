package com.blaster.crysismod.client.render.entity.living;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.JungleFrogModel;
import com.blaster.crysismod.entity.living.JungleFrogEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class JungleFrogRenderer extends MobRenderer<JungleFrogEntity, JungleFrogModel<JungleFrogEntity>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID, "textures/entity/jungle_frog.png");

    public JungleFrogRenderer(EntityRendererProvider.Context context) {
        super(context, new JungleFrogModel<>(context.bakeLayer(JungleFrogModel.LAYER_LOCATION)), 0.4F);
    }

    @Override
    public void render(JungleFrogEntity JungleFrog, float pEntityYaw, float pPartialTicks, PoseStack poseStack, MultiBufferSource source, int pPackedLight) {
        super.render(JungleFrog, pEntityYaw, pPartialTicks, poseStack, source, pPackedLight);
    }

    public ResourceLocation getTextureLocation(JungleFrogEntity entity) {
        return TEXTURE;
    }
}