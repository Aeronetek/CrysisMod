package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.FragGrenadeModel;
import com.blaster.crysismod.entity.projectile.Grenade;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class GrenadeRenderer<T extends Grenade> extends EntityRenderer<T> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/frag_grenade.png");
    protected Model model;

    public GrenadeRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = getModel(context);
    }

    public void render(T grenade, float float1, float float2, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.75f, 0.75f, 0.75f);
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(float2, grenade.yRotO, grenade.getYRot()) - 45.0f));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(float2, grenade.xRotO, grenade.getXRot()) + 90.0f));
        float f1 = 0.5F;
        float f2 = 0.0F;
        VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entitySolid(getTextureLocation(grenade)));
        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
        this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(grenade, f1, f2, poseStack, bufferSource, packedLight);
    }

    public Model getModel(EntityRendererProvider.Context context) {
        return new FragGrenadeModel(context.bakeLayer(FragGrenadeModel.LAYER_LOCATION));
    }

    @Override
    public ResourceLocation getTextureLocation(T missile) {
        return TEXTURE;
    }


}