package com.blaster.crysismod.nanosuit_functions.mode_switcher;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.utilities.ModMath;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.gui.overlay.ForgeGui;

import java.awt.*;

public class SuitModeSwitcherElement {

    public static final Texture NANOSUIT_ONE_HUD = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/hud/nanosuit_1/nanosuit_1_hud.png"), 256, 288);
    // selecting code...
    private boolean selected = false;
    private float scalePercent = 0.0f;
    private final float MaxScale = 1.15f;
    private final float MinScale = 1f;
    // visuals...
    private final Vec2 startingPosition;
    private Vec2 direction;
    private final SuitMode suitMode;

    public SuitModeSwitcherElement(Vec2 startingPosition, SuitMode suitMode){
        this.startingPosition = startingPosition;
        this.direction = startingPosition;
        this.suitMode = suitMode;
    }

    public void render(ForgeGui gui, GuiGraphics guiGraphics, int rotationDegrees, float partialTick, int screenWidth, int screenHeight) {
        Minecraft instance = Minecraft.getInstance();
		Player player = instance.player;
        if (player == null)
            return;
        ItemStack stack = NanosuitUtilities.GetNanosuitChestItemStack(player);
        if (stack == null)
            return;
        NanosuitItem item = (NanosuitItem) stack.getItem();

        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
        if (nanosuit == null)
            return;

        int size = (int) (screenWidth * 0.05f);
        int x = (int) (screenWidth / 2 + direction.x);
        int y = (int) (screenHeight / 2 + direction.y);
        int u = 16;
        int v = 224;
        int textureSize = 32;

        size *= MinScale + ((MaxScale-MinScale)*scalePercent);
        
        Color color = nanosuit.getSwitcherColor(stack, selected, suitMode);
        
        Graphics2D.drawRotated(guiGraphics.pose(), NANOSUIT_ONE_HUD.createSubImage(u, v, textureSize, textureSize), x - size / 2, y - size / 2, size, size, rotationDegrees, x, y, color);
        size/=1.75;
        Graphics2D.draw(guiGraphics.pose(), suitMode.getTexture(), x-size/2, y-size/2, size, size, color);
        if (selected)
        	guiGraphics.drawCenteredString(instance.font, Component.literal(item.getHoverTextForSuitMode(player, suitMode, stack)), x, y - (int) (size * 1.2f), color.getRGB());
        
    }

    public void tick(){
        // update the scale/shrink animation.
        if (scalePercent > 0 && !selected) { // shrink animation
            scalePercent = ModMath.Increment(scalePercent, 0, 0.15f);
        } else if (selected) { // scale Animation
            scalePercent = ModMath.Increment(scalePercent, 1, 0.15f);
        }
    }

    public void expand(float amount){
        direction = startingPosition.scale(amount);
    }

    public Vec2 getDirection() {
        return startingPosition;
    }

    public SuitMode getSuitMode() {
        return suitMode;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}
