package com.blaster.crysismod.ui;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import com.blaster.crysismod.utilities.ModMath;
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

    public static final float SCROLL_SPEED = 8;

    private final ArrayList<NanosuitUpgrade> upgrades = new ArrayList<>();
    private final ArrayList<Rectangle> upgradeBounds = new ArrayList<>();
    private final Rectangle clippingBounds = new Rectangle();
    private final Rectangle scrolledBounds = new Rectangle();
    private final ItemStack nanosuitItemStack;
    private final NanosuitItem nanosuit;
    private double scrollDirection = 0;
    private int scrollProgress = 0;
    private int selectedUpgradeIndex = -1;
    private int scroll = 0;

    public NanosuitUpgradeTileScroller(int x, int y, int upgradePanelSize, ItemStack nanosuitItemStack) {
        super(x, y, upgradePanelSize, NanosuitUpgradeTileScroller.GetHeightByTileSize(upgradePanelSize), Component.literal(""));
        this.scrolledBounds.setBounds(x, y, upgradePanelSize, upgradePanelSize);
        this.nanosuitItemStack = nanosuitItemStack;
        this.nanosuit = (NanosuitItem) nanosuitItemStack.getItem();
    }

    private static int GetHeightByTileSize(int upgradePanelSize) {
        final float COUNT = 4;
        final float SPACING = upgradePanelSize * (0.2f * 3);
        final int PADDING = 1;
        return (int) (upgradePanelSize * COUNT + SPACING) + PADDING;
    }

    private static int GetScrollHeightByTileSize(int upgradePanelSize, int upgradeCount) {
        final float SPACING = ((upgradePanelSize * 0.2f) * (upgradeCount - 1));
        return (int) (upgradePanelSize * upgradeCount + SPACING);
    }

    public boolean contains(double x, double y) {
        return clippingBounds.contains(x, y);
    }

    public void tick() {
        // tick scroll:
        if (this.scrollDirection != 0) {

            if (!this.canScrollUp() && this.scrollDirection > 0) {
                this.scrollDirection = 0;
            } else if (!this.canScrollDown() && this.scrollDirection < 0) {
                this.scrollDirection = 0;
            }

            int scrollDirection = (int) (this.scrollDirection * SCROLL_SPEED);
            {
                this.scrolledBounds.y += scrollDirection;

                for (Rectangle rectangle : this.upgradeBounds)
                    rectangle.y += scrollDirection;

                this.scrollProgress += scrollDirection;
            }
            int upgradeSquareSize = this.width;
            int endPoint = (int) (upgradeSquareSize + (upgradeSquareSize * 0.2));
            if (Math.abs(this.scrollProgress) >= endPoint) {
                int inaccuracy = Math.abs(this.scrollProgress) - endPoint;

                if (inaccuracy != 0)
                    if (scrollDirection > 0) {
                        this.scrolledBounds.y -= inaccuracy;
                        for (Rectangle rectangle : this.upgradeBounds)
                            rectangle.y -= inaccuracy;
                    } else {
                        this.scrolledBounds.y += inaccuracy;
                        for (Rectangle rectangle : this.upgradeBounds)
                            rectangle.y += inaccuracy;
                    }

                this.scroll += this.scrollDirection < 0 ? 1 : -1;

                this.scrollDirection = ModMath.Increment((float) this.scrollDirection, 0, 1.f);

                this.scrollProgress = 0;
            }
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
    }

    @Override
    protected void renderWidget(GuiGraphics graphics, int p_268034_, int p_268009_, float p_268085_) {

        final int x = this.getX();
        final int u = 0;
        final int upgradeSquareSize = this.width;
        final int width = upgradeSquareSize;

        Rectangle clippingBounds = this.clippingBounds;
        {
            clippingBounds.setBounds(getX(), getY(), getWidth(), getHeight());
        }

        graphics.setColor(1.0f, 1.0f, 1.0f, 1.0f);

        for (int i = 0; i < upgrades.size(); i++) {
            NanosuitUpgrade upgrade = upgrades.get(i);
            int y = (int) (scrolledBounds.y + (i * upgradeSquareSize) + ((upgradeSquareSize * 0.2) * i));
            int v = 0;
            int height = upgradeSquareSize;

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

            Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UPGRADE_BACKGROUND);
            Graphics2D.draw(graphics.pose(), texture.createSubImage(u, v,texture.getCutoutWidth(), texture.getCutoutHeight()), x, y,  width, height);

            this.drawTileOverlay(graphics, upgrade, u, v, x, y, width, height, i);

            if (i == this.selectedUpgradeIndex) {
                Graphics2D.drawRect(graphics, x, y, width, height, ModColors.UPGRADE_SELECTED);
            }
        }

        if (canScrollDown()) {
            Graphics2D.draw(graphics.pose(), UPGRADE_CAN_SCROLL_TEXTURE, x, getY() + getHeight(), upgradeSquareSize, upgradeSquareSize / 2.f);
        }
        if (canScrollUp()) {
            graphics.pose().pushPose();
                graphics.pose().rotateAround(Axis.ZN.rotationDegrees(180), x + (upgradeSquareSize / 2f), getY() + (upgradeSquareSize / 4f), 0);
                Graphics2D.draw(graphics.pose(), UPGRADE_CAN_SCROLL_TEXTURE, x, getY() + upgradeSquareSize / 2.f, upgradeSquareSize, upgradeSquareSize / 2.f);
            graphics.pose().popPose();
        }
    }

    private void drawTileOverlay(GuiGraphics graphics, NanosuitUpgrade upgrade, int u, int v, int x, int y, int width, int height, int upgradeIndex) {
        if (upgrade instanceof NanosuitArmorUpgrade armorUpgrade) {
            if (!armorUpgrade.isUnlocked(nanosuitItemStack)) {
                Graphics2D.draw(graphics.pose(), UPGRADE_LOCKED_TEXTURE.createSubImage(u, v, 32, 32), x, y, width, height);
                if (clippingBounds.contains(x + width / 2, y + height / 2)) {
                    Minecraft instance = Minecraft.getInstance();
                    graphics.drawCenteredString(instance.font, "" + upgrade.getPrice(), x + width / 2, y + height / 2, Color.WHITE.getRGB());
                }
            } else if (!armorUpgrade.isEnabled(nanosuitItemStack)) {
                Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UPGRADE_DISABLE);
            }
        } else {
            if (!nanosuit.isSuitUpgradeUnlocked(nanosuitItemStack, upgradeIndex)) {
                Graphics2D.draw(graphics.pose(), UPGRADE_LOCKED_TEXTURE.createSubImage(u, v, 32, 32), x, y, width, height);
                if (clippingBounds.contains(x + width / 2, y + height / 2)) {
                    Minecraft instance = Minecraft.getInstance();
                    graphics.drawCenteredString(instance.font, "" + upgrade.getPrice(), x + width / 2, y + height / 2, Color.WHITE.getRGB());
                }
            } else if (!nanosuit.isUpgradeEnabled(nanosuitItemStack, upgradeIndex)) {
                Graphics2D.fillRect(graphics, x, y, width, height, ModColors.UPGRADE_DISABLE);
            }
        }
    }

    public boolean mouseSelect(double x, double y, int button) {

        for (int i = 0; i < this.upgradeBounds.size(); i++) {
            Rectangle bounds = this.upgradeBounds.get(i);
            if (bounds.contains(x, y)) {
                selectedUpgradeIndex = i;
                return true;
            } else {
                selectedUpgradeIndex = -1;
            }
        }

        return false;
    }

    @Override
    public void setX(int pX) {
        this.scrolledBounds.x = pX;
        super.setX(pX);
    }

    @Override
    public void setY(int pY) {
        this.scrolledBounds.y -= this.getY();
        this.scrolledBounds.y += pY;
        super.setY(pY);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double scrollDelta) {
        boolean scrollingDown = scrollDelta < 0;

        if ((scrollingDown && canScrollDown()) || (!scrollingDown && canScrollUp()))
            this.scroll(scrollDelta);

        return super.mouseScrolled(x, y, scrollDelta);
    }

    public void keyNavigateUp() {
        if (this.selectedUpgradeIndex > 0) {
            this.selectedUpgradeIndex--;
            if (this.selectedUpgradeIndex < this.scroll) {
                if (this.canScrollUp())
                    this.scroll(1);
            }
        }
    }

    public void keyNavigateDown() {
        if (this.selectedUpgradeIndex < this.upgrades.size() - 1) {
            this.selectedUpgradeIndex++;
            if (this.selectedUpgradeIndex >= this.scroll + 4) {
                if (this.canScrollDown())
                    this.scroll(-1);
            }
        }
    }

    public void scroll(double delta) {
        if (this.scrollDirection < 0 != delta < 0) {
            this.scrollDirection = delta;
        } else {
            this.scrollDirection += delta;
        }
    }

    public void scrollTo(int scroll) {
        this.scrollDirection = this.scroll - scroll;
    }

    public int getScroll() {
        return this.scroll;
    }

    public void clearSelection() {
        this.selectedUpgradeIndex = -1;
    }

    public void select(int index) {
        if (index >= this.upgrades.size())
            index = this.upgrades.size() - 1;
        else if (index < -1)
            index = -1;

        this.selectedUpgradeIndex = index;

        int last = this.scroll + 4;

        if (this.selectedUpgradeIndex >= last) {
            this.scroll(last - 1 - this.selectedUpgradeIndex);
        } else if (this.selectedUpgradeIndex < this.scroll) {
            this.scroll(this.scroll - this.selectedUpgradeIndex);
        }
    }

    public boolean canScrollUp() {
        return (upgrades.size() > 4 && this.scroll > this.getMinScroll());
    }

    public boolean canScrollDown() {
        return (upgrades.size() > 4 && this.scroll < this.getMaxScroll());
    }

    public void addUpgrade(NanosuitUpgrade upgrade) {
        final int upgradeSquareSize = this.width;
        scrolledBounds.setSize((int) scrolledBounds.getWidth(), NanosuitUpgradeTileScroller.GetScrollHeightByTileSize((int) scrolledBounds.getWidth(), upgrades.size()));
        upgradeBounds.add(new Rectangle((int) scrolledBounds.getX(), (int) (scrolledBounds.getY() + scrolledBounds.getHeight()), upgradeSquareSize, upgradeSquareSize));
        upgrades.add(upgrade);
    }
    public void clearUpgrades() {
        scrolledBounds.setSize((int) scrolledBounds.getWidth(), 0);
        upgradeBounds.clear();
        upgrades.clear();
    }

    public ItemStack getNanosuitItemStack(){
        return nanosuitItemStack;
    }
    public NanosuitItem getNanosuitItem() {
        if (nanosuitItemStack.getItem() instanceof NanosuitItem)
            return (NanosuitItem) nanosuitItemStack.getItem();
        return null;
    }

    public NanosuitUpgrade[] getUpgrades() {
        NanosuitUpgrade[] suitUpgrades = new NanosuitUpgrade[upgrades.size()];
        return upgrades.toArray(suitUpgrades);
    }

    @Override
    public void setPosition(int pX, int pY) {
        super.setPosition(pX, pY);
        for (int i = 0; i < this.upgradeBounds.size(); i++) {
            Rectangle bounds = this.upgradeBounds.get(i);
            bounds.setSize(pX, pY + GetScrollHeightByTileSize(this.width, i));
        }
    }

    public void setTileSize(int size) {
        this.scrolledBounds.setSize(size, size);
        this.setWidth(size);
        this.setHeight(NanosuitUpgradeTileScroller.GetHeightByTileSize(size));
        for (Rectangle bounds : this.upgradeBounds) {
            bounds.setSize(size, size);
        }
    }

    public void setPosAndTileSize(int pX, int pY, int pSize) {
        super.setPosition(pX, pY);
        this.scrolledBounds.setSize(pSize, pSize);
        this.setWidth(pSize);
        this.setHeight(NanosuitUpgradeTileScroller.GetHeightByTileSize(pSize));
        for (int i = 0; i < this.upgradeBounds.size(); i++) {
            Rectangle bounds = this.upgradeBounds.get(i);
            bounds.setBounds(pX, pY + GetScrollHeightByTileSize(pSize, i), pSize, pSize);
        }
    }

    public int getMinScroll() {
        return 0;
    }

    public int getMaxScroll() {
        return this.upgrades.size() - 4;
    }

    public NanosuitUpgrade getSelectedUpgrade() {
        if (selectedUpgradeIndex < 0 || selectedUpgradeIndex >= upgrades.size())
            return null;
        else return upgrades.get(selectedUpgradeIndex);
    }

    public int getSelectedUpgradeIndex() {
        return selectedUpgradeIndex;
    }

}
