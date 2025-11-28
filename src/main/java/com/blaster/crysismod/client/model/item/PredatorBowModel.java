package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.PredatorBowAnimations;
import com.blaster.crysismod.client.render.item.PredatorBowRenderer;
import com.blaster.crysismod.item.custom.PredatorBowItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;

public class PredatorBowModel extends AnimatableItemModel<PredatorBowRenderer> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CrysisMod.MODID, "predatorbowmodel"), "main");

    public final ModelPart arrow;

    public PredatorBowModel() {
        super(PredatorBowModel.LAYER_LOCATION, "right_arm", "left_arm", 2.0f);
        arrow = this.root().getChild("right_arm").getChild("Bow").getChild("Arrow");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_arm = partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(35, 61).addBox(-2.75F, 0.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-13.25F, 0.0F, 0.0F));

        PartDefinition Bow = right_arm.addOrReplaceChild("Bow", CubeListBuilder.create().texOffs(0, 67).addBox(-1.75F, -14.0F, -7.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(20, 67).addBox(1.75F, -14.0F, -7.0F, 0.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(84, 21).addBox(-1.0F, -6.25F, -8.25F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(42, 53).addBox(-0.5F, -13.0F, -10.0F, 1.0F, 1.0F, 17.0F, new CubeDeformation(0.0F))
                .texOffs(40, 71).addBox(-1.5F, -13.98F, -4.0F, 3.0F, 5.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(62, 13).addBox(-1.5F, -14.0F, -7.0F, 3.0F, 7.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.25F, 16.0F, 0.0F, 1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r1 = Bow.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(82, 44).addBox(-1.0F, -2.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -7.0F, 1.0F, 0.7418F, 0.0F, 0.0F));

        PartDefinition cube_r2 = Bow.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 54).addBox(-3.0F, -3.0F, -3.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -3.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bottom_half = Bow.addOrReplaceChild("bottom_half", CubeListBuilder.create().texOffs(0, 54).addBox(-0.9994F, 11.3983F, -5.8132F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(36, 84).addBox(-0.9994F, 0.2983F, 4.1868F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 71).addBox(-0.9994F, 5.8983F, -5.0632F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(78, 63).addBox(-0.4994F, 3.8983F, -9.0632F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(42, 84).addBox(-0.9994F, 3.3983F, -2.0632F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(82, 39).addBox(-0.9994F, -0.6017F, -0.5632F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(12, 84).addBox(0.0006F, 0.3983F, -1.8132F, 0.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.0006F, -3.3983F, -4.1868F));

        PartDefinition cube_r3 = bottom_half.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(62, 81).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0006F, 12.3983F, 6.1868F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r4 = bottom_half.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 61).addBox(-1.0F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5006F, 12.3983F, -3.3132F, -1.309F, 0.0F, 0.0F));

        PartDefinition cube_r5 = bottom_half.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(82, 34).addBox(-1.0F, -1.0F, -4.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0006F, 12.3983F, -5.8132F, -0.829F, 0.0F, 0.0F));

        PartDefinition cube_r6 = bottom_half.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(20, 84).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0006F, 9.3983F, -8.5632F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r7 = bottom_half.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(84, 78).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0006F, 0.3983F, 5.1868F, 2.618F, 0.0F, 0.0F));

        PartDefinition cube_r8 = bottom_half.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(84, 75).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0006F, 6.8983F, 3.9368F, 0.917F, -0.0026F, -0.0071F));

        PartDefinition top_half = Bow.addOrReplaceChild("top_half", CubeListBuilder.create().texOffs(62, 0).addBox(-0.999F, 11.0764F, -9.9297F, 2.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(50, 84).addBox(-0.999F, -0.0236F, 0.0703F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 53).addBox(-0.999F, 5.5764F, -9.1797F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.001F, -13.9236F, -0.0703F, 0.0F, 0.0F, -3.1416F));

        PartDefinition cube_r9 = top_half.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(78, 81).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.001F, 12.0764F, 2.0703F, 0.3491F, 0.0F, 0.0F));

        PartDefinition cube_r10 = top_half.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(82, 28).addBox(-1.0F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.501F, 12.0764F, -7.4297F, -1.309F, 0.0F, 0.0F));

        PartDefinition cube_r11 = top_half.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 84).addBox(-1.0F, -1.0F, -4.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.001F, 12.0764F, -9.9297F, -0.829F, 0.0F, 0.0F));

        PartDefinition cube_r12 = top_half.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(28, 84).addBox(-1.0F, -5.0F, 0.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.001F, 9.0764F, -12.6797F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r13 = top_half.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(42, 88).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.001F, 6.5764F, -0.1797F, 0.917F, -0.0026F, -0.0071F));

        PartDefinition TopString = Bow.addOrReplaceChild("TopString", CubeListBuilder.create().texOffs(46, 36).addBox(0.0F, 0.0F, -0.5F, 0.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -23.5F, 7.75F, -1.3963F, 0.0F, 0.0F));

        PartDefinition BottomString = Bow.addOrReplaceChild("BottomString", CubeListBuilder.create().texOffs(5, 37).addBox(0.0F, -0.9267F, -0.0487F, 0.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.75F, 6.75F, 1.3439F, 0.0F, 0.0F));

        PartDefinition Arrow = Bow.addOrReplaceChild("Arrow", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -0.5F, -11.8333F, 0.0F, 1.0F, 31.0F, new CubeDeformation(0.0F))
                .texOffs(62, 28).addBox(-2.0F, 0.0F, 16.1667F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(120, 13).addBox(0.0F, -2.5F, 16.1667F, 0.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(84, 71).addBox(-0.5F, -0.5F, -14.8333F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(56, 84).addBox(0.0F, -1.5F, -14.8333F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(82, 49).addBox(-1.5F, 0.0F, -14.8333F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -9.0F, -10.1667F, 0.0F, 0.0F, -0.0436F));

        PartDefinition left_arm = partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(34, 64).addBox(-5.25F, 0.0F, -4.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(13.25F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(PredatorBowRenderer pRenderer, ItemStack stack, Entity pEntity) {
        super.setupAnim(pRenderer, stack, pEntity);

        if (!(stack.getItem() instanceof PredatorBowItem item))
            return;

        this.animate(pRenderer.idle, PredatorBowAnimations.IDLE, pRenderer.getAgeInTicks(), 1.0f);

//        this.animate(pRenderer.rise, PredatorBowAnimations.EQUIP, pRenderer.getAgeInTicks(), 1.5f);
//        this.animate(pRenderer.startMoving, PredatorBowAnimations.LOWER_BOW_TO_WALK, pRenderer.getAgeInTicks(), 1.0f);
//        this.animate(pRenderer.stopMoving, PredatorBowAnimations.BRING_BOW_BACK_UP, pRenderer.getAgeInTicks(), 1.0f);
//        this.animate(pRenderer.move, PredatorBowAnimations.WALK, pRenderer.getAgeInTicks(), 2.0f);

        final float drawAnimationLengthInTicks = 20;
        float drawSpeed = drawAnimationLengthInTicks / PredatorBowItem.TICKS_TO_WAIT_BY_DRAW_WEIGHT[item.getDrawWeight(stack)]; {
            this.animate(pRenderer.draw, PredatorBowAnimations.DRAW, pRenderer.getAgeInTicks(), drawSpeed);
        }

        this.animate(pRenderer.fire, PredatorBowAnimations.FIRE, pRenderer.getAgeInTicks(), 2.0f);
    }

    @Override
    public void firstPersonTransform(PoseStack pPoseStack) {
        // move the players arms down
        pPoseStack.translate(0, -0.5, -0.5);
        super.firstPersonTransform(pPoseStack);
    }
    @Override
    public void thirdPersonTransform(PoseStack pPoseStack) {
        // move the players arms down
        pPoseStack.translate(-0.375, -0.15, 0.65);
        super.thirdPersonTransform(pPoseStack);
    }
}
