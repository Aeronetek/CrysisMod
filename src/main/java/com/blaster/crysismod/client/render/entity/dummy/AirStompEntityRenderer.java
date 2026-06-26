package com.blaster.crysismod.client.render.entity.dummy;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.AirStompEntityModel;
import com.blaster.crysismod.entity.dummy.AirStompEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class AirStompEntityRenderer extends EntityRenderer<AirStompEntity> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/air_stomp_entity.png");
    private final AirStompEntityModel<AirStompEntity> model;

    public AirStompEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new AirStompEntityModel<>(context.bakeLayer(AirStompEntityModel.LAYER_LOCATION));
    }

    public void render(AirStompEntity entity, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(entity.getSize(), 1, entity.getSize());
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entityCutout(getTextureLocation(entity)));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(entity, float1, float2, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(AirStompEntity entity) {
        return TEXTURE;
    }


}