package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.ScarAnimations;
import com.blaster.crysismod.client.render.item.ScarRenderer;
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

public class ScarModel extends AnimatableItemModel<ScarRenderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "scar"), "main");

	public ScarModel() {
		super(ScarModel.LAYER_LOCATION, "right_arm", "left_arm", 4.0f);
	}

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.25F, 0.0F, 0.0F));

        PartDefinition scar = right_arm.addOrReplaceChild("scar", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5F, 50.0F, -10.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = scar.addOrReplaceChild("head", CubeListBuilder.create().texOffs(65, 82).addBox(-18.0F, -28.0F, -22.0F, 4.0F, 8.0F, 30.0F, new CubeDeformation(0.0F))
                .texOffs(150, 25).addBox(-18.0F, -26.0F, -32.0F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(51, 156).addBox(-18.0F, -36.0F, -8.0F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition body = scar.addOrReplaceChild("body", CubeListBuilder.create().texOffs(65, 121).addBox(-4.0F, -12.0F, -26.0F, 4.0F, 10.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(122, 121).addBox(0.0F, -10.0F, -26.0F, 1.0F, 8.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(0, 130).addBox(-5.0F, -10.0F, -26.0F, 1.0F, 8.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(159, 87).addBox(-4.0F, -2.0F, -20.0F, 4.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(134, 64).addBox(-6.0F, -8.0F, -40.0F, 8.0F, 4.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(65, 0).addBox(-4.0F, -16.0F, -48.0F, 4.0F, 2.0F, 38.0F, new CubeDeformation(0.0F))
                .texOffs(134, 116).addBox(-4.0F, -17.0F, -46.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(51, 139).addBox(-4.0F, -17.0F, -42.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(51, 143).addBox(-4.0F, -17.0F, -38.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(51, 147).addBox(-4.0F, -17.0F, -34.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(147, 116).addBox(-4.0F, -17.0F, -30.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(51, 151).addBox(-4.0F, -17.0F, -26.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(109, 156).addBox(-4.0F, -17.0F, -22.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(109, 160).addBox(-4.0F, -17.0F, -18.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(160, 113).addBox(-4.0F, -17.0F, -14.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(160, 117).addBox(-4.0F, -17.0F, -10.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(109, 164).addBox(-4.0F, -17.0F, -6.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(46, 163).addBox(-1.0F, -18.0F, -6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(46, 166).addBox(-4.0F, -18.0F, -6.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(64, 130).addBox(-1.8F, -18.0F, -6.0F, 0.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(159, 100).addBox(-4.0F, -16.0F, -10.0F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 0.0F, 18.0F));

        PartDefinition cube_r2 = body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(80, 156).addBox(-4.0F, -5.0223F, -6.8197F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 163).addBox(-2.0F, -1.5F, -4.5F, 4.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -12.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(51, 130).addBox(-4.0F, -3.5F, -2.0F, 4.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, -10.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition handle = scar.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(23, 163).addBox(-18.0F, -10.0F, 17.0F, 4.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r5 = handle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(109, 168).addBox(-16.0F, -26.0F, 10.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(46, 171).addBox(-18.0F, -17.9F, 6.0F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(150, 0).addBox(-18.0F, -24.0F, -1.0F, 4.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r6 = handle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(155, 154).addBox(-18.02F, -12.0F, 26.0F, 4.0F, 20.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

        PartDefinition stock = scar.addOrReplaceChild("stock", CubeListBuilder.create().texOffs(65, 41).addBox(-18.0F, -28.0F, 32.0F, 4.0F, 10.0F, 30.0F, new CubeDeformation(0.0F))
                .texOffs(134, 87).addBox(-18.0F, -30.0F, 54.0F, 4.0F, 20.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r7 = stock.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(122, 154).addBox(-18.0F, -34.0F, 34.0F, 4.0F, 4.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 65).addBox(-10.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(26.75F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

	@Override
	public void setupAnim(ScarRenderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);

        this.animate(pRenderer.idle, ScarAnimations.IDLE, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.aim, ScarAnimations.AIM, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.fire, ScarAnimations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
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