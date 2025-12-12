package com.blaster.crysismod.client.model.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class AnimatableItemModel<T extends CustomItemRenderer> extends HierarchicalModel<Entity> {
    public final ModelPart root;
    public final ModelPart rightarm;
    public final ModelPart leftarm;
    public final float scale;
    public final float inverseScale;

    // - Parameters
    //   - location: The Layer location your createBodyLayer() method is registered with in your forge events
    //   - rightArmName: The name of the right arm (the right arm must exist and must be a child of the root. It must be precisely to scale with the regular players arm more on that later)
    //   - leftArmName: The name of the left arm (the left arm must exist and must be a child of the root. It must be precisely to scale with the regular players arm more on that later)
    //   - scale: the scale at which you made your model bigger than the player's regular model
    /*
        When you create your new model you must create two ModelParts left arm and right arm.
        These two parts will correspond exactly to the players arms and the players arms will be rendered on top of these two pieces
        These two pieces will be made invisible automatically
        When you create these two pieces you must be careful to follow these rules:
         - the arms must be (4 x 12 x 4) * scale in size
         - the pivot point must be at (6.625 x 12 x 0) * scale
         - the left arm must be at (x = -8 * scale), y = (12 - 12 * scale), z = -2 * scale
         - the right arm must be at (x = 4 * scale), y = (12 - 12 * scale), z = -2 * scale
        When all of these rules are followed and the 'scale' parameter passed to the constructor is correctly the multiplier that was used for designing the arms,
        then your arms will appear in the right place
    */
    protected AnimatableItemModel(ModelLayerLocation location, String rightArmName, String leftArmName, float scale) {
        this.root = Minecraft.getInstance().getEntityModels().bakeLayer(location);

        this.rightarm = root.getChild(rightArmName);
        this.leftarm = root.getChild(leftArmName);

        this.scale = scale;
        this.inverseScale = 1.0f / scale;

		this.rightarm.skipDraw = true;
		this.leftarm.skipDraw = true;
    }
    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }


    public void setupAnim(T pRenderer, ItemStack stack, Entity pEntity) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        pRenderer.rightArm = this.rightarm;
        pRenderer.leftArm = this.leftarm;

        pRenderer.scale = this.scale;
        pRenderer.inverseScale = this.inverseScale;
    }

    public void firstPersonTransform(PoseStack pPoseStack) {
        // the player's arm is upside down, let's fix that
        pPoseStack.mulPose((new Quaternionf()).rotationZYX((float) Math.toRadians(180.0f), 0.0f, (float) Math.toRadians(270.0f)));
        // the model is 'this.scale' times the size of the players arms
        // let's scale it down
        pPoseStack.scale(this.inverseScale, this.inverseScale, this.inverseScale);
    }
    public void thirdPersonTransform(PoseStack pPoseStack) {
        // the player's arm is upside down, let's fix that
        pPoseStack.mulPose((new Quaternionf()).rotationZYX((float) Math.toRadians(180.0f), 0.0f, (float) Math.toRadians(270.0f)));
        // the model is 'this.scale' times the size of the players arms
        // let's scale it down
        pPoseStack.scale(this.inverseScale, this.inverseScale, this.inverseScale);
    }

    public void renderToBuffer(PoseStack pPoseStack, boolean firstPerson, VertexConsumer pVertexConsumer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        if (firstPerson) {
            // destroy all of Mojang's hard work trying to prepare the player's hand
            pPoseStack.setIdentity();
            this.firstPersonTransform(pPoseStack);
        } else {
            this.thirdPersonTransform(pPoseStack);
        }
        // render the pistol
        this.root.render(pPoseStack, pVertexConsumer, pPackedLight, pPackedOverlay, pRed, pGreen, pBlue, pAlpha);
    }

    @Override
    @Deprecated(since = "setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead")
    public void renderToBuffer(@NotNull PoseStack pPoseStack, @NotNull VertexConsumer pVertexConsumer, int pPackedLight, int pPackedOverlay, float pRed, float pGreen, float pBlue, float pAlpha) {
        CrysisMod.LOGGER.error("setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead");
    }

        @Override
    @Deprecated(since = "setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead")
    public final void setupAnim(@NotNull Entity pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
        CrysisMod.LOGGER.error("setupAnim(Entity, float, float, float, float, float) is not allowed to be called on an AnimatableItemModel, call setupAnim(T, ItemStack, Entity) instead");
    }

    protected void debugRotations() {
        if (Minecraft.getInstance().options.keyUp.isDown()) {
            rightarm.xRot += 0.05f;
            leftarm.xRot += 0.05f;
        } else {
            rightarm.xRot = 0;
            leftarm.xRot = 0;
        }
        if (Minecraft.getInstance().options.keyDown.isDown()) {
            rightarm.yRot += 0.05f;
            leftarm.yRot += 0.05f;
        } else {
            rightarm.yRot = 0;
            leftarm.yRot = 0;
        }
        if (Minecraft.getInstance().options.keyLeft.isDown() || Minecraft.getInstance().options.keyRight.isDown()) {
            rightarm.zRot += 0.05f;
            leftarm.zRot += 0.05f;
        } else {
            rightarm.zRot = 0;
            leftarm.zRot = 0;
        }
    }
}
