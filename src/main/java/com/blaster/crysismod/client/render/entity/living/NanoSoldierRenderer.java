package com.blaster.crysismod.client.render.entity.living;

import java.awt.Color;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.living.NanoSoldier;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class NanoSoldierRenderer extends SoldierRenderer<NanoSoldier> {
    public static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID, "textures/entity/nano_soldier.png");
    public static final ResourceLocation CLOAK = new ResourceLocation(CrysisMod.MODID, "textures/entity/null.png");
    public static final ResourceLocation OVERLAY = new ResourceLocation(CrysisMod.MODID, "textures/entity/soldier_suit_mode_overlay.png");

    public NanoSoldierRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void onPostRenderSoldier(NanoSoldier soldier, float iDontKnow, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
    	poseStack.pushPose();
 		
    		poseStack.scale(1.01f, 1.01f, 1.01f);
    		
    		Color color = soldier.getOverlayColor();
	    	VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entityTranslucent(OVERLAY));
	        this.model.renderToBuffer(	
	        							poseStack, 							// the transform matrix of this entity
	        							vertexconsumer, 					// the shader and vertex data that we should use
	        							packedLight,						// I think this is a light index or something, but have no idea
	        							OverlayTexture.NO_OVERLAY,			// This parameter is basically the creeper about to explode overlay that we don't want, so we pass in OverlayTexture.NO_OVERLAY
	        							((float)color.getRed())/255.0f, 		// tint color red from 0-1
	        							((float)color.getGreen())/255.0f, 	// tint color green from 0-1
	        							((float)color.getBlue())/255.0f, 		// tint color blue from 0-1
	        							((float)color.getAlpha())/255.0f		// tint color alpha from 0-1
	       );

        poseStack.popPose();
        
    	super.onPostRenderSoldier(soldier, iDontKnow, partialTick, poseStack, bufferSource, packedLight);
    }
    
    @Override
    public ResourceLocation getTextureLocation(NanoSoldier soldier) {
        if (soldier.getMode() == SuitMode.CLOAK_ENGAGED)
            return CLOAK;
        else
            return TEXTURE;
    }
}
