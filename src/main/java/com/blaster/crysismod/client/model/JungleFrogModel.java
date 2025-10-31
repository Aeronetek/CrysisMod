package com.blaster.crysismod.client.model;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.living.JungleFrogEntity;
import com.blaster.crysismod.client.animations.JungleFrogAnimations;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;

public class JungleFrogModel<T extends JungleFrogEntity> extends HierarchicalModel<T> implements ArmedModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "tropicalfrogmodel"), "main");
	public final ModelPart Root;
	public final ModelPart Frog;
	public final ModelPart Body;
	public final ModelPart HeadRotator;
	public final ModelPart Head;
	public final ModelPart Eyes;
	public final ModelPart Jaw;
	public final ModelPart Toung;
	public final ModelPart RightLid;
	public final ModelPart LeftLid;
	public final ModelPart RightFrontLeg;
	public final ModelPart LeftFrontLeg;
	public final ModelPart BackRightLeg;
	public final ModelPart BackLeftLeg;
	public final ModelPart Book;

	public JungleFrogModel(ModelPart root) {
		this.Root = root.getChild("Root");
		this.Frog = this.Root.getChild("Frog");
		this.Body = this.Frog.getChild("Body");
		this.HeadRotator = this.Body.getChild("HeadRotator");
		this.Head = this.HeadRotator.getChild("Head");
		this.Eyes = this.Head.getChild("Eyes");
		this.Jaw = this.Head.getChild("Jaw");
		this.Toung = this.Head.getChild("Toung");
		this.RightLid = this.Head.getChild("RightLid");
		this.LeftLid = this.Head.getChild("LeftLid");
		this.RightFrontLeg = this.Body.getChild("RightFrontLeg");
		this.LeftFrontLeg = this.Body.getChild("LeftFrontLeg");
		this.BackRightLeg = this.Frog.getChild("BackRightLeg");
		this.BackLeftLeg = this.Frog.getChild("BackLeftLeg");
		this.Book = this.Root.getChild("Book");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Frog = Root.addOrReplaceChild("Frog", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -1.0F));

		PartDefinition Body = Frog.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -2.5F, -7.0F, 7.0F, 5.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, 5.0F));

		PartDefinition RightFrontLeg = Body.addOrReplaceChild("RightFrontLeg", CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(30, 4).addBox(-4.0F, 4.5F, -3.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 1.0F, -6.75F));

		PartDefinition LeftFrontLeg = Body.addOrReplaceChild("LeftFrontLeg", CubeListBuilder.create().texOffs(8, 32).addBox(0.0F, -0.5F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(30, 0).addBox(0.0F, 4.5F, -3.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 1.0F, -6.75F));

		PartDefinition HeadRotator = Body.addOrReplaceChild("HeadRotator", CubeListBuilder.create(), PartPose.offset(0.0F, -0.25F, -6.75F));

		PartDefinition Head = HeadRotator.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 13).addBox(-3.0F, -0.0833F, -5.0833F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(26, 32).addBox(1.25F, -1.0833F, -3.0833F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(34, 32).addBox(-3.25F, -1.0833F, -3.0833F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.1667F, -0.1667F));

		PartDefinition Eyes = Head.addOrReplaceChild("Eyes", CubeListBuilder.create().texOffs(1, 1).addBox(-3.26F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(1, 1).addBox(3.26F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.5833F, -1.5833F));

		PartDefinition Jaw = Head.addOrReplaceChild("Jaw", CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, 0.0F, -5.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.9167F, -0.0833F));

		PartDefinition Toung = Head.addOrReplaceChild("Toung", CubeListBuilder.create().texOffs(16, 36).addBox(-1.0F, 0.0F, -3.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.1667F, 0.4167F));

		PartDefinition RightLid = Head.addOrReplaceChild("RightLid", CubeListBuilder.create().texOffs(0, 4).addBox(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.02F, -0.0833F, -2.0833F));

		PartDefinition LeftLid = Head.addOrReplaceChild("LeftLid", CubeListBuilder.create().texOffs(0, 4).addBox(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.02F, -0.0833F, -2.0833F));

		PartDefinition BackRightLeg = Frog.addOrReplaceChild("BackRightLeg", CubeListBuilder.create().texOffs(22, 21).addBox(-1.4167F, 0.8333F, -4.3333F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(30, 8).addBox(-1.4167F, -1.1667F, -1.3333F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 28).addBox(-1.4167F, 2.8333F, -6.3333F, 5.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.9167F, -2.8333F, 5.8333F));

		PartDefinition BackLeftLeg = Frog.addOrReplaceChild("BackLeftLeg", CubeListBuilder.create().texOffs(24, 13).addBox(-1.4167F, 0.8333F, -4.3333F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(16, 32).addBox(-1.4167F, -1.1667F, -1.3333F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(18, 28).addBox(-3.4167F, 2.8333F, -6.3333F, 5.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0833F, -2.8333F, 5.8333F));

		PartDefinition Book = Root.addOrReplaceChild("Book", CubeListBuilder.create().texOffs(67, 86).addBox(-7.0F, -3.0F, -7.5F, 14.0F, 3.0F, 15.0F, new CubeDeformation(0.0F))
				.texOffs(64, 66).addBox(-8.0F, -4.0F, -8.0F, 16.0F, 1.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(64, 111).addBox(-8.0F, 0.0F, -8.0F, 16.0F, 1.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(31, 92).addBox(-8.0F, -3.0F, -8.0F, 1.0F, 3.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float headYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		if (entity.getEasterEgg() == JungleFrogEntity.FrogEasterEggs.None) {
			if (entity.isInWater())
				this.animateWalk(JungleFrogAnimations.SWIM, limbSwing, limbSwingAmount, 4.0F, 15.0F);
			else
				this.animateWalk(JungleFrogAnimations.WALK, limbSwing, limbSwingAmount, 4.0F, 14.0F);
		}
		this.animate(entity.idleAnimationState, JungleFrogAnimations.IDLE, ageInTicks);
		this.animate(entity.idlePoseAnimationState, JungleFrogAnimations.ALWAYSPOSE, ageInTicks);
		this.animate(entity.deathAnimationState, JungleFrogAnimations.DEATH, ageInTicks);
		this.animate(entity.jumpAnimationState, JungleFrogAnimations.JUMP, ageInTicks);
		this.animate(entity.landAnimationState, JungleFrogAnimations.LAND, ageInTicks);
		this.animate(entity.croakAnimationState, JungleFrogAnimations.CROAK, ageInTicks);
		this.animate(entity.tongueAnimationState, JungleFrogAnimations.EAT, ageInTicks);
		this.animate(entity.hurtAnimationState, JungleFrogAnimations.HURT, ageInTicks);
		this.animate(entity.calvinAnimationState, JungleFrogAnimations.CALVINPOSE, ageInTicks);
		this.animate(entity.grabbedAnimationState, JungleFrogAnimations.GRABBED, ageInTicks);
		this.LookAtPeople(headYaw, headPitch);

		this.Book.visible = entity.getEasterEgg() == JungleFrogEntity.FrogEasterEggs.Calvin;
	}

	private void LookAtPeople(float headYaw, float headPitch) {
		this.HeadRotator.xRot = headPitch * ((float) Math.PI / 180F);
		this.HeadRotator.yRot = headYaw * ((float) Math.PI / 180F);
	}
	@Override
	public ModelPart root() {
		return Root;
	}

	@Override
	public void translateToHand(HumanoidArm arm, PoseStack poseStack) {
		this.Root.translateAndRotate(poseStack);
		this.Frog.translateAndRotate(poseStack);
		this.Body.translateAndRotate(poseStack);
		this.Head.translateAndRotate(poseStack);
		poseStack.translate(0.0f, 0.0f, 0f);
	}


	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}