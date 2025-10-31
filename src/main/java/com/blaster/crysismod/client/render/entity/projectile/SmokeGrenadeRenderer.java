package com.blaster.crysismod.client.render.entity.projectile;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.SmokeGrenadeModel;
import com.blaster.crysismod.entity.projectile.SmokeGrenade;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SmokeGrenadeRenderer <T extends SmokeGrenade> extends GrenadeRenderer<T> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID, "textures/entity/smoke_grenade.png");

    public SmokeGrenadeRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public Model getModel(EntityRendererProvider.Context context) {
        return new SmokeGrenadeModel(context.bakeLayer(SmokeGrenadeModel.LAYER_LOCATION));
    }

    @Override
    public ResourceLocation getTextureLocation(T grenade) {
        return TEXTURE;
    }
}

