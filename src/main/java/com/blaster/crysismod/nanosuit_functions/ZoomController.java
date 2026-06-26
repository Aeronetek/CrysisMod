package com.blaster.crysismod.nanosuit_functions;

import net.minecraft.util.Mth;

public class ZoomController {
	
    public static float MAX_ZOOM_IN = 100f;
    public static float MAX_ZOOM_OUT = 40f;
	
    private static float zoomLevel;
    private static boolean zooming;
    
    public static void Zoom(float amount) {
        zoomLevel += amount;
        zoomLevel = Mth.clamp(zoomLevel, MAX_ZOOM_OUT, MAX_ZOOM_IN);
    }
    
    public static boolean isZooming() {
    	return zooming;
    }
    
    public static float getZoomLevel() {
    	return zoomLevel;
    }
    
    public static void setZooming(boolean zooming) {
    	ZoomController.zooming = zooming;
    }
    
    public static void setZoomLevel(float level) {
    	ZoomController.zoomLevel = level;
    }
}
