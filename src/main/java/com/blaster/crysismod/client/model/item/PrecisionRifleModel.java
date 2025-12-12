package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.PrecisionRifleAnimations;
import com.blaster.crysismod.client.render.item.PrecisionRifleRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class PrecisionRifleModel extends AnimatableItemModel<PrecisionRifleRenderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "scar"), "main");

	public PrecisionRifleModel() {
		super(PrecisionRifleModel.LAYER_LOCATION, "right_arm", "left_arm", 4.0f);
	}

	public static @NotNull LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.25F, 0.0F, 0.0F));

        PartDefinition precision_rifle = right_arm.addOrReplaceChild("precision_rifle", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5F, 65.0F, -8.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition head = precision_rifle.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-17.5F, -21.0F, -17.0F, 3.0F, 3.0F, 20.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.0F, -25.0F, -24.0F, 2.0F, 2.0F, 25.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.6F, -25.6F, -32.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.6F, -23.6F, -32.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.6F, -25.6F, -32.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-15.6F, -25.6F, -32.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-15.6F, -25.6F, -26.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.6F, -25.6F, -26.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.0F, -22.0F, 0.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-0.7F, -0.8F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.3F, -21.0F, 2.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-0.04F, -0.4F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.5F, -21.0F, 2.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition body = precision_rifle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -10.0F, -34.0F, 4.0F, 4.0F, 44.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(0.0F, -10.0F, -14.0F, 1.0F, 6.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-5.0F, -10.0F, -14.0F, 1.0F, 6.0F, 24.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -6.0F, -24.0F, 4.0F, 2.0F, 34.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -4.0F, -38.0F, 4.0F, 2.0F, 54.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -2.0F, -28.0F, 3.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -12.0F, -24.0F, 4.0F, 2.0F, 34.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, 6.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, 2.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -2.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -6.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -10.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -14.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -18.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -13.0F, -22.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -11.0F, -28.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-4.0F, -11.0F, -32.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.8F, -14.8F, 4.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.8F, -14.8F, -8.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.4F, -17.4F, -17.6F, 0.0F, 3.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -17.4F, -17.6F, 0.0F, 3.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -17.2F, -17.6F, 3.0F, 0.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -14.4F, -17.6F, 3.0F, 0.0F, 22.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.2F, -18.2F, -8.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -16.8F, 4.4F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.0F, -16.8F, -17.8F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.6F, -18.2F, -8.0F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -17.5F, -8.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.4F, -14.3F, -8.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.0F, -17.8F, 4.4F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.8F, -17.8F, 4.4F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.8F, -17.8F, 4.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.8F, -14.8F, -19.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-3.8F, -17.8F, -19.6F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-2.8F, -17.8F, -19.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-1.0F, -17.8F, -19.6F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, 0.0F, 18.0F));

        PartDefinition cube_r3 = body.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(3.5F, -3.6F, -6.0F, 1.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9924F, -1.8628F, -22.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition cube_r4 = body.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -2.0F, -6.0F, 1.0F, 4.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.9924F, -1.8628F, -22.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition handle = precision_rifle.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(0, 0).addBox(-18.0F, -18.0F, 38.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.0F, -12.0F, 31.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-16.0F, -17.2F, 33.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.02F, -18.5228F, 38.9015F, 4.0F, 18.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-17.0F, -18.0F, 23.0F, 2.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.02F, -2.5228F, 36.9015F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.02F, -1.5228F, 44.9015F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.02F, -9.2228F, 38.0015F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.02F, -6.4228F, 38.0015F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r5 = handle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.2F, -1.0F, -2.8F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.8F, -17.0F, 26.0F, 0.0F, 0.0F, 0.3927F));

        PartDefinition cube_r6 = handle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(0.6F, -1.6F, -2.8F, 0.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-17.2F, -17.0F, 26.0F, 0.0F, 0.0F, -0.3927F));

        PartDefinition cube_r7 = handle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -2.5F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-0.5F, -2.5F, 0.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-15.5F, -16.6706F, 36.3883F, -0.7854F, 0.0F, 0.0F));

        PartDefinition stock = precision_rifle.addOrReplaceChild("stock", CubeListBuilder.create().texOffs(0, 0).addBox(-18.0F, -26.0F, 44.0F, 4.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.0F, -26.0F, 54.0F, 4.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.0F, -20.0F, 60.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-18.0F, -14.0F, 57.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(16.0F, 16.0F, -16.0F));

        PartDefinition cube_r8 = stock.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 0).addBox(-1.2F, -0.6F, -7.4F, 3.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, -21.788F, 50.4398F, 0.3927F, 0.0F, 0.0F));

        PartDefinition cube_r9 = stock.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.1716F, -1.1716F, 4.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-16.0F, -15.8284F, 56.1716F, 0.3927F, 0.0F, 0.0F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 65).addBox(-10.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(26.75F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

	@Override
	public void setupAnim(PrecisionRifleRenderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);

        this.animate(pRenderer.idle, PrecisionRifleAnimations.IDLE, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.aim, PrecisionRifleAnimations.AIM, pRenderer.getAgeInTicks(), 1.0f);
        this.animate(pRenderer.fire, PrecisionRifleAnimations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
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