package com.blaster.crysismod.client.render.entity.living;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.SoldierModel;
import com.blaster.crysismod.entity.living.Soldier;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;

public class SoldierRenderer<SOLDIER extends Soldier> extends MobRenderer<SOLDIER, SoldierModel<SOLDIER>> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID, "textures/entity/new_soldier.png");

    public SoldierRenderer(EntityRendererProvider.Context context) {
        super(context, new SoldierModel<>(context.bakeLayer(SoldierModel.LAYER_LOCATION)), 0.7F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    public void render(SOLDIER soldier, float iDontKnow, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.client.event.RenderLivingEvent.Pre<>(soldier, this, partialTick, poseStack, bufferSource, packedLight))) return;
        poseStack.pushPose();
        this.model.attackTime = this.getAttackAnim(soldier, partialTick);

        boolean shouldSit = soldier.isPassenger() && (soldier.getVehicle() != null && soldier.getVehicle().shouldRiderSit());
        this.model.riding = shouldSit;
        this.model.young = soldier.isBaby();
        float f = Mth.rotLerp(partialTick, soldier.yBodyRotO, soldier.yBodyRot);
        float f1 = Mth.rotLerp(partialTick, soldier.yHeadRotO, soldier.yHeadRot);
        float f2 = f1 - f;
        if (shouldSit && soldier.getVehicle() instanceof LivingEntity livingentity) {
            f = Mth.rotLerp(partialTick, livingentity.yBodyRotO, livingentity.yBodyRot);
            f2 = f1 - f;
            float f3 = Mth.wrapDegrees(f2);
            if (f3 < -85.0F) {
                f3 = -85.0F;
            }

            if (f3 >= 85.0F) {
                f3 = 85.0F;
            }

            f = f1 - f3;
            if (f3 * f3 > 2500.0F) {
                f += f3 * 0.2F;
            }

            f2 = f1 - f;
        }

        float f6 = Mth.lerp(partialTick, soldier.xRotO, soldier.getXRot());
        if (isEntityUpsideDown(soldier)) {
            f6 *= -1.0F;
            f2 *= -1.0F;
        }

        if (soldier.hasPose(Pose.SLEEPING)) {
            Direction direction = soldier.getBedOrientation();
            if (direction != null) {
                float f4 = soldier.getEyeHeight(Pose.STANDING) - 0.1F;
                poseStack.translate((float)(-direction.getStepX()) * f4, 0.0F, (float)(-direction.getStepZ()) * f4);
            }
        }

        float f7 = this.getBob(soldier, partialTick);
        this.setupRotations(soldier, poseStack, f7, f, partialTick);
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        this.scale(soldier, poseStack, partialTick);
        poseStack.translate(0.0F, -1.501F, 0.0F);
        float f8 = 0.0F;
        float f5 = 0.0F;
        if (!shouldSit && soldier.isAlive()) {
            f8 = soldier.walkAnimation.speed(partialTick);
            f5 = soldier.walkAnimation.position(partialTick);
            if (soldier.isBaby()) {
                f5 *= 3.0F;
            }

            if (f8 > 1.0F) {
                f8 = 1.0F;
            }
        }

        this.model.prepareMobModel(soldier, f5, f8, partialTick);
        this.model.setupAnim(soldier, f5, f8, f7, f2, f6);
        Minecraft minecraft = Minecraft.getInstance();
        boolean visible = this.isBodyVisible(soldier);
        boolean isPartiallyVisibleToPlayer = !visible && (minecraft.player != null && !soldier.isInvisibleTo(minecraft.player));
        boolean isGlowing = minecraft.shouldEntityAppearGlowing(soldier);
        RenderType rendertype = this.getRenderType(soldier, visible, isPartiallyVisibleToPlayer, isGlowing);
        if (rendertype != null) {
            VertexConsumer vertexconsumer = bufferSource.getBuffer(rendertype);
            int overlay = getOverlayCoords(soldier, this.getWhiteOverlayProgress(soldier, partialTick));
            this.onPreRenderSoldier(soldier, iDontKnow, partialTick, poseStack, bufferSource, packedLight);
            this.model.renderToBuffer(poseStack, vertexconsumer, packedLight, overlay, 1.0F, 1.0F, 1.0F, isPartiallyVisibleToPlayer ? 0.15F : 1.0F);
            this.onPostRenderSoldier(soldier, iDontKnow, partialTick, poseStack, bufferSource, packedLight);
        }

        if (!soldier.isSpectator()) {
            for(RenderLayer<SOLDIER, SoldierModel<SOLDIER>> renderlayer : this.layers) {
                renderlayer.render(poseStack, bufferSource, packedLight, soldier, f5, f8, partialTick, f7, f2, f6);
            }
        }

        poseStack.popPose();
        super.render(soldier, iDontKnow, partialTick, poseStack, bufferSource, packedLight);
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(new net.minecraftforge.client.event.RenderLivingEvent.Post<>(soldier, this, partialTick, poseStack, bufferSource, packedLight));
    }
    
    void onPreRenderSoldier(SOLDIER soldier, float iDontKnow, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
    	
    }

    void onPostRenderSoldier(SOLDIER soldier, float iDontKnow, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
    	
    }

    public static int getOverlayCoords(LivingEntity entity, float u) {
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(entity.hurtTime > 0 && !entity.isDeadOrDying()));
    }

    private static float sleepDirectionToRotation(Direction p_115329_) {
        switch (p_115329_) {
            case SOUTH:
                return 90.0F;
            case WEST:
                return 0.0F;
            case NORTH:
                return 270.0F;
            case EAST:
                return 180.0F;
            default:
                return 0.0F;
        }
    }

    protected void setupRotations(SOLDIER soldier, PoseStack poseStack, float p_115319_, float p_115320_, float p_115321_) {
        if (this.isShaking(soldier)) {
            p_115320_ += (float)(Math.cos((double)soldier.tickCount * 3.25D) * Math.PI * (double)0.4F);
        }

        if (!soldier.hasPose(Pose.SLEEPING)) {
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - p_115320_));
        }
        else if (soldier.isAutoSpinAttack()) {
            poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F - soldier.getXRot()));
            poseStack.mulPose(Axis.YP.rotationDegrees(((float)soldier.tickCount + p_115321_) * -75.0F));
        } else if (soldier.hasPose(Pose.SLEEPING)) {
            Direction direction = soldier.getBedOrientation();
            float f1 = direction != null ? sleepDirectionToRotation(direction) : p_115320_;
            poseStack.mulPose(Axis.YP.rotationDegrees(f1));
            poseStack.mulPose(Axis.ZP.rotationDegrees(this.getFlipDegrees(soldier)));
            poseStack.mulPose(Axis.YP.rotationDegrees(270.0F));
        } else if (isEntityUpsideDown(soldier)) {
            poseStack.translate(0.0F, soldier.getBbHeight() + 0.1F, 0.0F);
            poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        }

    }

    public ResourceLocation getTextureLocation(SOLDIER soldier) {
        return TEXTURE;
    }
}
