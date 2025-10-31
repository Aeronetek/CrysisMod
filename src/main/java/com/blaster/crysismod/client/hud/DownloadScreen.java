package com.blaster.crysismod.client.hud;

import java.awt.Rectangle;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.Data.ClientComputerData;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

public class DownloadScreen {
    
    private static final Vec2 DownloadTextUV = new Vec2(0, 0);
    private static final Vec2 DownloadTextSize = new Vec2(96, 16);
    private static final int ProgressBarSize = 48;
    private static final int ProgressBarV = 16;
    private static final int ProgressBarU = ProgressBarSize;
    private static final int CancelationBarU = ProgressBarSize*2;
    
    private static final Texture DOWNLOAD_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/hud/download/download_textures.png"), 144, 64);
    private static final Texture DOWNLOAD_PROGRESS_BAR_TEXTURE = DOWNLOAD_TEXTURE.createSubImage(0, ProgressBarV, ProgressBarSize, ProgressBarSize);
    private static final Texture TEXT_TEXTURE = DOWNLOAD_TEXTURE.createSubImage((int) DownloadTextUV.x, (int) DownloadTextUV.y, (int) DownloadTextSize.x, (int) DownloadTextSize.y);

    private static int getDownloadDrawSize(int screenWidth) {
        return (int) (screenWidth * 0.0675);
    }
    
    private static Rectangle getDownloadIconBounds(int screenWidth, int screenheight) {
        int SizeToDraw = getDownloadDrawSize(screenWidth);

    	return new Rectangle(
	        (int)(screenWidth * 0.5 - SizeToDraw * 0.5), 
	        (int)(screenheight - SizeToDraw * 2),
	        SizeToDraw,
	        SizeToDraw
        );

    }
    
    public static final IGuiOverlay DOWNLOAD_OVERLAY = ((gui, guiGraphics, partialTick, width, height) -> {
        if (ClientComputerData.getState() == null){
            return;
        }
        if (ClientComputerData.getComputerBlock() == null){
            return;
        }
        if (!ClientComputerData.getComputerBlock().isDownLoading(ClientComputerData.getState())) {
            ClientComputerData.set(null);
            return;
        }
        // the bounds for the Download Progress Bar 
        Rectangle bounds = getDownloadIconBounds(width, height);
        int SizeToDraw = getDownloadDrawSize(width);
        int drawWidth = (int) (SizeToDraw*3);
        int drawHeight = (int) (SizeToDraw*0.5);
        Graphics2D.draw(
        		guiGraphics.pose(),
        		TEXT_TEXTURE, 
        		(int) (width * 0.5) - (int) (drawWidth * 0.5),
        		(int) (bounds.y - drawHeight),
        		drawWidth,
        		drawHeight
        		);
        Graphics2D.draw(
        		guiGraphics.pose(),
        		DOWNLOAD_PROGRESS_BAR_TEXTURE, 
        		bounds.x,
        		bounds.y,
        		bounds.width,
        		bounds.height
        		);
    });

    public static final IGuiOverlay DOWNLOAD_PROGRESS_OVERLAY = ((gui, guiGraphics, partialTick, width, height) -> {
        if (ClientComputerData.getComputerBlock() == null || ClientComputerData.getState() == null)
            return;

        if (!ClientComputerData.getComputerBlock().isDownLoading(ClientComputerData.getState())) {
            ClientComputerData.set(null);
            return;
        }
        float maxProgress;
        Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level == null || ClientComputerData.getComputerBlockEntity() == null)
            return;
       
        maxProgress = ClientComputerData.getComputerBlockEntity().maxProgress;
        float progress = ClientComputerData.getComputerBlockEntity().getProgress() / maxProgress;
        Rectangle bounds = getDownloadIconBounds(width, height);
        int drawHeight = (int)((bounds.height * 0.5) * progress);
        int porportionalProgressBarSize = (int) (ProgressBarSize * 0.5 * progress);
        Graphics2D.draw(
	        		guiGraphics.pose(),
	        		DOWNLOAD_TEXTURE.createSubImage(ProgressBarU, ProgressBarV, ProgressBarSize, porportionalProgressBarSize),
	        		bounds.x,
	        		bounds.y,
	        		bounds.width,
	        		drawHeight
        		);
        Graphics2D.draw(
                    guiGraphics.pose(),
                    DOWNLOAD_TEXTURE.createSubImage(ProgressBarU, (int)(ProgressBarV + ProgressBarSize - porportionalProgressBarSize), ProgressBarSize, porportionalProgressBarSize),
                    bounds.x,
                    bounds.y + bounds.height - drawHeight,
                    bounds.width,
                    drawHeight
                );
                
        if (ClientComputerData.getComputerBlockEntity().getCancelationProgress() > 0) 
            return;
        int percent = (int) ((100.0f / maxProgress) * ClientComputerData.getComputerBlockEntity().getProgress());
        guiGraphics.drawCenteredString(minecraft.font, Component.literal(percent + "%").withStyle(ChatFormatting.AQUA), bounds.x + bounds.width / 2 + 2, (int) (bounds.y + bounds.height * 0.6), 1);

    });

    public static final IGuiOverlay DOWNLOAD_STOP_OVERLAY = ((gui, guiGraphics, partialTick, width, height) -> {
        if (ClientComputerData.getState() == null) {
            return;
        }

        if (!ClientComputerData.getComputerBlock().isDownLoading(ClientComputerData.getState())) {
            ClientComputerData.set(null);
            return;
        }

        if (ClientComputerData.getComputerBlockEntity().getCancelationProgress() <= 0) {
            return;
        }
        
        Minecraft minecraft = Minecraft.getInstance();
        float maxProgress = ClientComputerData.getComputerBlockEntity().maxCancelationProgress;
        float progress = ClientComputerData.getComputerBlockEntity().getCancelationProgress() / maxProgress;
        Rectangle bounds = getDownloadIconBounds(width, height);
        int drawHeight = (int)((bounds.height * 0.5) * progress);
        int porportionalProgressBarSize = (int) (ProgressBarSize * 0.5 * progress);
        Graphics2D.draw(
        		guiGraphics.pose(),
        		DOWNLOAD_TEXTURE.createSubImage(CancelationBarU, ProgressBarV, ProgressBarSize, porportionalProgressBarSize),
        		bounds.x,
        		bounds.y,
        		bounds.width,
        		drawHeight
    		);
    Graphics2D.draw(
    		guiGraphics.pose(),
    		DOWNLOAD_TEXTURE.createSubImage(CancelationBarU, (int)(ProgressBarV + ProgressBarSize - porportionalProgressBarSize), ProgressBarSize, porportionalProgressBarSize),
    		bounds.x,
    		bounds.y + bounds.height - drawHeight,
    		bounds.width,
    		drawHeight
		);        
    int percent = (int)(progress * 100.0f);
    guiGraphics.drawCenteredString(minecraft.font, Component.literal(percent + "%").withStyle(ChatFormatting.RED), bounds.x + bounds.width / 2 + 2, (int) (bounds.y + bounds.height *0.6), 1);
    });

}
