package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.AirBurstFragmentArrowModel;
import com.blaster.crysismod.client.model.CarbonImpactArrowModel;
import com.blaster.crysismod.entity.projectile.AirBurstFragmentArrow;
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

public class AirBurstFragmentArrowRenderer<T extends AirBurstFragmentArrow> extends EntityRenderer<T> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/air_burst_fragment_arrow.png");
    private final AirBurstFragmentArrowModel model;

    public AirBurstFragmentArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new AirBurstFragmentArrowModel(context.bakeLayer(CarbonImpactArrowModel.LAYER_LOCATION));
    }

    public void render(T arrow, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, arrow.yRotO, arrow.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(float2, arrow.xRotO, arrow.getXRot()) + 90.0f));
        float f1 = 0.5F;
        float f2 = 0.0F;
        float f9 = (float)arrow.shakeTime - f2;
        if (f9 > 0.0F) {
            float f10 = -Mth.sin(f9 * 3.0F) * f9;
            poseStack.mulPose(Axis.ZP.rotationDegrees(f10));
        }
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(arrow)));
        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(arrow, f1, f2, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(T p_114482_) {
        return TEXTURE;
    }
}