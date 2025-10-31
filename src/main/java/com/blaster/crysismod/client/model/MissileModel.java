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

public class MissileModel extends Model {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "missile"), "main");
	private final ModelPart missile;

	public MissileModel(ModelPart root) {
		super(RenderType::entitySolid);
		this.missile = root;
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition missile = partdefinition.addOrReplaceChild("missile", CubeListBuilder.create().texOffs(5, 14).addBox(-0.5F, -0.5F, -20.6429F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-1.5F, -1.5F, -16.6429F, 3.0F, 3.0F, 24.0F, new CubeDeformation(0.0F))
				.texOffs(6, 6).addBox(1.5F, -0.5F, 3.3571F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 18).addBox(2.5F, -0.5F, 4.3571F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(13, 15).addBox(-3.5F, -0.5F, 4.3571F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(0, 14).addBox(-0.5F, 2.5F, 4.3571F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(8, 14).addBox(-0.5F, -3.5F, 4.3571F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(6, 1).addBox(-2.5F, -0.5F, 3.3571F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, 1.5F, 3.3571F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 5).addBox(-0.5F, -2.5F, 3.3571F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(12, 6).addBox(-1.5F, -0.5F, -18.6429F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(12, 0).addBox(-0.5F, -1.5F, -18.6429F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 11).addBox(-1.5F, -0.5F, 6.3571F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, 19.5F, 6.6429F));

		PartDefinition cube_r1 = missile.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(10, 11).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 7.8571F, 0.0F, 0.0F, 1.5708F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}


	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		this.missile.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}