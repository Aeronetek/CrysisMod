package com.blaster.crysismod.client.model;
// Made with Blockbench 4.9.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.ParachuteAnimations;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class ParachuteModel<T extends Parachute> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "parachute"), "main");

    private final ModelPart parachute;

    public ParachuteModel(ModelPart root) {
        this.parachute = root.getChild("Root");
    }

    @SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, -40.0F, 0.0F));

        PartDefinition parachute = Root.addOrReplaceChild("parachute", CubeListBuilder.create(), PartPose.offset(0.0F, 63.0F, 0.0F));

        PartDefinition top = parachute.addOrReplaceChild("top", CubeListBuilder.create().texOffs(0, 63).addBox(-1.0F, -1.0F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(51, 66).addBox(-17.0F, -1.0F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -63.0F, 0.0F));

        PartDefinition left = top.addOrReplaceChild("left", CubeListBuilder.create(), PartPose.offset(15.0F, 0.0F, 0.0F));

        PartDefinition cube_r1 = left.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(102, 53).addBox(0.6F, -1.275F, -1.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 9.0F, 0.0F, 0.0873F, 0.3491F));

        PartDefinition cube_r2 = left.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(102, 49).addBox(0.6F, -1.275F, 1.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(104, 19).addBox(0.6F, -1.275F, 2.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -10.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition right = top.addOrReplaceChild("right", CubeListBuilder.create(), PartPose.offset(-17.0F, 0.0F, 0.0F));

        PartDefinition cube_r3 = right.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(102, 45).addBox(-15.675F, -0.95F, 0.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -9.0F, 0.0F, 0.0873F, -0.3491F));

        PartDefinition cube_r4 = right.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(102, 38).addBox(-15.675F, -0.95F, -1.0F, 16.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 9.0F, 0.0F, -0.0873F, -0.3491F));

        PartDefinition cube_r5 = right.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(102, 0).addBox(-15.675F, -0.95F, -8.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition back = parachute.addOrReplaceChild("back", CubeListBuilder.create().texOffs(0, 42).addBox(-1.0F, -1.0F, 0.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(0, 21).addBox(-17.0F, -1.0F, 0.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -63.05F, 8.675F, -0.3491F, 0.0F, 0.0F));

        PartDefinition left3 = back.addOrReplaceChild("left3", CubeListBuilder.create(), PartPose.offset(15.0F, 0.0F, 9.0F));

        PartDefinition cube_r6 = left3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(51, 87).addBox(0.6F, -1.275F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition right3 = back.addOrReplaceChild("right3", CubeListBuilder.create(), PartPose.offset(-17.0F, 0.0F, 9.0F));

        PartDefinition cube_r7 = right3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-15.675F, -0.95F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition front = parachute.addOrReplaceChild("front", CubeListBuilder.create().texOffs(51, 45).addBox(-1.0F, -1.0F, -17.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F))
                .texOffs(51, 24).addBox(-17.0F, -1.0F, -17.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -62.7F, -9.6F, 0.3491F, 0.0F, 0.0F));

        PartDefinition left2 = front.addOrReplaceChild("left2", CubeListBuilder.create(), PartPose.offset(15.0F, 0.0F, -8.0F));

        PartDefinition cube_r8 = left2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 84).addBox(0.6F, -1.275F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

        PartDefinition right2 = front.addOrReplaceChild("right2", CubeListBuilder.create(), PartPose.offset(-17.0F, 0.0F, -8.0F));

        PartDefinition cube_r9 = right2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(51, 3).addBox(-15.675F, -0.95F, -9.0F, 16.0F, 2.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

        PartDefinition wire1 = parachute.addOrReplaceChild("wire1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, -0.3054F, 0.0F));

        PartDefinition cube_r10 = wire1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(28, 106).addBox(-1.0F, -61.0F, -1.0F, 1.0F, 61.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.0F, -0.3054F));

        PartDefinition wire2 = parachute.addOrReplaceChild("wire2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, 0.4363F, 0.0F));

        PartDefinition cube_r11 = wire2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(19, 106).addBox(0.0F, -61.0F, -1.0F, 1.0F, 61.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, 0.0F, 0.0F, 0.2618F));

        PartDefinition wire3 = parachute.addOrReplaceChild("wire3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, -0.3054F, 0.0F));

        PartDefinition cube_r12 = wire3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(10, 106).addBox(-1.0F, -61.0F, 0.0F, 1.0F, 61.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, -0.2412F, -0.065F, -0.2184F));

        PartDefinition wire4 = parachute.addOrReplaceChild("wire4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 0.0F, 1.0F, 0.0F, 0.4363F, 0.0F));

        PartDefinition cube_r13 = wire4.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(1, 106).addBox(0.0F, -61.0F, 0.0F, 1.0F, 61.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.0F, -0.2323F, 0.0481F, 0.145F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.animate(entity.openAnimation, ParachuteAnimations.DeployParachute, ageInTicks);
        this.animate(entity.closeAnimation, ParachuteAnimations.RetractParachute, ageInTicks);

    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        parachute.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return parachute;
    }
}