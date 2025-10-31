package com.blaster.crysismod.ui;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.awt.*;
import java.util.ArrayList;

public class NanosuitUpgradeTileScroller extends AbstractWidget {

    public static final Texture UPGRADE_MENU_SPRITES_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_menu_sprites.png"), 256, 384);
    public static final Texture UPGRADE_LOCKED_TEXTURE = UPGRADE_MENU_SPRITES_TEXTURE.createSubImage(0, 96, 32, 32);
    public static final Texture UPGRADE_CAN_SCROLL_TEXTURE = UPGRADE_MENU_SPRITES_TEXTURE.createSubImage(32, 96, 64, 32);

    private final ArrayList<NanoSuitUpgrade> upgrades = new ArrayList<>();
    private final ArrayList<Rectangle> upgradeBounds = new ArrayList<>();
    private final Rectangle clippingBounds = new Rectangle();
    private final Rectangle scrolledBounds = new Rectangle();
    private final ItemStack nanosuitItemStack;
    private final NanosuitItem nanosuit;
    private final int UPGRADE_SQUARE_SIZE = this.width;
    private boolean scrolling = false;
    private double scrollDirection = 0;
    private int scrollProgress = 0;
    private int selectedUpgradeIndex = -1;

    public NanosuitUpgradeTileScroller(int x, int y, int upgradePanelSize, ItemStack nanosuitItemStack) {
        super(x, y, upgradePanelSize, (int) (upgradePanelSize * 4 + (upgradePanelSize * (0.2 * 3))) + 1, Component.literal(""));
        scrolledBounds.setBounds(x, y, upgradePanelSize, upgradePanelSize);
        this.nanosuitItemStack = nanosuitItemStack;
        this.nanosuit = (NanosuitItem) nanosuitItemStack.getItem();
    }

    public void clearSelection() {
        selectedUpgradeIndex = -1;
    }

    public boolean contains(double x, double y) {
        return clippingBounds.contains(x, y);
    }

