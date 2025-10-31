package com.blaster.crysismod.client.model;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.SoldierAnimations;
import com.blaster.crysismod.client.render.world.Graphics3D;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.item.custom.GunItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.awt.*;

public class SoldierModel<T extends Soldier> extends HierarchicalModel<T> implements ArmedModel {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "soldier"), "main");

    private final ModelPart Root;
    private final ModelPart Soldier;
    private final ModelPart Body;
    private final ModelPart Head;
    private final ModelPart RightArm;
    private final ModelPart RightArmLower;
    private final ModelPart LeftArm;
    private final ModelPart LeftArmLower;
    private final ModelPart RightLeg;
    private final ModelPart RightLegLower;
    private final ModelPart LeftLeg;
    private final ModelPart LeftLegLower;

    public SoldierModel(ModelPart root) {
        this.Root = root.getChild("Root");
        this.Soldier = Root.getChild("Soldier");
        this.Body = Soldier.getChild("Body");
        this.RightArm = Body.getChild("RightArm");
        this.RightArmLower = RightArm.getChild("RightArmLower");
        this.LeftArm = Body.getChild("LeftArm");
        this.LeftArmLower = LeftArm.getChild("LeftArmLower");
        this.RightLeg = Soldier.getChild("RightLeg");
        this.RightLegLower = RightLeg.getChild("RightLegLower");
        this.LeftLeg = Soldier.getChild("LeftLeg");
        this.LeftLegLower = LeftLeg.getChild("LeftLegLower");
        this.Head = Body.getChild("Head");
    }

    @SuppressWarnings("unused")
	public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Soldier = Root.addOrReplaceChild("Soldier", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -0.5F));

        PartDefinition LeftLeg = Soldier.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.9F, -11.5832F, 0.2081F));

        PartDefinition LeftLegLower = LeftLeg.addOrReplaceChild("LeftLegLower", CubeListBuilder.create().texOffs(0, 53).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

        PartDefinition Body = Soldier.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, -11.5832F, -1.2919F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -12.0F, -0.5F));

        PartDefinition Head = Body.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.5832F, 0.7081F));

        PartDefinition EyeLids = Head.addOrReplaceChild("EyeLids", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, 0.0F));

        PartDefinition RightEyeLid = EyeLids.addOrReplaceChild("RightEyeLid", CubeListBuilder.create().texOffs(0, 0).addBox(-0.51F, 0.25F, -4.0081F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -0.25F, 0.0F));

        PartDefinition LeftEyeLid = EyeLids.addOrReplaceChild("LeftEyeLid", CubeListBuilder.create().texOffs(0, 0).addBox(-1.26F, 0.0F, -4.0081F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, 0.0F, 0.0F));

        PartDefinition RightArm = Body.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(40, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, -9.5832F, 0.7081F));

        PartDefinition RightArmLower = RightArm.addOrReplaceChild("RightArmLower", CubeListBuilder.create().texOffs(40, 26).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 4.0F, 2.0F));

        PartDefinition bone = RightArmLower.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(6.0F, 18.0F, -2.0F));

        PartDefinition LeftArm = Body.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(32, 43).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -9.5832F, 0.7081F));

        PartDefinition LeftArmLower = LeftArm.addOrReplaceChild("LeftArmLower", CubeListBuilder.create().texOffs(32, 53).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 4.0F, 2.0F));

        PartDefinition RightLeg = Soldier.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.9F, -11.5832F, 0.2081F));

        PartDefinition RightLegLower = RightLeg.addOrReplaceChild("RightLegLower", CubeListBuilder.create().texOffs(0, 53).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity.isDeadOrDying()) {
            this.animate(entity.death1, SoldierAnimations.Die, ageInTicks);
            this.animate(entity.death2, SoldierAnimations.OtherDie, ageInTicks);
            this.animate(entity.death3, SoldierAnimations.Kersplut, ageInTicks);
        } else {

            if (entity.getTarget() == null)
                this.animateWalk(SoldierAnimations.Walk, limbSwing, limbSwingAmount, 2.0f, 2.0f);
            else
                this.animateWalk(SoldierAnimations.run, limbSwing, limbSwingAmount, 2.0f, 2.0f);

            this.animate(entity.lookLeftState, SoldierAnimations.randomLookAround2, ageInTicks);
            this.animate(entity.lookRightState, SoldierAnimations.randomLookAround, ageInTicks);

            if (entity.punchState.isStarted()) {
                this.animate(entity.punchState, SoldierAnimations.punch, ageInTicks);
            } else {
                if (entity.getMainHandItem().getItem() instanceof GunItem item) {
                    if (item.isPistol()) {
                        this.animate(entity.shootState, SoldierAnimations.PewPew, ageInTicks);
                        this.animate(entity.scopeUpState, SoldierAnimations.AimRifle, ageInTicks);
                        this.animate(entity.scopeDownState, SoldierAnimations.UnAimRifle, ageInTicks);
                    } else if (item.isRifle() || item.isSniper()) {
                        this.animate(entity.shootState, SoldierAnimations.RiflePewPew, ageInTicks);
                        this.animate(entity.scopeUpState, SoldierAnimations.AimRifle, ageInTicks);
                        this.animate(entity.scopeDownState, SoldierAnimations.UnAimRifle, ageInTicks);
                    } else if (item.isMachineGun()) {
                        this.animate(entity.shootState, SoldierAnimations.FireMachineGun, ageInTicks);
                        this.animate(entity.scopeUpState, SoldierAnimations.AimMachineGun, ageInTicks);
                        this.animate(entity.scopeDownState, SoldierAnimations.UnAimMachineGun, ageInTicks);
                    } else if (item.isMissileLauncher()) {
                        this.animate(entity.shootState, SoldierAnimations.FireMissleLauncher, ageInTicks);
                        this.animate(entity.scopeUpState, SoldierAnimations.AimMissleLauncher, ageInTicks);
                        this.animate(entity.scopeDownState, SoldierAnimations.UnAimMissleLauncher, ageInTicks);
                    }
                }
            }

            this.animate(entity.startCancelingDownloadState, SoldierAnimations.CancelDownload, ageInTicks);
            this.animate(entity.keepCancelingDownloadState, SoldierAnimations.KeepCancelingDownload, ageInTicks);
            this.animate(entity.stopCancelingDownloadState, SoldierAnimations.FinishDownloadCancel, ageInTicks);
            
            if (!entity.lookLeftState.isStarted() && !entity.lookRightState.isStarted()) {
                this.Head.yRot = (float) Math.toRadians(netHeadYaw);
                this.Head.xRot = (float) Math.toRadians(headPitch);
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        root().render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public ModelPart root() {
        return Root;
    }

    @Override
    public void translateToHand(HumanoidArm arm, PoseStack stack) {
        this.Root.translateAndRotate(stack);
        this.Soldier.translateAndRotate(stack);
        this.Body.translateAndRotate(stack);
        this.RightArm.translateAndRotate(stack);
        this.RightArmLower.translateAndRotate(stack);
        stack.translate(0.15, -0.15, -0.15);
    }
}
