package com.blaster.crysismod.inventory.upgrade_menu;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.NanosuitUpgradeMenuSyncC2SPacket;
import com.blaster.crysismod.ui.BackgroundLessButton;
import com.blaster.crysismod.ui.ErrorDialog;
import com.blaster.crysismod.ui.NanosuitUpgradeButton;
import com.blaster.crysismod.ui.NanosuitUpgradeTileScroller;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.Map;
import java.util.List;
import java.util.logging.Logger;

public class NanosuitUpgradeScreen extends AbstractContainerScreen<NanosuitUpgradeMenu> {

    public enum UpgradePage {
        Suit,
        Armor
    }
    public enum UpgradeResult {
        Success(new Color(59,159,9)),

        Disable(new Color(237,253,1)),

        Failure(new Color(152,0,0,255));

        private final Color[] colors;

        UpgradeResult(Color color){
            this.colors = new Color[256];

            for (int i = 0; i < 256; i++) {
                this.colors[i] = new Color(color.getRed(), color.getGreen(), color.getBlue(), i);
            }
        }

        public Color getColor(int alpha){
            return this.colors[alpha];
        }
    }

    private static final Texture BACKGROUND_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_menu_sprites.png"), 256, 384).createSubImage(0, 128, 256, 256);

    private final NanosuitUpgradeButton unlockButton;
    private final NanosuitUpgradeButton disableButton;
    private final NanosuitUpgradeButton enableButton;
    private final NanosuitUpgradeButton closeButton;

    private final Button nextPageButton;
    private final Button previousPageButton;

    private UpgradePage page = UpgradePage.Suit;
    private final Rectangle oldScreenBounds = new Rectangle(0, 0, 0, 0);

    private UpgradeResult catalystUpgradeResult = UpgradeResult.Failure;
    private UpgradeResult screenUpgradeResult = UpgradeResult.Failure;
    // catalystCountFlash variables
    private Color catalystColor = Color.WHITE;
    private int catalystFlashTimer = 6, catalystFlashCount = 4;
    private int upgradeResultFlashAlpha = 0;
    private boolean shouldCatalystDisplayResultColor = false;
    private boolean flashingIn = false;
    private boolean reloadUpgrades = true;
    private final NanosuitUpgradeTileScroller[] scrollers = new NanosuitUpgradeTileScroller[4];

    ErrorDialog errorDialog = null;

    public NanosuitUpgradeScreen(NanosuitUpgradeMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);

        this.menu.setScreen(this);

        this.unlockButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.unlock_module"), (button) -> { this.unlockUpgrade(button, false); });
        this.disableButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.disable_module"), this::disableUpgrade);
        this.enableButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.enable_module"), this::enableUpgrade);

        this.closeButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.close"), (button) -> this.onClose());

