package com.blaster.crysismod.nanosuit_functions;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.ArrayList;

public class SuitMode {

    public static final Texture NANOSUIT_HUD = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/hud/nanosuit_1/nanosuit_1_hud.png"), 256, 288);
    public static final ArrayList<SuitMode> MODES = new ArrayList<>();
    public static int CurrentSuitModeId = 0;

    public static final SuitMode
            MAXIMUM_ARMOR = new SuitMode("Maximum Armor", new Color(255, 255, 255), NANOSUIT_HUD.createSubImage(128, 128, 32, 32)),
            MAXIMUM_STRENGTH = new SuitMode("Maximum Strength", new Color(114, 13, 13), NANOSUIT_HUD.createSubImage(160, 160, 32, 32)),
            MAXIMUM_SPEED = new SuitMode("Maximum Speed", new Color(183, 156, 33), NANOSUIT_HUD.createSubImage(128, 160, 32, 32)),
            CLOAK_ENGAGED = new SuitMode("Cloak", new Color(164, 185, 236, 255), NANOSUIT_HUD.createSubImage(160, 128, 32, 32)),
            NULL = new SuitMode("Nothing", new Color(63, 181, 255, 255));

    private final int modeNumber;
    private final String name;
    private Texture texture = NANOSUIT_HUD.createSubImage(128, 192, 32, 32);
    private final Color themeColor;

    protected SuitMode(String name, Color themeColor) {
        MODES.add(this);
        this.themeColor = themeColor;
        this.modeNumber = CurrentSuitModeId++;
        this.name = name;
    }
    protected SuitMode(String name, Color themeColor, Texture texture) {
    	this(name, themeColor);
        this.texture = texture;
    }

    public Color getThemeColor() {
        return themeColor;
    }
    public Texture getTexture() {
        return texture;
    }
    public int getModeNumber(){
        return modeNumber;
    }
    public String getName(){
        return name;
    }

    public static @NotNull SuitMode TranslateModeFromInt(int modeNumber){
        assert modeNumber < MODES.size();
        return MODES.get(modeNumber);
    }

    public static int TranslateModeToInt(SuitMode mode){
        return mode.getModeNumber();
    }
}


