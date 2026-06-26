package com.blaster.crysismod.client.render.entity.vehicle;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.ParachuteModel;
import com.blaster.crysismod.entity.vehicle.Parachute;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ParachuteRenderer extends MobRenderer<Parachute, ParachuteModel<Parachute>> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/entity/parachute.png");

    public ParachuteRenderer(EntityRendererProvider.Context context) {
        super(context,
                new ParachuteModel<>(context.bakeLayer(ParachuteModel.LAYER_LOCATION)),
                2);
    }

    @Override
    public ResourceLocation getTextureLocation(Parachute entity) {
        return TEXTURE;
    }


}