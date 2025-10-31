package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.client.render.world.Graphics3D;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.awt.*;

public class BulletRenderer extends EntityRenderer<AbstractModProjectile> {

    public BulletRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(AbstractModProjectile bullet, float pEntityYaw, float partialTick, @NotNull PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        Vec3 pos = bullet.getEyePosition(partialTick);

        final float lineWidth = 5.0f;
        float maxDistance = 1.5f;
        Vec3 endPos;
        if (bullet.getOwner() != null) {
            float distance = (float) pos.distanceTo(bullet.getOwner().getEyePosition(partialTick));
            endPos = bullet.getDeltaMovement().normalize().scale(-Math.min(distance, maxDistance));
        } else {
            endPos = bullet.getDeltaMovement().normalize().scale(-maxDistance);
        }
//        in theory we start from {0, 0} and draw a line backward based on how fast we ar going
//        we start from {0, 0} because the PoseStack that we have been given is already translated to our position
        Graphics3D.drawLine(poseStack, Vec3.ZERO, endPos.scale(0.5f), lineWidth, Color.RED);
        Graphics3D.drawLine(poseStack, Vec3.ZERO, endPos.scale(0.75f), lineWidth * 0.5f, Color.PINK);
        Graphics3D.drawLine(poseStack, Vec3.ZERO, endPos, lineWidth * 0.25f, Color.ORANGE);
    }

    @Override
    public ResourceLocation getTextureLocation(AbstractModProjectile p_114482_) {
        return null;
    }


}