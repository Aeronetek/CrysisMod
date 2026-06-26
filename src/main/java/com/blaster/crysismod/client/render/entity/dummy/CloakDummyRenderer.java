package com.blaster.crysismod.client.render.entity.dummy;


import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class CloakDummyRenderer<T extends Entity> extends EntityRenderer<T> {

    public CloakDummyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(T dummy) {
        return null;
    }

}