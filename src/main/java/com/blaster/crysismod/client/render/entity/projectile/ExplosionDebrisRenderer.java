package com.blaster.crysismod.client.render.entity.projectile;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.ExplosionDebrisModel;
import com.blaster.crysismod.entity.projectile.ExplosionDebris;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class ExplosionDebrisRenderer extends GrenadeRenderer<ExplosionDebris> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/explosion_debris.png");

    public ExplosionDebrisRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(ExplosionDebris debris, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(debris.getSize(), debris.getSize(), debris.getSize());
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, debris.yRotO, debris.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(float2, debris.xRotO, debris.getXRot()) + 90.0f));
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(debris)));
        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
    }

    @Override
    public Model getModel(EntityRendererProvider.Context context) {
        return new ExplosionDebrisModel(context.bakeLayer(ExplosionDebrisModel.LAYER_LOCATION));
    }

    protected int getBlockLightLevel(ExplosionDebris debris, BlockPos pos) {
        return 15;
    }

    @Override
    public ResourceLocation getTextureLocation(ExplosionDebris debris) {
        return TEXTURE;
    }
}