    public void tick() {
        // tick scroll:
        if (scrolling) {
            scrolledBounds.y += scrollDirection;
            for (Rectangle rectangle : upgradeBounds) rectangle.y += scrollDirection;
            scrollProgress += (int) scrollDirection;
            int endPoint = (int) (UPGRADE_SQUARE_SIZE + (UPGRADE_SQUARE_SIZE * 0.2));
            if (Math.abs(scrollProgress) >= endPoint) {
                int inaccuracy = Math.abs(scrollProgress) - endPoint;

                if (inaccuracy != 0)
                    if (scrollDirection > 0) {
                        scrolledBounds.y -= inaccuracy;
                        for (Rectangle rectangle : upgradeBounds) rectangle.y -= inaccuracy;
                    } else {
                        scrolledBounds.y += inaccuracy;
                        for (Rectangle rectangle : upgradeBounds) rectangle.y += inaccuracy;
                    }

                scrolling = false;
                scrollProgress = 0;
            }
        }
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int p_268034_, int p_268009_, float p_268085_) {

        clippingBounds.setBounds(getX(), getY(), getWidth(), getHeight());
        graphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; i < upgrades.size(); i++) {
            NanoSuitUpgrade upgrade = upgrades.get(i);
            int x = getX();
            int y = (int) (scrolledBounds.y + (i * UPGRADE_SQUARE_SIZE) + ((UPGRADE_SQUARE_SIZE * 0.2) * i));
            int width = UPGRADE_SQUARE_SIZE, height = UPGRADE_SQUARE_SIZE;
            int u = 0;
            int v = 0;

            Texture texture = upgrade.getTexture();

            if (y > clippingBounds.y + clippingBounds.height)
                continue;
            if (y + height < clippingBounds.y)
                continue;
            if (y < clippingBounds.y) {
                v += Math.abs(clippingBounds.y - y);
                height -= Math.abs(clippingBounds.y - y);
            } else if (y + height > clippingBounds.y + clippingBounds.height)
                height -= (y + height) - (clippingBounds.y + clippingBounds.height);
            if (!nanosuit.isUpgradeEnabled(nanosuitItemStack, i))
                graphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);

            Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UpgradeBackground);
            Graphics2D.draw(graphics.pose(), texture.createSubImage(u, v,texture.getCutoutWidth(), texture.getCutoutHeight()), x, y,  width, height);

            this.drawTileOverlay(graphics, upgrade, u, v, x, y, width, height, i);

        }
        if (canScrollUp()) {
            Graphics2D.draw(graphics.pose(), UPGRADE_CAN_SCROLL_TEXTURE, getX(), getY() + getHeight(), UPGRADE_SQUARE_SIZE, UPGRADE_SQUARE_SIZE / 2);
        }
        if (canScrollDown()) {
            graphics.pose().pushPose();
                graphics.pose().rotateAround(Axis.ZN.rotationDegrees(180), getX() + (UPGRADE_SQUARE_SIZE / 2f), getY() + (UPGRADE_SQUARE_SIZE / 4f), 0);
                Graphics2D.draw(graphics.pose(), UPGRADE_CAN_SCROLL_TEXTURE, getX(), getY() + UPGRADE_SQUARE_SIZE / 2, UPGRADE_SQUARE_SIZE, UPGRADE_SQUARE_SIZE / 2);
            graphics.pose().popPose();
        }
        renderSelectionBox:{
            if (selectedUpgradeIndex < 0 || selectedUpgradeIndex >= upgradeBounds.size())
                break renderSelectionBox;

            Rectangle rectangle = upgradeBounds.get(selectedUpgradeIndex);
            int y = rectangle.y;
            int height = rectangle.height;

            if (y > clippingBounds.y + clippingBounds.height)
                break renderSelectionBox;

            if (y + height < clippingBounds.y)
                break renderSelectionBox;

            if (y < clippingBounds.y) {
                y += Math.abs(clippingBounds.y - y);
                height -= Math.abs(clippingBounds.y - y);
            } else if (y + height > clippingBounds.y + clippingBounds.height)
                height -= (y + height) - (clippingBounds.y + clippingBounds.height);
            Graphics2D.drawRect(graphics, rectangle.x, y, rectangle.width, height, ModColors.UpgradeSelected);

        }
    }

    private void drawTileOverlay(GuiGraphics graphics, NanoSuitUpgrade upgrade, int u, int v, int x, int y, int width, int height, int upgradeIndex) {
        if (upgrade instanceof NanosuitArmorUpgrade armorUpgrade) {
            if (!armorUpgrade.isUnlocked(nanosuitItemStack)) {
                Graphics2D.draw(graphics.pose(), UPGRADE_LOCKED_TEXTURE.createSubImage(u, v, 32, 32), x, y, width, height);
                if (clippingBounds.contains(x + width / 2, y + height / 2)) {
                    Minecraft instance = Minecraft.getInstance();
                    graphics.drawCenteredString(instance.font, "" + upgrade.getPrice(), x + width / 2, y + height / 2, Color.WHITE.getRGB());
                }
            } else if (!armorUpgrade.isEnabled(nanosuitItemStack)) {
                Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UpgradeDisable);
            }
        } else {
            if (!nanosuit.isSuitUpgradeUnlocked(nanosuitItemStack, upgradeIndex)) {
                Graphics2D.draw(graphics.pose(), UPGRADE_LOCKED_TEXTURE.createSubImage(u, v, 32, 32), x, y, width, height);
                if (clippingBounds.contains(x + width / 2, y + height / 2)) {
                    Minecraft instance = Minecraft.getInstance();
                    graphics.drawCenteredString(instance.font, "" + upgrade.getPrice(), x + width / 2, y + height / 2, Color.WHITE.getRGB());
                }
            } else if (!nanosuit.isUpgradeEnabled(nanosuitItemStack, upgradeIndex)) {
                Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UpgradeDisable);
            }
        }
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {

        for (int i = 0; i < upgradeBounds.size(); i++) {
            Rectangle bounds = upgradeBounds.get(i);
            if (bounds.contains(x, y)) {
                selectedUpgradeIndex = i;
                break;
            } else {
                selectedUpgradeIndex = -1;
            }
        }

        return super.mouseReleased(x, y, button);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollDelta) {
        if (scrolling)
            return super.mouseScrolled(x, y, scrollDelta);

        boolean scrollingDown = scrollDelta > 0;

        if ((scrollingDown && canScrollDown()) || (!scrollingDown && canScrollUp()))
            scrolling = true;
        scrollDirection = scrollDelta * 4;

        return super.mouseScrolled(x, y, scrollDelta);
    }

    public boolean canScrollUp() {
        return (upgrades.size() > 4 && scrolledBounds.y + scrolledBounds.height > getY() + getHeight() + 1);
    }

    public boolean canScrollDown() {
        return (upgrades.size() > 4 && scrolledBounds.y < getY() - 1);
    }

    public void addUpgrade(NanoSuitUpgrade upgrade) {
        upgradeBounds.add(new Rectangle((int) scrolledBounds.getX(), (int) (scrolledBounds.getY() + scrolledBounds.getWidth() * upgrades.size() + ((scrolledBounds.getWidth() * 0.2) * (Math.max(upgrades.size(), 0)))), UPGRADE_SQUARE_SIZE, UPGRADE_SQUARE_SIZE));
        upgrades.add(upgrade);
        scrolledBounds.setSize((int) scrolledBounds.getWidth(), (int) (scrolledBounds.getWidth() * upgrades.size() + ((scrolledBounds.getWidth() * 0.2) * (upgrades.size() - 1))));
    }

    public ItemStack getNanosuitItemStack(){
        return nanosuitItemStack;
    }
    public NanosuitItem getNanosuitItem() {
        if (nanosuitItemStack.getItem() instanceof NanosuitItem)
            return (NanosuitItem) nanosuitItemStack.getItem();
        return null;
    }

    public NanoSuitUpgrade[] getUpgrades() {
        NanoSuitUpgrade[] suitUpgrades = new NanoSuitUpgrade[upgrades.size()];
        return upgrades.toArray(suitUpgrades);
    }

    public NanoSuitUpgrade getSelectedUpgrade() {
        if (selectedUpgradeIndex < 0 || selectedUpgradeIndex >= upgrades.size())
            return null;
        else return upgrades.get(selectedUpgradeIndex);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }

    public int getSelectedUpgradeIndex() {
        return selectedUpgradeIndex;
    }
}
