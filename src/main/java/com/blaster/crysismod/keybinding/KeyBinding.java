package com.blaster.crysismod.keybinding;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class KeyBinding {
    public static final String KEY_CATEGORY_CRYSISMOD = "key.category.crysismod.crysismod";
    public static final String KEY_VISOR = "key.crysismod.visor";
    public static final String KEY_NIGHT_VISION = "key.crysismod.night_vision";
    public static final String KEY_UPGRADE = "key.crysismod.upgrade";
    public static final String KEY_AIR_STOMP = "key.crysismod.air_stomp";
    public static final String KEY_PICKUP = "key.crysismod.pick_up";
    public static final String KEY_SUIT_MODE_SWITCHER = "key.crysismod.suit_mode_switcher";
    public static final String KEY_PARACHUTE = "key.crysismod.parachute";
    public static final String KEY_PULL_UP = "key.crysismod.pull_up";

    public static final KeyMapping VISOR = new KeyMapping(KEY_VISOR, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_B, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping NIGHT_VISION = new KeyMapping(KEY_NIGHT_VISION, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_I, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping UPGRADE = new KeyMapping(KEY_UPGRADE, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_H, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping AIR_STOMP = new KeyMapping(KEY_AIR_STOMP, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_LEFT_ALT, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping PICK_UP = new KeyMapping(KEY_PICKUP, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_F, KEY_CATEGORY_CRYSISMOD);
    
    public static final KeyMapping SUIT_MODE_SWITCHER = new KeyMapping(KEY_SUIT_MODE_SWITCHER, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_V, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping PARACHUTE = new KeyMapping(KEY_PARACHUTE, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_SPACE, KEY_CATEGORY_CRYSISMOD);
            
    public static final KeyMapping PULL_UP = new KeyMapping(KEY_PULL_UP, KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_SPACE, KEY_CATEGORY_CRYSISMOD);
    }
