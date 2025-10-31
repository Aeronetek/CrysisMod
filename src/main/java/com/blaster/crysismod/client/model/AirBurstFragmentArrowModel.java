package com.blaster.crysismod.client.model;
// Made with Blockbench 4.6.4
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

public class AirBurstFragmentArrowModel extends Model {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "air_burst_fragment_arrow"), "main");

	private final ModelPart arrow;

	public AirBurstFragmentArrowModel(ModelPart root) {
		super(RenderType::entitySolid);
		this.arrow = root.getChild("arrow");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition arrow = partdefinition.addOrReplaceChild("arrow", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 10.0F));

		PartDefinition pole = arrow.addOrReplaceChild("pole", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -3.0F, -29.0F, 1.0F, 1.0F, 49.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -6.0F));

		PartDefinition feather = arrow.addOrReplaceChild("feather", CubeListBuilder.create().texOffs(16, 0).addBox(-0.5F, -4.0F, -17.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(26, 0).addBox(-0.5F, -5.0F, -16.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -17.0F));

		PartDefinition cube_r1 = feather.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 16).addBox(2.0F, -1.5F, -17.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 23).addBox(2.0F, -2.5F, -16.0F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition head = arrow.addOrReplaceChild("head", CubeListBuilder.create().texOffs(16, 16).addBox(-0.5F, -5.5F, 9.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(10, 8).addBox(-0.5F, -4.5F, 9.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition cube_r2 = head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.4F, -3.0F, 6.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.6109F));

		PartDefinition cube_r3 = head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 8).addBox(-3.0F, -2.0F, 9.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(10, 16).addBox(-3.0F, -3.0F, 9.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r4 = head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(16, 16).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(10, 8).addBox(-0.5F, -2.0F, -1.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, 10.5F, 0.0F, 0.0F, -0.7854F));

		PartDefinition cube_r5 = head.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(10, 8).addBox(-0.5F, -2.0F, -1.5F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(16, 16).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5F, 10.5F, 0.0F, 0.0F, 0.7854F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		arrow.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
