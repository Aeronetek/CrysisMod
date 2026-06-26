package com.blaster.crysismod.client.model;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;

import java.awt.*;
// Made with Blockbench 4.5.2
// Exported for Minecraft version 1.17 - 1.18 with Mojang mappings
// Paste this class into your mod and generate all required imports


public class NewNanosuitModel<T extends LivingEntity> extends HumanoidModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "nanosuit"), "main");
    private static final ResourceLocation OVERLAY_TEXTURE_LOCATION = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/suit_mode_overlay.png");

    public static final Vector3f SCALE_FACTOR_FOR_OVERLAY = new Vector3f(0.05f);
    public static final Vector3f INVERSE_SCALE_FACTOR_FOR_OVERLAY = new Vector3f(-0.05f);

    public Color color = ModColors.CLEAR;
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart LeftArm;
    public final ModelPart RightArm;
    public final ModelPart LeftLeg;
    public final ModelPart RightLeg;
    public final ModelPart LeftBoot;
    public final ModelPart RightBoot;

    public NewNanosuitModel(ModelPart root) {
        super(root);
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.RightBoot = root.getChild("RightBoot");
        this.LeftBoot = root.getChild("LeftBoot");
    }

    @SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = Body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(64, 0).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(4.0F, 10.5F, 0.25F, 0.0F, -3.0107F, 0.0F));

        PartDefinition cube_r2 = Body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(64, 0).addBox(-1.5F, -3.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(-0.6F)), PartPose.offsetAndRotation(-4.0F, 10.5F, 0.25F, 0.0F, -0.1309F, 0.0F));

        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(40, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(40, 32).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-5.0F, 2.0F, 0.0F));

        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(32, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(48, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(5.0F, 2.0F, 0.0F));

        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-1.9F, 12.0F, 0.0F));

        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(1.9F, 12.0F, 0.0F));

        PartDefinition RightBoot = partdefinition.addOrReplaceChild("RightBoot", CubeListBuilder.create().texOffs(16, 72).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 72).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(-1.9F, 12.0F, 0.0F));

        PartDefinition LeftBoot = partdefinition.addOrReplaceChild("LeftBoot", CubeListBuilder.create().texOffs(16, 64).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 64).addBox(-2.0F, 8.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(1.9F, 12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }


    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

    }

    public static ResourceLocation getOverLayLocation(){
        return OVERLAY_TEXTURE_LOCATION;
    }

    public static RenderType getOverlayRendertype() {
        return RenderType.entityTranslucentEmissive(NewNanosuitModel.getOverLayLocation());
    }
    public static VertexConsumer getOverlayVertexConsumer(MultiBufferSource bufferSource) {
        return bufferSource.getBuffer(NewNanosuitModel.getOverlayRendertype());
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        MultiBufferSource bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
        // render normally
        Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        LeftBoot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        RightBoot.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        // Overlay time. Let's scale these model pieces so that when rendered again they don't cause z fighting
        Head.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        Body.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        LeftArm.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        RightArm.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        LeftLeg.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        RightLeg.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        LeftBoot.offsetScale(SCALE_FACTOR_FOR_OVERLAY);
        RightBoot.offsetScale(SCALE_FACTOR_FOR_OVERLAY); {
            // let's set our overlay color to what I WANT not what was sent into the method!
            // we divide by 255, because graphics programmers like to deal with colors on a range of 0.0-1.0 not 0-255
            // 255 / 255 == 1, and 0 / 255 = 0, so we can deduce that any number between 0-255 when divided by 255 will be the right number between 0.0 and 1.0.
            red = color.getRed() / 255f;
            green = color.getGreen() / 255f;
            blue = color.getBlue() / 255f;
            alpha = color.getAlpha() / 255f; {
                // we call bufferSource.getBuffer(RenderType.entityTranslucentEmissive(getOverLayLocation()))
                // where bufferSource.getBuffer() returns a vertex consumer that we may pass on to the render method of the model piece,
                // RenderType.entityTranslucentEmissive() returns a glow shader which will make our piece glow
                // getOverLayLocation() is the path to our texture you can go look at it above this method
                VertexConsumer overlayConsumer = NewNanosuitModel.getOverlayVertexConsumer(bufferSource);
                Head.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                Body.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                LeftArm.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                RightArm.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                LeftLeg.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                RightLeg.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                LeftBoot.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
                RightBoot.render(poseStack, overlayConsumer, packedLight, packedOverlay, red, green, blue, alpha);
            }
            // Overlay complete. Let's scale these model pieces back so that when rendered normally next time they won't still be scaled up
            Head.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            Body.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            LeftArm.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            RightArm.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            LeftLeg.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            RightLeg.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            LeftBoot.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
            RightBoot.offsetScale(INVERSE_SCALE_FACTOR_FOR_OVERLAY);
        }
    }

}