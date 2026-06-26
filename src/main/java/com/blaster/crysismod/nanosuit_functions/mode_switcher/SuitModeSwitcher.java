package com.blaster.crysismod.nanosuit_functions.mode_switcher;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.networking.packet.C2S.SuitModeSwitchC2SPacket;
import com.blaster.crysismod.utilities.ModMath;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

@SuppressWarnings("unused")
public class SuitModeSwitcher implements NanosuitHudElement {

    // These variables contain the positions on the minecraft screen.
    // they if your mouse is in the rectangle and the switcher will change your mode to the specified mode.

    public static final Texture NANOSUIT_ONE_HUD = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/hud/nanosuit_1/nanosuit_1_hud.png"), 256, 288);
    private boolean isSwitcherOpen = false, isSwitcherClosing = false;
    private float opennessPercent = 0;
    private int maximumOpenness = (int) (Minecraft.getInstance().getWindow().getGuiScaledWidth() * 0.125);
    private int centerRotation = 0;
    private SuitModeSwitcherElement[] elements = new SuitModeSwitcherElement[0];
    private @Nullable SuitModeSwitcherElement selectedElement = null;

    private final Vec2 upVector = new Vec2(0, 1);
    private final Vec2 rightVector = new Vec2(1, 0);
    private Vec2 arrowVector = new Vec2(0, 1);

    private void Reevaluate(SuitMode[] suitModes) {
        this.centerRotation = 0;
        maximumOpenness = (int) (Minecraft.getInstance().getWindow().getGuiScaledWidth() * 0.125);

        if (elements.length != suitModes.length)
            elements = new SuitModeSwitcherElement[suitModes.length];

        int degrees = 0, rotationStep = 360/suitModes.length;

        for (int i = 0; i < suitModes.length; i++){
            degrees+=rotationStep;
            elements[i] = new SuitModeSwitcherElement(new Vec2(
                    ModMath.rotateXCoordinate(upVector.x, upVector.y, degrees, 0, 0),
                    ModMath.rotateYCoordinate(upVector.x, upVector.y, degrees, 0, 0)
            ), suitModes[i]);
        }
    }

	@Override
    public void render(@NotNull ForgeGui gui, @NotNull GuiGraphics guiGraphics, float partialTick, int screenWidth, int screenHeight, Player player) {
        if (isSwitcherOpen || isSwitcherClosing) {

            RenderCenter: {
                int x = screenWidth / 2;
                int y = screenHeight / 2;
                int size = (int) (screenWidth * 0.05f);
                int u = 0;
                int v = 224;
                int textureSize = 16;

                Graphics2D.drawRotated(guiGraphics.pose(), NANOSUIT_ONE_HUD.createSubImage(u, v, textureSize, textureSize), x - size / 2, y - size / 2,  size, size, centerRotation, x, y);
            }
            RenderOptions:{
                int degrees = 180, rotationStep = 360 / elements.length;

                for (SuitModeSwitcherElement element : elements) {
                    degrees += rotationStep;
                    element.render(gui, guiGraphics, degrees, partialTick, screenWidth, screenHeight);
                }
            }
            RenderArrow: {
            	if (isSwitcherClosing)
            		break RenderArrow;
                Minecraft instance = Minecraft.getInstance();
				double mouseX = instance.mouseHandler.xpos() / instance.getWindow().getGuiScale();
                double mouseY = instance.mouseHandler.ypos() / instance.getWindow().getGuiScale();

                int x = (int) (screenWidth / 2);
                int y = (int) (screenHeight / 2);
                int size = (int) (screenWidth * 0.05f);

                arrowVector = new Vec2((float)(mouseX - x), (float)(mouseY - y));
                arrowVector = arrowVector.normalized().scale(screenWidth * 0.05f);

                x+=arrowVector.x;
                y+=arrowVector.y;

                Vec2 normal = new Vec2(-arrowVector.y, arrowVector.x).normalized();
                x -= normal.x * size/2;
                y -= normal.y * size/2;

                int u = 0;
                int v = 240;
                int textureSize = 16;
                int rotation = (int) Math.toDegrees(Math.acos(upVector.dot(arrowVector.normalized())));
                if (rightVector.dot(arrowVector) > 0)
                    rotation*=-1;
                
                Graphics2D.drawRotated(guiGraphics.pose(), NANOSUIT_ONE_HUD.createSubImage(u, v, textureSize, textureSize), x, y,  size, size, rotation+180, x, y);
            }
        }
    }

    private void tick(){
        if (!isSwitcherOpen && !isSwitcherClosing)
            return;
        centerRotation += 2;
        updateOpenCloseAnimation: {
            // update the open/close animation.
            if (isSwitcherClosing) { // close animation
                opennessPercent = ModMath.Increment(opennessPercent, 0, (float) CrysisMod.GetDelta() * 4);
                if (opennessPercent == 0)
                    isSwitcherClosing = false;
            } else if (opennessPercent < 1) { // open Animation
                opennessPercent = ModMath.Increment(opennessPercent, 1, (float) CrysisMod.GetDelta() * 4);
            }

            for (SuitModeSwitcherElement element : elements) {
                element.tick();
                element.expand(maximumOpenness * opennessPercent);
            }
        }
        updateSelection: {
            if (selectedElement != null)
                selectedElement.setSelected(false);

            float testAccuracy = 1f - (1f / elements.length);
            
            for (SuitModeSwitcherElement element : this.elements) {
                if (arrowVector.normalized().dot(element.getDirection().normalized()) > testAccuracy) {
                    selectedElement = element;
                    break;
                }
            }
            if (selectedElement != null)
                selectedElement.setSelected(true);
        }
    }

    public void tickSwitcher(SuitMode[] suitModes){
        tick();
        Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
        if (KeyBinding.SUIT_MODE_SWITCHER.isDown()){
            if (!isSwitcherOpen) {
                Reevaluate(suitModes);
                isSwitcherOpen = true;
                instance.mouseHandler.releaseMouse();
            }
        } else {
            if (isSwitcherOpen){
                isSwitcherClosing = true;
                isSwitcherOpen = false;
                onSwitcherClose(instance.player);
                instance.mouseHandler.grabMouse();
            }
        }
    }

    protected void onSwitcherClose(Player player) {
        if (selectedElement != null)
            SuitModeSwitchC2SPacket.Send(player, selectedElement.getSuitMode());
    }

    // returns which SuitModeSwitcherElement is being pointed at.
    // may return null so make sure to check that first
    public @Nullable SuitModeSwitcherElement getSelectedElement() {
        return selectedElement;
    }
}