        this.nextPageButton = new BackgroundLessButton(0, 0, 0, 0, Component.literal(">"), (button)-> {
            button.active = false;
            this.getPreviousPageButton().active = true;
            this.reloadUpgrades = true;

            this.page = UpgradePage.Armor;
        });
        this.previousPageButton = new BackgroundLessButton(0, 0, 0, 0, Component.literal("<"), (button)-> {
            button.active = false;
            this.getNextPageButton().active = true;
            this.reloadUpgrades = true;

            this.page = UpgradePage.Suit;
        });
    }

    @Override
    protected void init() {
        super.init();
    }

    /*******************************************************************************************************************
     ************ Render ***********************************************************************************************
     ********************************************************************************************************************/

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, delta);
        if (this.errorDialog != null && this.errorDialog.percentOpened <= 0.0f)
            this.closeErrorDialog();
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int p_282681_, int p_283686_) {
        // We don't want random "Inventory" word floating in the middle of the screen
    }

    @SuppressWarnings("unused")
	@Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        if (!NanosuitUtilities.hasANanosuitArmorSet(menu.getPlayer())) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            onClose();
            return;
        }

        if (this.oldScreenBounds.x != this.getGuiLeft() || this.oldScreenBounds.y != this.getGuiTop()
        || this.oldScreenBounds.width != this.imageWidth || this.oldScreenBounds.height != this.imageHeight) {
            this.reloadWidgets();
        }

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        Graphics2D.draw(guiGraphics.pose(), BACKGROUND_TEXTURE, 0, 0, width, height);
        renderAvailableCatalysts: {
            guiGraphics.pose().pushPose();
                final int x = this.getGuiLeft();
                final int size = (int) (imageWidth * 0.2);
                final int y = (int) (this.getGuiTop() + size * 5.05f);
                guiGraphics.drawString(this.font, "Available Catalysts ", x, y, ModColors.MenuText.getRGB());
                guiGraphics.pose().scale(2.0f, 2.0f, 2.0f);
                final int catalystCountY = (this.getGuiTop() + size * 5) / 2;
                guiGraphics.drawString(this.font, "" + menu.getNanoCatalystItemCount(menu.getPlayer()), (x + font.width("Available Catalysts ")) / 2, catalystCountY, catalystColor.getRGB());
            guiGraphics.pose().popPose();
        }
        renderPageName: {
            final int x = (int) (width * 0.05f);
            final int y = 5;
            if (this.minecraft != null)
                guiGraphics.drawString(minecraft.font, this.page.toString() + " Upgrades", x, y, -857677600);
        }
        renderTitle: {
            if (getSelectedUpgrade() == null)
                break renderTitle;
            final int x = (int) (width * 0.085f);
            final int y = (int) (height * 0.1f);
            guiGraphics.drawString(this.font, getSelectedUpgrade().getName(), x, y, -857677600);
        }
        renderDescription: {
            if (getSelectedUpgrade() == null)
                break renderDescription;
            final int x = (int) (width * 0.095f);
            final int y = (int) (height * 0.155f);
            final int width = (int) (this.width * 0.2f);
            guiGraphics.drawWordWrap(this.font, getSelectedUpgrade().getDescription(), x, y, width, -857677600);
        }
        renderUpgradeResultFlash: {
            if (upgradeResultFlashAlpha == 0)
                break renderUpgradeResultFlash;

            Graphics2D.fillRect(guiGraphics, 0, 0, width, height, screenUpgradeResult.getColor(this.upgradeResultFlashAlpha));

        }
    }

    /*******************************************************************************************************************
     ************ Tick *************************************************************************************************
     ********************************************************************************************************************/

    @SuppressWarnings("unused")
    @Override
    protected void containerTick() {
        updateFlash: {
            // Result flash variables
            int maxFlashAlpha = 128;
            int flashSpeed = (maxFlashAlpha / 20) * 2;
            if (flashingIn) {
                upgradeResultFlashAlpha += flashSpeed;
                if (upgradeResultFlashAlpha >= maxFlashAlpha) {
                    flashingIn = false;
                }
            } else {
                upgradeResultFlashAlpha -= flashSpeed;
            }
            upgradeResultFlashAlpha = Mth.clamp(upgradeResultFlashAlpha, 0, maxFlashAlpha);
        }
        updateCatalystCountColor: {
            catalystColor = Color.WHITE;
            if (catalystFlashTimer == 5) {
                shouldCatalystDisplayResultColor = !shouldCatalystDisplayResultColor;
                if (shouldCatalystDisplayResultColor)
                    catalystFlashCount++;
                catalystFlashTimer = 0;
            }
            if (shouldCatalystDisplayResultColor) {
                catalystColor = catalystUpgradeResult.getColor(255);
            }
            if (catalystFlashTimer != 6)
                catalystFlashTimer++;
            if (catalystFlashTimer == 5 && catalystFlashCount == 4) {
                shouldCatalystDisplayResultColor = false;
                catalystFlashTimer = 6;
            }
        }

        for (NanosuitUpgradeTileScroller scroller : scrollers) {
            if (scroller != null) scroller.tick();
        }
    }


    /*******************************************************************************************************************
     ************ Screen Flash *****************************************************************************************
     ********************************************************************************************************************/

    public void setScreenFlash(UpgradeResult result){
        this.screenUpgradeResult = result;
        flashingIn = true;
        upgradeResultFlashAlpha++;
    }

    public void setCatalystCountFlashing(UpgradeResult result) {
        this.catalystUpgradeResult = result;
        catalystFlashTimer = 5;
        catalystFlashCount = 0;
    }

    /*******************************************************************************************************************
     ************ Load Ui **********************************************************************************************
     ********************************************************************************************************************/

    public void unlockUpgrade(@Nullable Button button, boolean unlockConflictingUpgrades) {

        NanoSuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScroller().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), unlockConflictingUpgrades));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Unlock.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Unlock.ordinal());
        }
    }
    private void enableUpgrade(Button button) {
        NanoSuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScroller().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), false));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Enable.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Enable.ordinal());
        }

    }
    private void disableUpgrade(Button button) {
        NanoSuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScroller().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), false));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Disable.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Disable.ordinal());
        }

    }


    public void openErrorDialog(String message, NanosuitUpgradeButton... buttons) {
        if (this.minecraft == null || errorDialog != null)
            return;
        float screenWidth = this.minecraft.getWindow().getGuiScaledWidth();
        float screenHeight = this.minecraft.getWindow().getGuiScaledHeight();

        int width = (int) screenWidth;
        int height = (int) (screenHeight * 0.4f);
        int x = 0;
        int y = (int) ((screenHeight / 2) - (height / 2));
        this.errorDialog = new ErrorDialog(x, y, width, height, Component.literal(message), this, buttons); {
            this.renderables.add(this.errorDialog);
            List<GuiEventListener> list = (List<GuiEventListener>) this.children();
            list.add(0, this.errorDialog);
        }
    }
    public void closeErrorDialog() {
        this.removeWidget(this.errorDialog);
        this.errorDialog = null;
    }

    private void reloadWidgets() {

        this.reloadUpgradeList();

        addUpgradeMenuButtons: {

            int width = imageWidth / 2, height = width / 6;

            int unlockButtonX = this.getGuiLeft();
            int size = (int) (imageWidth * 0.2);
            int buttonY = Math.min(this.getGuiTop() + size * 5, this.getGuiTop() + this.imageHeight - height);

            this.unlockButton.setX(unlockButtonX); this.unlockButton.setY(buttonY);
            this.unlockButton.setWidth(width); this.unlockButton.setHeight(height);
            this.disableButton.setX(unlockButtonX); this.disableButton.setY(buttonY);
            this.disableButton.setWidth(width); this.disableButton.setHeight(height);
            this.enableButton.setX(unlockButtonX); this.enableButton.setY(buttonY);
            this.enableButton.setWidth(width); this.enableButton.setHeight(height);

            this.closeButton.setX(unlockButtonX + imageWidth - width);
            this.closeButton.setY(buttonY);
            this.closeButton.setWidth(width);
            this.closeButton.setHeight(height);

            this.removeWidget(this.unlockButton);
            this.removeWidget(this.disableButton);
            this.removeWidget(this.enableButton);
            this.removeWidget(this.closeButton);
            this.removeWidget(this.nextPageButton);
            this.removeWidget(this.previousPageButton);

            if (getSelectedUpgrade() != null) {
                ItemStack nanosuitPiece = getSelectedScroller().getNanosuitItemStack();
                NanosuitItem item = (NanosuitItem) nanosuitPiece.getItem();

                if (page == UpgradePage.Suit) {

                    if (!item.isSuitUpgradeUnlocked(nanosuitPiece, getSelectedScroller().getSelectedUpgradeIndex()))
                        this.addRenderableWidget(this.unlockButton);
                    else if (!item.isUpgradeEnabled(nanosuitPiece, getSelectedScroller().getSelectedUpgradeIndex()))
                        this.addRenderableWidget(this.enableButton);
                    else
                        this.addRenderableWidget(this.disableButton);

                } else {

                    NanosuitArmorUpgrade upgrade = (NanosuitArmorUpgrade) getSelectedScroller().getSelectedUpgrade();

                    if (!upgrade.isUnlocked(nanosuitPiece))
                        this.addRenderableWidget(this.unlockButton);
                    else if (!upgrade.isEnabled(nanosuitPiece))
                        this.addRenderableWidget(this.enableButton);
                    else
                        this.addRenderableWidget(this.disableButton);

                }
            }

            this.addRenderableWidget(this.nextPageButton);
            this.addRenderableWidget(this.previousPageButton);

            addRenderableWidget(closeButton);
        }
    }

    private void reloadUpgradeList() {

        if (!reloadUpgrades)
            return;

        ItemStack[] nanosuit = NanosuitUtilities.getFullSuit(menu.getPlayer());

        final int x = this.getGuiLeft();
        final int y = this.getGuiTop();
        final int size = (int) (imageWidth * 0.15);
        // the right side of all the upgrade lists

        switch (this.page) {
            case Suit -> this.loadSuitUpgradeList(x, y, size, nanosuit);
            case Armor -> this.loadArmorUpgradeList(x, y, size, nanosuit);
        }

        final int armorCount = nanosuit.length - 1;
        int right = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, armorCount);

        PageSwapButtons: {
            Next: {
                final int nextButtonX = (int) (right + size * 1.5f);
                final int nextButtonY = (int) (y + imageHeight * 0.5) - size;
                final int height = size * 2;

                this.nextPageButton.setX(nextButtonX);
                this.nextPageButton.setY(nextButtonY);
                this.nextPageButton.setWidth(size);
                this.nextPageButton.setHeight(height);
            }
            Previous: {
                final int previousButtonX = (int) (x - size * 1.5f);
                final int previousButtonY = (int) (y + imageHeight * 0.5) - size;
                final int height = size * 2;

                this.previousPageButton.setX(previousButtonX);
                this.previousPageButton.setY(previousButtonY);
                this.previousPageButton.setWidth(size);
                this.previousPageButton.setHeight(height);
            }
        }

        this.reloadUpgrades = false;
    }

    private void loadSuitUpgradeList(int x, int y, int size, ItemStack[] nanosuit) {
        for (int i = 0; i < nanosuit.length; i++) {
            this.removeWidget(this.scrollers[i]);
            NanosuitItem item = ((NanosuitItem) nanosuit[i].getItem());
            final int xStep = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, i);
            this.scrollers[i] = new NanosuitUpgradeTileScroller(xStep, y, size, nanosuit[i]);
            for (int j = 0; j < item.getUpgrades().length; j++) {
                this.scrollers[i].addUpgrade(item.getUpgrades()[j]);
            }
            this.addRenderableWidget(this.scrollers[i]);
        }
    }

    private void loadArmorUpgradeList(int x, int y, int size, ItemStack[] nanosuit) {
        for (int i = 0; i < nanosuit.length; i++) {
            this.removeWidget(this.scrollers[i]);

            ItemStack item = nanosuit[i];
            final int xStep = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, i);
            this.scrollers[i] = new NanosuitUpgradeTileScroller(xStep, y, size, item);

            for (Map.Entry<ResourceKey<Enchantment>, Enchantment> upgrade : BuiltInRegistries.ENCHANTMENT.entrySet()) {
                Enchantment value = upgrade.getValue();
                if (value.canEnchant(item) && !value.isCurse()) {
                    this.scrollers[i].addUpgrade(new NanosuitArmorUpgrade(value));
                }
            }

            this.addRenderableWidget(this.scrollers[i]);
        }
    }

    /*******************************************************************************************************************
     ************ Events ***********************************************************************************************
     ********************************************************************************************************************/

    @Override
    public void onClose() {
        this.reloadUpgrades = true;
        super.onClose();
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (this.errorDialog != null)
            return super.mouseReleased(x, y, button);

        for (int i = 0; i < scrollers.length; i++) {
            if (
                scrollers[(i + 1) % scrollers.length].contains(x, y) ||
                scrollers[(i + 2) % scrollers.length].contains(x, y) ||
                scrollers[(i + 3) % scrollers.length].contains(x, y)
            ) scrollers[i].clearSelection();
        }
        return super.mouseReleased(x, y, button);
    }

    @Override
    public void resize(Minecraft minecraft, int width, int height) {
        this.reloadUpgrades = true;
        super.resize(minecraft, width, height);
    }

    @Override
    public boolean keyPressed(int keyCode, int modifiers, int i) {
        InputConstants.Key mouseKey = InputConstants.getKey(keyCode, modifiers);
        if (super.keyPressed(keyCode, modifiers, i)) {
            return true;
        } else if (KeyBinding.UPGRADE.isActiveAndMatches(mouseKey)) {
            this.onClose();
            return true;
        }
        return false;
    }

    /*******************************************************************************************************************
    ************ Getters And Setters ***********************************************************************************
    ********************************************************************************************************************/


    public int getSelectedScrollerIndex() {
        for (int i = 0; i < scrollers.length; i++) {
            NanosuitUpgradeTileScroller scroller = scrollers[i];
            if (scroller.getSelectedUpgrade() != null) {
                return i;
            }
        }
        return -1;
    }

    public NanosuitUpgradeTileScroller getSelectedScroller() {
        for (NanosuitUpgradeTileScroller scroller : scrollers) {
            if (scroller.getSelectedUpgrade() != null) {
                return scroller;
            }
        }
        return null;
    }

    public NanoSuitUpgrade getSelectedUpgrade() {
        for (NanosuitUpgradeTileScroller scroller : scrollers) {
            if (scroller.getSelectedUpgrade() != null) {
                return scroller.getSelectedUpgrade();
            }
        }
        return null;
    }

    public UpgradePage getCurrentPage() {
        return this.page;
    }

    private static int getTileScrollerXForIndex(int startingX, int tileSize, int index) {
        return (int) (startingX + (tileSize * index) + (tileSize * 0.2f * index) + tileSize);
    }

    private Button getNextPageButton() {
        return nextPageButton;
    }
    private Button getPreviousPageButton() {
        return previousPageButton;
    }

}
