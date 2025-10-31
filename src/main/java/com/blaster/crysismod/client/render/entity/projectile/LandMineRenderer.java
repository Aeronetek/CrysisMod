package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.LandMineModel;
import com.blaster.crysismod.entity.projectile.LandMine;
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

public class LandMineRenderer extends EntityRenderer<LandMine> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/land_mine.png");
    private final LandMineModel model;

    public LandMineRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new LandMineModel(context.bakeLayer(LandMineModel.LAYER_LOCATION));
    }

    public void render(LandMine landMine, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.25f, 0.25f, 0.25f);
        poseStack.translate(0.0f, 1.75f, 0.0f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, landMine.yRotO, landMine.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.XP.rotationDegrees(180f));
        float f1 = 0.5F;
        float f2 = 0.0F;
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(landMine)));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(landMine, f1, f2, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(LandMine landMine) {
        return TEXTURE;
    }


}