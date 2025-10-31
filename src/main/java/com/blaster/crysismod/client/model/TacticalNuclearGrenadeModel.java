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

public class TacticalNuclearGrenadeModel extends Model {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "tactical-nuclear-grenade"), "main");
	private final ModelPart TacticalNuclearGrenade;

	public TacticalNuclearGrenadeModel(ModelPart root) {
		super(RenderType::entitySolid);
		this.TacticalNuclearGrenade = root.getChild("TacticalNuclearGrenade");
	}

	@SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition TacticalNuclearGrenade = partdefinition.addOrReplaceChild("TacticalNuclearGrenade", CubeListBuilder.create(), PartPose.offset(0.0F, 15.0F, 0.0F));

		PartDefinition head = TacticalNuclearGrenade.addOrReplaceChild("head", CubeListBuilder.create().texOffs(46, 29).addBox(-3.0F, -12.0F, -14.0F, 6.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 37).addBox(-4.0F, -13.0F, -12.0F, 8.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-5.0F, -14.0F, -9.0F, 10.0F, 10.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(39, 0).addBox(-4.0F, -13.0F, 0.0F, 8.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, -2.0F));

		PartDefinition tail = TacticalNuclearGrenade.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 20).addBox(-3.0F, -12.0F, 2.0F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(21, 27).addBox(-2.0F, -11.0F, 9.875F, 4.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, -2.0F));

		PartDefinition fins = TacticalNuclearGrenade.addOrReplaceChild("fins", CubeListBuilder.create().texOffs(23, 40).addBox(-1.0F, -13.0F, 12.0F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F))
				.texOffs(0, 49).addBox(-0.5F, -15.0F, 12.975F, 1.0F, 12.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(30, 0).addBox(-1.0F, -12.0F, 10.0F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.0F, -1.0F));

		PartDefinition cube_r1 = fins.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -3.0F, -3.2375F, 2.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(40, 40).addBox(-0.5F, -6.0F, -0.3625F, 1.0F, 12.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(38, 14).addBox(-1.0F, -4.0F, -1.3375F, 2.0F, 8.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, 13.2375F, 0.0F, 0.0F, -1.5708F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		TacticalNuclearGrenade.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}}