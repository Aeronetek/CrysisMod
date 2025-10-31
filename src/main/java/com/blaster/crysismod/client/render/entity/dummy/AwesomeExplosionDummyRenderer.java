package com.blaster.crysismod.client.render.entity.dummy;


import com.blaster.crysismod.entity.dummy.AwesomeExplosionDummy;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class AwesomeExplosionDummyRenderer extends EntityRenderer<AwesomeExplosionDummy> {

    public AwesomeExplosionDummyRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(AwesomeExplosionDummy dummy) {
        return null;
    }

}