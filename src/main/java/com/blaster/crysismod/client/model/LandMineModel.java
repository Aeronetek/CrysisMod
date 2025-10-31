package com.blaster.crysismod.client.model;
// Made with Blockbench 4.7.1
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.blaster.crysismod.CrysisMod;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class LandMineModel extends Model {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "land_mine"), "main");
	private final ModelPart land_mine;

	public LandMineModel(ModelPart root) {
		super(RenderType::entitySolid);
		this.land_mine = root.getChild("land_mine");
	}


	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition land_mine = partdefinition.addOrReplaceChild("land_mine", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 29.0F));

		PartDefinition handle = land_mine.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(3, 25).addBox(-9.0F, -6.0F, 31.0F, 18.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 82).addBox(-9.0F, -6.0F, 24.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(19, 82).addBox(8.0F, -6.0F, 24.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, -29.0F));

		PartDefinition bottom = land_mine.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(0, 0).addBox(-23.973F, -6.0F, -40.1483F, 18.0F, 7.0F, 48.0F, new CubeDeformation(0.0F))
				.texOffs(0, 56).addBox(-38.973F, -6.0F, -25.1483F, 48.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(14.973F, 6.0F, -12.8517F));

		PartDefinition cube_r1 = bottom.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(82, 120).addBox(-32.7F, -6.0F, 11.6F, 21.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r2 = bottom.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(109, 101).addBox(-10.425F, -7.0F, -23.4F, 21.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.973F, 1.0F, -16.1483F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r3 = bottom.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(55, 93).addBox(-12.0F, -6.0F, -3.7F, 21.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -29.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r4 = bottom.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(122, 45).addBox(9.975F, -7.0F, -8.1F, 21.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.973F, 1.0F, 12.8517F, 0.0F, 0.7854F, 0.0F));

		PartDefinition middle = land_mine.addOrReplaceChild("middle", CubeListBuilder.create().texOffs(0, 82).addBox(-4.0F, -7.0F, -48.0F, 8.0F, 2.0F, 38.0F, new CubeDeformation(0.0F))
				.texOffs(55, 82).addBox(-19.0F, -7.0F, -33.0F, 38.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

		PartDefinition cube_r5 = middle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 123).addBox(9.975F, -7.0F, -15.1F, 21.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r6 = middle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(85, 32).addBox(-12.0F, -6.0F, 3.3F, 21.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.973F, -1.0F, -41.8517F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r7 = middle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(133, 64).addBox(-10.425F, -7.0F, -16.4F, 21.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -29.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r8 = middle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 137).addBox(-32.7F, -6.0F, 5.6F, 21.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(14.973F, -1.0F, -12.8517F, 0.0F, -0.7854F, 0.0F));

		PartDefinition top = land_mine.addOrReplaceChild("top", CubeListBuilder.create().texOffs(0, 34).addBox(-21.973F, -6.0F, -18.1483F, 14.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-16.973F, -5.9F, -23.1483F, 4.0F, 6.9F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(14.973F, -1.0F, -12.8517F));

		PartDefinition cube_r9 = top.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(61, 135).addBox(-25.7F, -6.0F, 1.6F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r10 = top.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 98).addBox(-3.425F, -7.0F, -6.4F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.973F, 1.0F, -16.1483F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r11 = top.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(23, 0).addBox(-5.0F, -6.0F, 13.3F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -29.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r12 = top.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(84, 139).addBox(16.975F, -7.0F, -18.1F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-14.973F, 1.0F, 12.8517F, 0.0F, 0.7854F, 0.0F));

		PartDefinition teeth = land_mine.addOrReplaceChild("teeth", CubeListBuilder.create().texOffs(85, 28).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -29.0F));

		PartDefinition cube_r13 = teeth.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(85, 0).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.7489F, 0.0F));

		PartDefinition cube_r14 = teeth.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(85, 4).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -2.3562F, 0.0F));

		PartDefinition cube_r15 = teeth.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(85, 8).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.9635F, 0.0F));

		PartDefinition cube_r16 = teeth.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(85, 12).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.1781F, 0.0F));

		PartDefinition cube_r17 = teeth.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(85, 16).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

		PartDefinition cube_r18 = teeth.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(85, 20).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.3927F, 0.0F));

		PartDefinition cube_r19 = teeth.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(85, 24).addBox(-24.0F, -1.9F, -0.5F, 48.0F, 1.9F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		land_mine.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}