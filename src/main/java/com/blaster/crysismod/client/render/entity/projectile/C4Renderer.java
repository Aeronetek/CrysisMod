package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.C4Model;
import com.blaster.crysismod.entity.projectile.C4;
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

public class C4Renderer extends EntityRenderer<C4> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/c4.png");
    private final C4Model model;

    public C4Renderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new C4Model(context.bakeLayer(C4Model.LAYER_LOCATION));
    }

    public void render(C4 c4, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.15f, 0.15f, 0.15f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, c4.yRotO, c4.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(180));
        float yRot = 0.5F;
        float partialTick = 0.0F;
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(c4)));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(c4, yRot, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(C4 c4) {
        return TEXTURE;
    }


}