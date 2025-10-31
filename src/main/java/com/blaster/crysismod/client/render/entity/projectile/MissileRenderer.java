package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.MissileModel;
import com.blaster.crysismod.entity.projectile.Missile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class MissileRenderer extends EntityRenderer<Missile> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/missile.png");
    private final MissileModel model;

    public MissileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new MissileModel(context.bakeLayer(MissileModel.LAYER_LOCATION));
    }

    public void render(Missile missile, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, missile.yRotO, missile.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(float2, missile.xRotO, missile.getXRot()) + 90.0f));
        float f1 = 0.5F;
        float f2 = 0.0F;
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(missile)));
        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(missile, f1, f2, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Missile missile) {
        return TEXTURE;
    }


}