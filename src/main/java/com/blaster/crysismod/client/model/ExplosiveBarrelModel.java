package com.blaster.crysismod.client.model;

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

public class ExplosiveBarrelModel extends Model {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "explosivebarrel"), "main");
    private final ModelPart ExplosiveBarrel;

    public ExplosiveBarrelModel(ModelPart root) {
        super(RenderType::entitySolid);
        this.ExplosiveBarrel = root.getChild("ExplosiveBarrel");
    }

    @SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition ExplosiveBarrel = partdefinition.addOrReplaceChild("ExplosiveBarrel", CubeListBuilder.create().texOffs(36, 0).addBox(-2.0F, -16.0F, -5.0F, 4.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition cube_r1 = ExplosiveBarrel.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(35, 38).addBox(-2.1F, -16.0F, -5.0F, 4.2F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

		PartDefinition cube_r2 = ExplosiveBarrel.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(4, 38).addBox(-2.1F, -16.0F, -5.0F, 4.2F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 2.3562F, 0.0F));

		PartDefinition cube_r3 = ExplosiveBarrel.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -16.0F, -5.0F, 4.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        ExplosiveBarrel.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
