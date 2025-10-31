package com.blaster.crysismod.client.render.entity.explosive;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.ExplosiveBarrelModel;
import com.blaster.crysismod.entity.explosive.ExplosiveBarrel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class ExplosiveBarrelRenderer extends EntityRenderer<ExplosiveBarrel> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/explosive_barrel.png");
    private ExplosiveBarrelModel model;

    public ExplosiveBarrelRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new ExplosiveBarrelModel(context.bakeLayer(ExplosiveBarrelModel.LAYER_LOCATION));
    }

    public void render(ExplosiveBarrel barrel, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        float f1 = 0.5F;
        float f2 = 0.0F;
        poseStack.scale(1.2f,1.2f,1.2f);
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(barrel)));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(barrel, f1, f2, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(ExplosiveBarrel barrel) {
        return TEXTURE;
    }


}