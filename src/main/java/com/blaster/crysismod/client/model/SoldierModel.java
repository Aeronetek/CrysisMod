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
    private final ModelPart BackPack;
    private final ModelPart RightArm;
    private final ModelPart Gun;
    private final ModelPart LeftArm;
    private final ModelPart HeadRotator;
    private final ModelPart Head;
    private final ModelPart Eyes;
    private final ModelPart EyeLids;
    private final ModelPart LeftEyeLid;
    private final ModelPart RightEyeLid;
    private final ModelPart RightLeg;
    private final ModelPart LeftLeg;

    public SoldierModel() {
        this.Root = Minecraft.getInstance().getEntityModels().bakeLayer(SoldierModel.LAYER_LOCATION).getChild("Root");
        this.Soldier = this.Root.getChild("Soldier");
        this.Body = this.Soldier.getChild("Body");
        this.BackPack = this.Body.getChild("BackPack");
        this.RightArm = this.Body.getChild("RightArm");
        this.Gun = this.RightArm.getChild("Gun");
        this.LeftArm = this.Body.getChild("LeftArm");
        this.HeadRotator = this.Body.getChild("HeadRotator");
        this.Head = this.HeadRotator.getChild("Head");
        this.Eyes = this.Head.getChild("Eyes");
        this.EyeLids = this.Head.getChild("EyeLids");
        this.LeftEyeLid = this.EyeLids.getChild("LeftEyeLid");
        this.RightEyeLid = this.EyeLids.getChild("RightEyeLid");
        this.RightLeg = this.Soldier.getChild("RightLeg");
        this.LeftLeg = this.Soldier.getChild("LeftLeg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Root = partdefinition.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition Soldier = Root.addOrReplaceChild("Soldier", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Body = Soldier.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 32).addBox(-4.0F, -12.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition BackPack = Body.addOrReplaceChild("BackPack", CubeListBuilder.create().texOffs(64, 16).addBox(-3.5F, -1.0F, 0.25F, 7.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(82, 23).addBox(-4.0F, 1.0F, 0.75F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(89, 19).addBox(3.0F, 1.0F, 0.75F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(89, 29).addBox(-3.25F, 1.0F, 3.25F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(88, 24).addBox(1.25F, 1.0F, 3.25F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 24).addBox(-4.0F, 4.0F, 0.25F, 8.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(80, 33).addBox(-0.5F, 1.0F, 2.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 1.75F));

        PartDefinition RightArm = Body.addOrReplaceChild("RightArm", CubeListBuilder.create(), PartPose.offset(-5.0F, -9.5F, 0.0F));

        PartDefinition RightArmLayer_r1 = RightArm.addOrReplaceChild("RightArmLayer_r1", CubeListBuilder.create().texOffs(40, 32).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F))
                .texOffs(40, 16).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition Gun = RightArm.addOrReplaceChild("Gun", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, 7.0F, 0.0F));

        PartDefinition LeftArm = Body.addOrReplaceChild("LeftArm", CubeListBuilder.create(), PartPose.offset(5.0F, -9.5F, 0.0F));

        PartDefinition LeftArmLayer_r1 = LeftArm.addOrReplaceChild("LeftArmLayer_r1", CubeListBuilder.create().texOffs(48, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F))
                .texOffs(32, 48).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition HeadRotator = Body.addOrReplaceChild("HeadRotator", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

        PartDefinition Head = HeadRotator.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F))
                .texOffs(64, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Eyes = Head.addOrReplaceChild("Eyes", CubeListBuilder.create().texOffs(1, 0).addBox(1.25F, -0.5F, -0.99F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(1, 0).addBox(-2.25F, -0.5F, -0.99F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.5F, -2.98F));

        PartDefinition EyeLids = Head.addOrReplaceChild("EyeLids", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, -2.98F));

        PartDefinition LeftEyeLid = EyeLids.addOrReplaceChild("LeftEyeLid", CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offset(2.0F, 0.0F, 0.0F));

        PartDefinition RightEyeLid = EyeLids.addOrReplaceChild("RightEyeLid", CubeListBuilder.create().texOffs(16, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offset(-2.0F, 0.0F, 0.0F));

        PartDefinition RightLeg = Soldier.addOrReplaceChild("RightLeg", CubeListBuilder.create(), PartPose.offset(-1.9F, -12.0F, 0.0F));

        PartDefinition RightLegLayer_r1 = RightLeg.addOrReplaceChild("RightLegLayer_r1", CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F))
                .texOffs(0, 16).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.25F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0436F));

        PartDefinition LeftLeg = Soldier.addOrReplaceChild("LeftLeg", CubeListBuilder.create(), PartPose.offset(1.9F, -12.0F, 0.0F));

        PartDefinition LeftLegLayer_r1 = LeftLeg.addOrReplaceChild("LeftLegLayer_r1", CubeListBuilder.create().texOffs(0, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.25F))
                .texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, 0.0F, 0.0F, 0.0F, 0.0F, -0.0436F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(Soldier entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity.isDeadOrDying()) {
            this.animate(entity.death, SoldierAnimations.DEATHS[entity.deathAnimationIndex], ageInTicks);
        } else {

            if (entity.getTarget() == null)
                this.animateWalk(SoldierAnimations.WALK, limbSwing, limbSwingAmount, 4.0f, 2.0f);
            else
                this.animateWalk(SoldierAnimations.GUN_WALK, limbSwing, limbSwingAmount, 2.0f, 2.0f);

            this.animate(entity.punchState, SoldierAnimations.MELEE_WITH_GUN, ageInTicks);
            if (entity.getMainHandItem().getItem() instanceof GunItem item) {
                if (item.isMachineGun()) {
                    this.animate(entity.shootState, SoldierAnimations.MINIGUN_FIRE, ageInTicks);
                    this.animate(entity.scopeUpState, SoldierAnimations.MINIGUN_POSE, ageInTicks);
                    entity.scopeUpState.clamp((long) (SoldierAnimations.MINIGUN_POSE.lengthInSeconds() * 1000));
                } else if (item.isMissileLauncher()) {
                    this.animate(entity.shootState, SoldierAnimations.FIRE, ageInTicks);
                    this.animate(entity.scopeUpState, SoldierAnimations.GUN_POSE, ageInTicks);
                    entity.scopeUpState.clamp((long) (SoldierAnimations.GUN_POSE.lengthInSeconds() * 1000));
                } else {
                    this.animate(entity.shootState, SoldierAnimations.FIRE, ageInTicks);
                    this.animate(entity.scopeUpState, SoldierAnimations.GUN_POSE, ageInTicks);
                    entity.scopeUpState.clamp((long) (SoldierAnimations.GUN_POSE.lengthInSeconds() * 1000));
                }
            }

            this.animate(entity.startCancelingDownloadState, SoldierAnimations.DEATH, ageInTicks);
            this.animate(entity.keepCancelingDownloadState, SoldierAnimations.DEATH_FALL_OVER, ageInTicks);
            this.animate(entity.stopCancelingDownloadState, SoldierAnimations.DEATH, ageInTicks);

            this.Head.yRot = (float) Math.toRadians(netHeadYaw);
            this.Head.xRot = (float) Math.toRadians(headPitch);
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
        stack.translate(0.0f, -0.15, 0.0f);
    }
}
