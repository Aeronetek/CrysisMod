package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.ShotgunAnimations;
import com.blaster.crysismod.client.render.item.ShotgunRenderer;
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

public class ShotgunModel extends AnimatableItemModel<ShotgunRenderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "shotgun"), "main");

	public ShotgunModel() {
		super(ShotgunModel.LAYER_LOCATION, "right_arm", "left_arm", 4.0f);
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.25F, 0.0F, 0.0F));

        PartDefinition shotgun = right_arm.addOrReplaceChild("shotgun", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0F, 52.0F, -1.25F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = shotgun.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-13.25F, -18.5F, -23.25F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-12.875F, -24.0F, -24.0F, 2.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-11.925F, -26.0F, -22.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-12.625F, -21.0F, -16.5F, 1.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(0.075F, -0.875F, -0.75F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-12.0F, -24.0F, -21.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition body = shotgun.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -12.5F, -36.0F, 3.0F, 8.0F, 33.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.15F, -9.5F, -3.0F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -4.0F, -36.0F, 3.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -9.0F, -22.5F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -9.0F, -36.0F, 1.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.25F, -9.0F, -36.0F, 1.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.25F, -9.0F, -22.5F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -9.5F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.375F, -13.75F, -12.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.1F, -13.75F, -12.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -13.0F, -13.5F, 3.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, 0.0F, 13.5F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-1.6F, -0.25F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(0.125F, -0.25F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -13.5F, -6.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(0.075F, 0.5F, 0.75F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -13.5F, -48.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -5.7F, 0.375F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, -7.5F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-3.25F, -4.125F, -6.0F, 1.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -30.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -3.0F, -6.0F, 1.0F, 3.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -30.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition handle = shotgun.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(0, 0).addBox(-13.5F, -16.5F, 13.5F, 3.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.5F, -12.5F, 8.25F, 3.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition cube_r7 = handle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.7667F, -5.1148F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5F, -15.0F, 25.5F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r8 = handle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 0).addBox(-13.515F, 4.0F, 18.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.515F, -9.0F, 19.5F, 3.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r9 = handle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 0).addBox(-12.25F, -20.0F, 7.5F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -3.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r10 = handle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -9.5182F, 0.7993F, 3.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.5F, -10.5F, 7.5F, 0.3927F, 0.0F, 0.0F));

        PartDefinition stock = shotgun.addOrReplaceChild("stock", CubeListBuilder.create().texOffs(0, 0).addBox(-13.5F, -21.0F, 27.0F, 3.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.5F, -22.5F, 34.5F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.5F, -24.5F, 30.0F, 3.0F, 2.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-13.5F, -24.0F, 40.5F, 3.0F, 12.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(12.0F, 12.0F, -12.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 65).addBox(-10.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(26.75F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

	@Override
	public void setupAnim(ShotgunRenderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);

        this.animate(pRenderer.idle, ShotgunAnimations.IDLE, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.aim, ShotgunAnimations.AIM, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.fire, ShotgunAnimations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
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