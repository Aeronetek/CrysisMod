package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.PistolAnimations;
import com.blaster.crysismod.client.render.item.PistolRenderer;
import com.blaster.crysismod.item.custom.GunItem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

// Made with Blockbench 4.12.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

public class PistolModel extends AnimatableItemModel<PistolRenderer> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "pistol"), "main");

    private final ModelPart bang;

	public PistolModel() {
		super(PistolModel.LAYER_LOCATION, "right_arm", "left_arm", 4.0f);
        this.bang = this.rightarm.getChild("pistol").getChild("top").getChild("bang");
    }

	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(32, 12).addBox(-5.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(-26.5F, 12.0F, 0.0F));

        PartDefinition pistol = right_arm.addOrReplaceChild("pistol", CubeListBuilder.create(), PartPose.offsetAndRotation(3.5F, 54.5F, -11.5F, 1.5708F, 0.0F, 0.0F));

        PartDefinition handle = pistol.addOrReplaceChild("handle", CubeListBuilder.create().texOffs(120, 0).addBox(-2.5F, -23.0F, -10.0F, 5.0F, 23.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(108, 172).addBox(1.95F, -23.0F, -8.5F, 1.0F, 25.0F, 11.0F, new CubeDeformation(-0.01F))
                .texOffs(132, 172).addBox(-2.91F, -23.0F, -8.5F, 1.0F, 25.0F, 11.0F, new CubeDeformation(-0.01F))
                .texOffs(186, 0).addBox(-2.5F, -8.25F, 4.0F, 5.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(162, 34).addBox(-2.5F, 0.0F, -10.0F, 5.0F, 2.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 21.5F, 14.5F, 0.0873F, 0.0F, 0.0F));

        PartDefinition cube_r1 = handle.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(32, 173).addBox(-3.0F, -2.0F, 0.0F, 5.0F, 2.0F, 7.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.5F, 2.0F, -10.0F, 1.2654F, 0.0F, 0.0F));

        PartDefinition cube_r2 = handle.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(186, 10).addBox(-3.0F, -3.0F, -2.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.5F, -8.25F, 6.0F, 0.6978F, 0.0F, 0.0F));

        PartDefinition cube_r3 = handle.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(186, 15).addBox(-3.0F, 0.0F, -2.0F, 5.0F, 3.0F, 2.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.5F, -0.25F, 6.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r4 = handle.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(76, 184).addBox(-2.5F, -6.0F, 0.0F, 5.0F, 6.0F, 5.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -18.0F, 3.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r5 = handle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(112, 118).addBox(-1.0F, -12.0F, -1.0F, 1.0F, 25.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(2.5F, -11.0F, 3.25F, 0.0F, -0.48F, 0.0F));

        PartDefinition cube_r6 = handle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(108, 118).addBox(-1.0F, -12.0F, 0.0F, 1.0F, 25.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(2.5F, -11.0F, -9.25F, 0.0F, 0.48F, 0.0F));

        PartDefinition cube_r7 = handle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(108, 144).addBox(0.0F, -12.0F, 0.0F, 1.0F, 25.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-2.5F, -11.0F, -9.25F, 0.0F, -0.48F, 0.0F));

        PartDefinition cube_r8 = handle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(112, 144).addBox(0.0F, -12.0F, -1.0F, 1.0F, 25.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-2.5F, -11.0F, 3.25F, 0.0F, 0.48F, 0.0F));

        PartDefinition trigger = handle.addOrReplaceChild("trigger", CubeListBuilder.create().texOffs(96, 184).addBox(-1.0F, -1.5988F, -3.0206F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -23.4012F, -9.9794F));

        PartDefinition cube_r9 = trigger.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(100, 173).addBox(-1.0F, -4.0F, -2.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 5.4012F, -3.0206F, -0.6109F, 0.0F, 0.0F));

        PartDefinition AmmoClip = handle.addOrReplaceChild("AmmoClip", CubeListBuilder.create().texOffs(158, 0).addBox(-2.0F, -19.2679F, -5.1554F, 4.0F, 24.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.7321F, -2.8446F));

        PartDefinition cube_r10 = AmmoClip.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(78, 173).addBox(0.0F, -1.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -19.2679F, -0.1554F, 0.0F, 0.0F, 0.2618F));

        PartDefinition cube_r11 = AmmoClip.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(56, 173).addBox(-1.0F, -1.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -19.2679F, -0.1554F, 0.0F, 0.0F, -0.2618F));

        PartDefinition bullet_r1 = AmmoClip.addOrReplaceChild("bullet_r1", CubeListBuilder.create().texOffs(188, 178).addBox(-1.0F, -2.0355F, -2.3403F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -19.2446F, -2.2669F, 0.5236F, 0.0F, 0.7854F));

        PartDefinition bullet_r2 = AmmoClip.addOrReplaceChild("bullet_r2", CubeListBuilder.create().texOffs(32, 182).addBox(-1.0F, -1.0234F, -2.3885F, 2.0F, 2.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -19.2446F, -2.2669F, 0.0F, 0.0F, 0.7854F));

        PartDefinition top = pistol.addOrReplaceChild("top", CubeListBuilder.create().texOffs(0, 173).addBox(-2.0F, -16.3078F, -20.3775F, 4.0F, 1.0F, 12.0F, new CubeDeformation(-0.001F))
                .texOffs(186, 25).addBox(-2.0F, -23.6303F, -23.3493F, 4.0F, 4.0F, 1.0F, new CubeDeformation(-0.001F))
                .texOffs(0, 62).addBox(-3.5F, -28.0F, -42.0F, 7.0F, 5.0F, 51.0F, new CubeDeformation(0.0F))
                .texOffs(120, 37).addBox(-3.0F, -34.0F, -46.0F, 6.0F, 6.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.5F, 11.5F));

        PartDefinition cube_r12 = top.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(120, 58).addBox(-2.0F, -0.95F, -3.1275F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -15.25F, -20.25F, -0.6109F, 0.0F, 0.0F));

        PartDefinition cube_r13 = top.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(146, 58).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -17.0578F, -21.8775F, 0.1745F, 0.0F, 0.0F));

        PartDefinition cube_r14 = top.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(134, 58).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, -7.0F, 0.4363F, 0.0F, 0.0F));

        PartDefinition cockabletop = top.addOrReplaceChild("cockabletop", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5209F, -4.8942F, -26.0177F, 7.0F, 9.0F, 53.0F, new CubeDeformation(0.1F))
                .texOffs(116, 62).addBox(-2.5209F, -6.6442F, -26.0277F, 5.0F, 2.0F, 53.0F, new CubeDeformation(0.1F))
                .texOffs(162, 50).addBox(-1.5209F, -7.5542F, 12.9823F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.1F))
                .texOffs(186, 50).addBox(-0.5209F, -9.6442F, -20.0177F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(188, 172).addBox(-1.0F, -4.0F, 26.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(188, 175).addBox(-1.0F, -1.6F, 26.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(156, 58).addBox(-1.0F, -3.2942F, 28.1923F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0209F, -29.1058F, -17.9823F));

        PartDefinition cube_r15 = cockabletop.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(206, 6).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -6.0F, 18.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r16 = cockabletop.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(206, 0).addBox(-2.0F, -2.0F, -1.0F, 4.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -6.0F, 18.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition cube_r17 = cockabletop.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(168, 60).addBox(-1.0F, 1.8726F, 0.427F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.3F, 26.0961F, 0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r18 = cockabletop.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(162, 60).addBox(-1.0F, -2.9019F, 0.4977F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.3F, 26.0961F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r19 = cockabletop.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 186).addBox(-3.5F, -2.0F, 0.0F, 7.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-0.0209F, 4.1058F, -26.0177F, -0.7418F, 0.0F, 0.0F));

        PartDefinition cube_r20 = cockabletop.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(54, 184).addBox(-1.5F, 0.0F, 0.0F, 4.0F, 2.0F, 7.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.5209F, -6.3942F, -25.7677F, 0.1745F, 0.0F, 0.0F));

        PartDefinition cube_r21 = cockabletop.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(156, 172).addBox(-1.5F, 0.0F, -15.0F, 4.0F, 2.0F, 12.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.5209F, -6.3942F, -4.0177F, -0.0803F, 0.0F, 0.0F));

        PartDefinition cube_r22 = cockabletop.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(186, 30).addBox(0.1F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(180, 186).addBox(0.1F, 0.0F, 11.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(164, 186).addBox(0.1F, 0.0F, 7.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(186, 59).addBox(0.1F, 0.0F, 3.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-2.0209F, -6.6442F, -6.0177F, 0.0F, 0.0F, -0.2967F));

        PartDefinition cube_r23 = cockabletop.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(172, 186).addBox(-2.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(156, 186).addBox(-2.0F, 0.0F, -5.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(186, 56).addBox(-2.0F, 0.0F, -9.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F))
                .texOffs(100, 179).addBox(-2.0F, 0.0F, -13.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(1.9791F, -6.6442F, 5.9823F, 0.0F, 0.0F, 0.3054F));

        PartDefinition cube_r24 = cockabletop.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(186, 20).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.0209F, -6.6442F, 24.9823F, -0.3054F, 0.0F, 0.0F));

        PartDefinition cube_r25 = cockabletop.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(20, 186).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.0209F, -6.6442F, 9.9823F, 0.3054F, 0.0F, 0.0F));

        PartDefinition cube_r26 = cockabletop.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(0, 118).addBox(0.0F, -2.0F, -26.52F, 1.0F, 2.0F, 53.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.5209F, -4.8942F, 0.4823F, 0.0F, 0.0F, 0.5236F));

        PartDefinition cube_r27 = cockabletop.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(116, 117).addBox(-1.0F, -2.0F, -26.52F, 1.0F, 2.0F, 53.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.4791F, -4.8942F, 0.4823F, 0.0F, 0.0F, -0.5236F));

        PartDefinition glowing_green_lights = cockabletop.addOrReplaceChild("glowing_green_lights", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.25F));

        PartDefinition cube_r28 = glowing_green_lights.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(4, 2).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -8.0F, 19.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition cube_r29 = glowing_green_lights.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(2, 2).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -8.0F, 19.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bang = top.addOrReplaceChild("bang", CubeListBuilder.create().texOffs(167, 216).addBox(-8.0F, -8.0F, -19.0F, 16.0F, 16.0F, 24.0F, new CubeDeformation(-5.0F)), PartPose.offset(0.0F, -31.0F, -29.25F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32, 12).addBox(-10.5F, 0.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(26.5F, 12.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

	@Override
	public void setupAnim(PistolRenderer pRenderer, ItemStack pStack, Entity pEntity) {
		super.setupAnim(pRenderer, pStack, pEntity);

		this.animate(pRenderer.idle, PistolAnimations.IDLE, pRenderer.getAgeInTicks(), 1.0f);
		this.animate(pRenderer.fire, PistolAnimations.FIRE, pRenderer.getAgeInTicks(), 1.0f);
		this.animate(pRenderer.reload, PistolAnimations.RELOAD, pRenderer.getAgeInTicks(), 1.0f);
		this.animate(pRenderer.aim, PistolAnimations.AIM, pRenderer.getAgeInTicks(), 2.0f);

        if (pRenderer.fire.isStarted())
            this.bang.visible = ((GunItem) pStack.getItem()).hasAmmo(pStack);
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