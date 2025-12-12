package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.Fy71Animations;
import com.blaster.crysismod.client.render.item.Fy71Renderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class Fy71Model extends AnimatableItemModel<Fy71Renderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "fy71"), "main");

	public Fy71Model() {
		super(Fy71Model.LAYER_LOCATION, "right_arm", "left_arm", 4.0f);
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.25F, 0.0F, 0.0F));

        PartDefinition fy71 = right_arm.addOrReplaceChild("fy71", CubeListBuilder.create(), PartPose.offsetAndRotation(2.25F, 52.0F, -8.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = fy71.addOrReplaceChild("head", CubeListBuilder.create().texOffs(65, 75).addBox(-13.5F, -21.5F, -16.5F, 3.0F, 5.0F, 23.0F, new CubeDeformation(0.0F))
                .texOffs(141, 93).addBox(-13.25F, -21.5F, -24.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition body = fy71.addOrReplaceChild("body", CubeListBuilder.create().texOffs(65, 42).addBox(-3.0F, -9.5F, -22.5F, 3.0F, 8.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(40, 143).addBox(-0.25F, -12.5F, -19.5F, 1.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(82, 145).addBox(-0.25F, -12.5F, -6.0F, 1.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(42, 130).addBox(-0.25F, -7.5F, -15.0F, 1.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(128, 137).addBox(-0.25F, -12.5F, -15.0F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(145, 104).addBox(-4.0F, -12.5F, -6.0F, 1.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(107, 135).addBox(-4.0F, -7.5F, -15.0F, 1.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(147, 56).addBox(-4.0F, -12.5F, -19.5F, 1.0F, 8.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(19, 142).addBox(-4.0F, -12.5F, -15.0F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(65, 104).addBox(-3.0F, -13.0F, -19.5F, 3.0F, 1.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(120, 56).addBox(-2.75F, -13.0F, -30.0F, 2.0F, 1.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(120, 69).addBox(-3.0F, -13.75F, -4.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(131, 69).addBox(-3.0F, -13.75F, -7.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(142, 70).addBox(-3.0F, -13.75F, -10.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(145, 118).addBox(-3.0F, -13.75F, -13.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(148, 16).addBox(-3.0F, -13.75F, -16.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(148, 20).addBox(-3.0F, -13.75F, -19.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(148, 24).addBox(-3.0F, -13.75F, -27.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(148, 27).addBox(-2.125F, -13.0F, -43.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(148, 39).addBox(-1.425F, -13.75F, -43.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(123, 73).addBox(-1.755F, -12.9F, -43.5F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(126, 73).addBox(-0.96F, -12.9F, -43.5F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(148, 33).addBox(-1.0F, -14.5F, -27.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(148, 36).addBox(-3.25F, -14.5F, -27.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 93).addBox(-3.0F, -2.0F, -15.0F, 3.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(65, 0).addBox(-3.0F, -12.0F, -39.0F, 3.0F, 3.0F, 38.0F, new CubeDeformation(0.0F))
                .texOffs(148, 9).addBox(-2.375F, -9.4295F, -44.25F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 0.0F, 13.5F));

        PartDefinition cube_r1 = body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(19, 130).addBox(-3.0F, -3.7667F, -5.1148F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(65, 124).addBox(-2.85F, -0.8897F, -8.4001F, 3.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -21.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(95, 145).addBox(-2.375F, -2.4295F, -2.25F, 2.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, -39.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(53, 143).addBox(-2.75F, -7.25F, 3.375F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(148, 0).addBox(-3.0F, -6.225F, 1.875F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, -7.5F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(129, 73).addBox(0.72F, 0.75F, 0.0F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -13.5F, -43.5F, 0.0F, 0.0F, 0.3927F));

        PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(120, 73).addBox(-0.42F, 0.75F, 0.0F, 0.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -13.5F, -43.5F, 0.0F, 0.0F, -0.3927F));

        PartDefinition handle = fy71.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(108, 122).addBox(-13.5F, -8.0F, 8.25F, 3.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition cube_r7 = handle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(82, 137).addBox(-12.25F, -20.0F, 7.5F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r8 = handle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(63, 137).addBox(-13.5F, 0.8827F, -0.9F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, 6.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r9 = handle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(135, 122).addBox(-13.5F, -5.0F, -1.8F, 3.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.5F, 6.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r10 = handle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(90, 124).addBox(-13.515F, -9.0F, 19.5F, 3.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition stock = fy71.addOrReplaceChild("stock", CubeListBuilder.create().texOffs(118, 75).addBox(-13.5F, -18.0F, 27.0F, 3.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(120, 42).addBox(-13.5F, -20.0F, 30.0F, 3.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(0, 130).addBox(-13.5F, -19.5F, 40.5F, 3.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition cube_r11 = stock.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(108, 104).addBox(-1.5F, -1.25F, -14.473F, 3.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -9.0F, 40.5F, -0.3927F, 0.0F, 0.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 65).addBox(-10.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(26.75F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

	@Override
	public void setupAnim(Fy71Renderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);

        this.animate(pRenderer.idle, Fy71Animations.IDLE, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.aim, Fy71Animations.AIM, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.fire, Fy71Animations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
	}

	@Override
	public void firstPersonTransform(PoseStack pPoseStack) {
		// move the players arms down
		pPoseStack.translate(0, -0.65, -0.15);
		super.firstPersonTransform(pPoseStack);
	}
	@Override
	public void thirdPersonTransform(PoseStack pPoseStack) {
		// move the players arms down
		pPoseStack.translate(-0.375, -0.15, 0.65);
		super.thirdPersonTransform(pPoseStack);
	}
}