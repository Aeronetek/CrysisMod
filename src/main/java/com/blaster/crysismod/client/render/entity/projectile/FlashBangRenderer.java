package com.blaster.crysismod.client.render.entity.projectile;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.FlashBangModel;
import com.blaster.crysismod.entity.projectile.Flashbang;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class FlashBangRenderer<T extends Flashbang> extends GrenadeRenderer<T> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/flashbang.png");

    public FlashBangRenderer(EntityRendererProvider.Context context) {
        super(context);
    }
    public Model getModel(EntityRendererProvider.Context context) {
        return new FlashBangModel(context.bakeLayer(FlashBangModel.LAYER_LOCATION));
    }

    @Override
    public ResourceLocation getTextureLocation(T grenade) {
        return TEXTURE;
    }


}