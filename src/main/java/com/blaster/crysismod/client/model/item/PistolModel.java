package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.PistolAnimations;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.PistolRenderer;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;

// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class PistolModel extends AnimatableItemModel<PistolRenderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "pistol"), "main");
	private final ModelPart arm;
	private final ModelPart pistol;
	private final ModelPart head;
	private final ModelPart handle;
	private final ModelPart clip;
	private final ModelPart trigger;

	public PistolModel() {
		super(PistolModel.LAYER_LOCATION);
		this.arm = root.getChild("arm");
		this.pistol = this.arm.getChild("pistol");
		this.head = this.pistol.getChild("head");
		this.handle = this.pistol.getChild("handle");
		this.clip = this.pistol.getChild("clip");
		this.trigger = this.pistol.getChild("trigger");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition arm = partdefinition.addOrReplaceChild("arm", CubeListBuilder.create().texOffs(-25, -22).addBox(-8.0F, -4.0F, -24.0F, 8.0F, 8.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 20.0F, 21.0F));

		PartDefinition pistol = arm.addOrReplaceChild("pistol", CubeListBuilder.create(), PartPose.offset(-4.0F, -4.0F, -22.0F));

		PartDefinition head = pistol.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-9.0F, -15.0F, -7.0F, 2.0F, 5.0F, 23.0F, new CubeDeformation(0.0F))
				.texOffs(36, 38).addBox(-8.75F, -14.0F, 16.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(20, 39).addBox(-7.75F, -14.0F, 16.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 39).addBox(-8.75F, -16.0F, 13.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(28, 39).addBox(-7.75F, -16.0F, 13.0F, 0.5F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(36, 37).addBox(-8.75F, -15.25F, 13.0F, 1.5F, 0.25F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(38, 35).addBox(-8.5F, -14.0F, -8.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(20, 35).addBox(-9.0F, -10.0F, -2.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(26, 35).addBox(-9.0F, -10.0F, -4.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 35).addBox(-9.0F, -10.0F, -6.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(20, 37).addBox(-9.0F, -10.0F, 0.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(26, 37).addBox(-9.0F, -10.0F, 2.0F, 2.0F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(18, 40).addBox(-8.1F, -15.5F, -6.0F, 0.25F, 0.5F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(30, 28).addBox(-7.0F, -12.0F, 8.0F, 0.5F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r1 = head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(36, 40).addBox(4.25F, -17.0F, 13.0F, 0.5F, 0.25F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(14, 40).addBox(-16.0F, -5.7F, 13.0F, 0.5F, 0.25F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition handle = pistol.addOrReplaceChild("handle", CubeListBuilder.create(), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r3 = handle.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 28).addBox(-8.99F, -6.0F, 12.0F, 1.98F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3927F, 0.0F, 0.0F));

		PartDefinition clip = pistol.addOrReplaceChild("clip", CubeListBuilder.create(), PartPose.offset(8.0F, 8.0F, 0.0F));

		PartDefinition cube_r4 = clip.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(1, 29).addBox(-8.0F, -6.0F, 12.0F, 1.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 0.0F, -11.5F, 0.3927F, 0.0F, 0.0F));

		PartDefinition trigger = pistol.addOrReplaceChild("trigger", CubeListBuilder.create().texOffs(14, 35).addBox(-9.0F, -10.0F, 4.0F, 2.0F, 4.1F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(14, 28).addBox(-9.0F, -7.0F, 5.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 8.0F, -12.0F));

		PartDefinition cube_r5 = trigger.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(32, 37).addBox(-8.0F, -13.0F, 3.0F, 0.5F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(PistolRenderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);
 		if (Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON && Minecraft.getInstance().player == pEntity) {
			this.animate(pRenderer.fire, PistolAnimations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
			this.animate(pRenderer.reload, PistolAnimations.RELOAD, pRenderer.getAgeInTicks(), 1.0f);

			pRenderer.armXRot = this.arm.xRot;
			pRenderer.armYRot = this.arm.yRot;
			pRenderer.armZRot = this.arm.zRot;
		}
	}

	@Override
	public void renderToBuffer(PoseStack pPoseStack, VertexConsumer pVertexConsumer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
		pPoseStack.setIdentity();

		this.root.render(pPoseStack, pVertexConsumer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
	}
}