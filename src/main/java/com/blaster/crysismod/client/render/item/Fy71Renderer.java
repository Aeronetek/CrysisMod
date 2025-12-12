package com.blaster.crysismod.client.render.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.item.Fy71Animations;
import com.blaster.crysismod.client.animations.ReversibleAnimationState;
import com.blaster.crysismod.client.model.item.Fy71Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public class Fy71Renderer extends CustomItemRenderer {
    public static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation(CrysisMod.MODID, "textures/item/fy71new.png");

    public int tickCount;

    private final Fy71Model model = new Fy71Model();
    public final AnimationState idle = new AnimationState();
    public final AnimationState fire = new AnimationState();
    public final ReversibleAnimationState aim = new ReversibleAnimationState();


    public final AnimationState reload = new AnimationState();

    public Fy71Renderer() {
        super();
    }


    @Override
    public boolean preRender(@Nullable LivingEntity pEntity, ItemStack pItemStack, ItemDisplayContext pDisplayContext, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, int pPackedOverlay) {
        boolean firstPerson = Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON && Minecraft.getInstance().player == pEntity;
        if (firstPerson) {
            if (pEntity != null) {

                this.tickCount = pEntity.tickCount;
                this.updateAnimations(pItemStack, pEntity);

            }

            model.setupAnim(this, pItemStack, pEntity);
        }

        model.renderToBuffer(pPoseStack, firstPerson, pBuffer.getBuffer(RenderType.entityCutout(Fy71Renderer.TEXTURE_LOCATION)), pPackedLight, pPackedOverlay, 1.0f, 1.0f, 1.0f, 1.0f);

        return true;
    }

    @Override
    public void sendAnimationTrigger(int i) {
        switch (i) {
            case GunAnimationTriggers.SHOOT -> {
                fire.start(this.tickCount);
            }
            case GunAnimationTriggers.RELOAD -> {
                reload.start(this.tickCount);
            }
        }
    }

    private void updateAnimations(ItemStack pItemStack, LivingEntity pEntity) {
        idle.startIfStopped(this.tickCount);
        aim.animateBackAndForth(Minecraft.getInstance().options.keyUse.isDown(), this.tickCount, (long) (Fy71Animations.AIM.lengthInSeconds() * 1000));
    }

    public float getAgeInTicks() {
        return this.tickCount + Minecraft.getInstance().getPartialTick();
    }
}
