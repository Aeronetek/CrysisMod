package com.blaster.crysismod.keybinding;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

public class KeyBinding {
    public static final String KEY_CATEGORY_CRYSISMOD = "key.category.crysismod.crysismod";
    public static final String KEY_SWITCH_MODE = "key.crysismod.switch_mode";
    public static final String KEY_VISOR = "key.crysismod.visor";
    public static final String KEY_PRONE = "key.crysismod.prone";
    public static final String KEY_RELOAD = "key.crysismod.reload";
    public static final String KEY_NIGHT_VISION = "key.crysismod.night_vision";
    public static final String KEY_GRENADE = "key.crysismod.grenade";
    public static final String KEY_UPGRADE = "key.crysismod.upgrade";
    public static final String KEY_AIR_STOMP = "key.crysismod.air_stomp";
    public static final String KEY_PICKUP = "key.crysismod.pick_up";
    public static final String KEY_SUIT_MODE_SWITCHER = "key.crysismod.suit_mode_switcher";
    public static final String KEY_PARACHUTE = "key.crysismod.parachute";
    public static final String KEY_PULL_UP = "key.crysismod.pull_up";


    public static final KeyMapping SWITCH_ITEM_MODE = new KeyMapping(KEY_SWITCH_MODE, KeyConflictContext.IN_GAME,
     InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_X, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping PRONE = new KeyMapping(KEY_PRONE, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_Z, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping RELOAD = new KeyMapping(KEY_RELOAD, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_R, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping VISOR = new KeyMapping(KEY_VISOR, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_B, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping NIGHT_VISION = new KeyMapping(KEY_NIGHT_VISION, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_I, KEY_CATEGORY_CRYSISMOD);

    public static final KeyMapping GRENADE = new KeyMapping(KEY_GRENADE, KeyConflictContext.IN_GAME,
        InputConstants.Type.KEYSYM,GLFW.GLFW_KEY_G, KEY_CATEGORY_CRYSISMOD);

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
