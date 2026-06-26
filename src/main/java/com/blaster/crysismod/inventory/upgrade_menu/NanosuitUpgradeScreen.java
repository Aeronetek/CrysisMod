package com.blaster.crysismod.inventory.upgrade_menu;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.config.CrysisModClientConfigs;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.NanosuitArmorUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.NanosuitUpgradeMenuSyncC2SPacket;
import com.blaster.crysismod.ui.*;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class NanosuitUpgradeScreen extends AbstractContainerScreen<NanosuitUpgradeMenu> {
    // ====================================================================
    // Enums
    // ====================================================================

    public enum UpgradePage {
        Suit,
        Armor,
        Hud,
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

    // ====================================================================
    // Constants
    // ====================================================================

    private static final Texture BACKGROUND_TEXTURE = new Texture(
         new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_menu_sprites.png"),
         256,
         384
    ).createSubImage(0, 128, 256, 256);

    // ====================================================================
    // Ui Elements
    // ====================================================================

    private final NanosuitUpgradeTileScroller[] scrollers = new NanosuitUpgradeTileScroller[4];

    private final AbstractWidget emptyWidget;
    private final NanosuitUpgradeButton unlockButton;
    private final NanosuitUpgradeButton disableButton;
    private final NanosuitUpgradeButton enableButton;

    private final NanosuitUpgradeButton closeButton;

    private final Button nextPageButton;
    private final Button previousPageButton;

    private NanosuitHudAdjuster[] hudAdjusters = null;

    ErrorDialog errorDialog = null;

    // ====================================================================
    // State
    // ====================================================================

    private UpgradePage page = UpgradePage.Suit;

    private int selectedScroller = -1;
    private int unlockButtonRenderableIndex = -1;
    private int unlockButtonChildrenIndex = -1;

    private UpgradeResult catalystUpgradeResult = UpgradeResult.Failure;
    private UpgradeResult screenUpgradeResult = UpgradeResult.Failure;

    // ====================================================================
    // Catalyst and Screen Flash
    // ====================================================================

    private Color catalystColor = Color.WHITE;
    private int catalystFlashTimer = 6, catalystFlashCount = 4;
    private int upgradeResultFlashAlpha = 0;
    private boolean shouldCatalystDisplayResultColor = false;
    private boolean flashingIn = false;

    // ====================================================================
    // Initialization
    // ====================================================================

    public NanosuitUpgradeScreen(NanosuitUpgradeMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);

        this.menu.setScreen(this);

        this.unlockButton = new NanosuitUpgradeButton(
            0, 0, 0, 0, Component.translatable("container.button.unlock_module"),
            (button) -> this.unlockUpgrade(button, false)
        );
        this.disableButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.disable_module"), this::disableUpgrade);
        this.enableButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.enable_module"), this::enableUpgrade);

        this.closeButton = new NanosuitUpgradeButton(0, 0, 0, 0, Component.translatable("container.button.close"), (button) -> this.onClose());

        this.nextPageButton = new BackgroundLessButton(0, 0, 0, 0, Component.literal(">"), (button)-> {
            this.nextPage();
        });
        this.previousPageButton = new BackgroundLessButton(0, 0, 0, 0, Component.literal("<"), (button)-> {
            this.previousPage();
        });

        this.addRenderableWidget(this.closeButton);
        this.addRenderableWidget(this.nextPageButton);
        this.addRenderableWidget(this.previousPageButton);

        Player player = this.getMenu().getPlayer();
        {
            ItemStack[] suit = NanosuitUtilities.GetFullSuit(player);

            this.scrollers[0] = new NanosuitUpgradeTileScroller(0, 0, 0, suit[0]);
            this.scrollers[1] = new NanosuitUpgradeTileScroller(0, 0, 0, suit[1]);
            this.scrollers[2] = new NanosuitUpgradeTileScroller(0, 0, 0, suit[2]);
            this.scrollers[3] = new NanosuitUpgradeTileScroller(0, 0, 0, suit[3]);

            this.addRenderableWidget(this.scrollers[0]);
            this.addRenderableWidget(this.scrollers[1]);
            this.addRenderableWidget(this.scrollers[2]);
            this.addRenderableWidget(this.scrollers[3]);

            this.generateUpgradeList();

        }

        this.unlockButtonRenderableIndex = super.renderables.size(); // save index of next element added
        this.unlockButtonChildrenIndex = super.children().size(); // save index of next element added
        {   // create blank widget
            this.emptyWidget = new AbstractWidget(0, 0, 0, 0, Component.empty()) {
                @Override protected void renderWidget(@NotNull GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {}
                @Override protected void updateWidgetNarration(@NotNull NarrationElementOutput pNarrationElementOutput) {}
            };
            // add blank widget
            this.addRenderableWidget(this.emptyWidget);
        }
    }

    @Override
    protected void init() {
        super.init();
        this.repositionElements();
    }

    @Override
    public void resize(@NotNull Minecraft pMinecraft, int pWidth, int pHeight) {
        this.width = pWidth;
        this.height = pHeight;
        this.init();
    }

    @Override
    protected void rebuildWidgets() {
        // In my setup we reposition widgets, not rebuild them...
        this.init();
    }

    // ====================================================================
    // Render
    // ====================================================================

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, delta);
        if (this.errorDialog != null && this.errorDialog.percentOpened <= 0.0f)
            this.closeErrorDialog();
        this.renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(@NotNull GuiGraphics graphics, int p_282681_, int p_283686_) {
        // We don't want random "Inventory" word floating in the middle of the screen
    }

    @SuppressWarnings("unused")
	@Override
    protected void renderBg(@NotNull GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        if (!NanosuitUtilities.HasANanosuitArmorSet(menu.getPlayer())) {
            Logger.getLogger("NanosuitUpgradeScreen").warning("player in NanosuitUpgradeScreen did not have a nanosuit");
            onClose();
            return;
        }

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);

        if (this.page != UpgradePage.Hud) {
            this.renderMostPages(guiGraphics);
        } else {
            this.renderHudPage(guiGraphics);
        }
    }

    private void renderMostPages(@NotNull GuiGraphics guiGraphics) {
        Graphics2D.draw(guiGraphics.pose(), BACKGROUND_TEXTURE, 0, 0, width, height);

        this.renderAvailableCatalysts(guiGraphics);

        renderPageName:
        {
            if (this.minecraft == null)
                break renderPageName;
            final int x = (int) (width * 0.05f);
            final int y = 5;

            guiGraphics.drawString(minecraft.font, this.page.toString() + " Upgrades", x, y, -857677600);
        }
        renderTitle:
        {
            if (getSelectedUpgrade() == null)
                break renderTitle;
            final int x = (int) (width * 0.085f);
            final int y = (int) (height * 0.1f);
            guiGraphics.drawString(this.font, getSelectedUpgrade().getName(), x, y, -857677600);
        }
        renderDescription:
        {
            if (getSelectedUpgrade() == null)
                break renderDescription;
            final int x = (int) (width * 0.095f);
            final int y = (int) (height * 0.155f);
            final int width = (int) (this.width * 0.2f);
            guiGraphics.drawWordWrap(this.font, getSelectedUpgrade().getDescription(), x, y, width, -857677600);
        }
        renderUpgradeResultFlash:
        {
            if (upgradeResultFlashAlpha == 0)
                break renderUpgradeResultFlash;

            Graphics2D.fillRect(guiGraphics, 0, 0, width, height, screenUpgradeResult.getColor(this.upgradeResultFlashAlpha));

        }
    }

    private void renderHudPage(@NotNull GuiGraphics guiGraphics) {
        guiGraphics.drawWordWrap(
            Minecraft.getInstance().font,
            FormattedText.of(Component.translatable("nanosuit.upgrade.hud_adjustment").toString()),
            0,
            0,
            this.width,
            ModColors.MENU_TEXT.getRGB()
        );
    }

    private void renderAvailableCatalysts(@NotNull GuiGraphics guiGraphics) {
        guiGraphics.pose().pushPose();
        {
            final int x = this.getGuiLeft();
            final int size = (int) (imageWidth * 0.2);
            final int y = (int) (this.getGuiTop() + size * 5.05f);
            guiGraphics.drawString(this.font, "Available Catalysts ", x, y, ModColors.MENU_TEXT.getRGB());
            guiGraphics.pose().scale(2.0f, 2.0f, 2.0f);
            final int catalystCountY = (this.getGuiTop() + size * 5) / 2;
            guiGraphics.drawString(this.font, "" + menu.getNanoCatalystItemCount(menu.getPlayer()), (x + font.width("Available Catalysts ")) / 2, catalystCountY, catalystColor.getRGB());
        }
        guiGraphics.pose().popPose();
    }

    // ====================================================================
    // Tick
    // ====================================================================

    @SuppressWarnings("unused")
    @Override
    protected void containerTick() {

        this.updateFlash();

        this.updateCatalystCountColor();

        for (NanosuitUpgradeTileScroller scroller : scrollers) {
            if (scroller != null) scroller.tick();
        }
    }

    private void updateCatalystCountColor() {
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

    private void updateFlash() {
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

    // ====================================================================
    // Ui
    // ====================================================================

    @SuppressWarnings("unused")
    public void unlockUpgrade(@Nullable Button button, boolean unlockConflictingUpgrades) {

        if (!this.hasSelectedScroller())
            return;

        NanosuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScrollerUnchecked().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), unlockConflictingUpgrades));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Unlock.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Unlock.ordinal());
        }

        this.makeUnlockButtonAppear();
    }
    private void enableUpgrade(Button button) {
        if (!this.hasSelectedScroller())
            return;

        NanosuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScrollerUnchecked().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), false));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Enable.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Enable.ordinal());
        }

        this.makeUnlockButtonAppear();

    }
    private void disableUpgrade(Button button) {
        if (!this.hasSelectedScroller())
            return;

        NanosuitUpgrade upgrade = this.getSelectedUpgrade();
        if (!(upgrade instanceof NanosuitArmorUpgrade))
            upgrade = null;

        Messages.sendToServer(NanosuitUpgradeMenuSyncC2SPacket.create(this.menu, this.getSelectedScrollerIndex(), this.getSelectedScrollerUnchecked().getSelectedUpgradeIndex(), (NanosuitArmorUpgrade) upgrade, this.getCurrentPage(), false));

        if (this.menu.clickMenuButton(this.menu.getPlayer(), NanosuitUpgradeMenu.ButtonActions.Disable.ordinal())) {
            if (this.minecraft != null && this.minecraft.gameMode != null)
                this.minecraft.gameMode.handleInventoryButtonClick((this.menu).containerId, NanosuitUpgradeMenu.ButtonActions.Disable.ordinal());
        }

        this.makeUnlockButtonAppear();

    }

    public void openErrorDialog(String message, NanosuitUpgradeButton... buttons) {
        if (this.minecraft == null || errorDialog != null)
            return;
        float screenWidth = this.minecraft.getWindow().getGuiScaledWidth();
        float screenHeight = this.minecraft.getWindow().getGuiScaledHeight();

        int width = (int) screenWidth;
        int height = (int) (screenHeight * 0.4f);
        int x = 0;
        int y = (int) ((screenHeight / 2) - (height / 2.f));
        this.errorDialog = new ErrorDialog(x, y, width, height, Component.literal(message), this, buttons); {
            super.renderables.add(this.errorDialog);
            @SuppressWarnings("unchecked")
            List<GuiEventListener> list = (List<GuiEventListener>) this.children();
            {
                list.add(0, this.errorDialog);
            }
            this.unlockButtonChildrenIndex++;
        }
    }
    public void closeErrorDialog() {
        if (this.errorDialog != null) {
            this.removeWidget(this.errorDialog);
            this.unlockButtonChildrenIndex--;
            this.errorDialog = null;
        }
    }

    @Override
    public void repositionElements() {
        ItemStack[] nanosuit = NanosuitUtilities.ForceGetFullSuit(menu.getPlayer());
        this.repositionUpgradeList(nanosuit);
        this.positionNextPrevButtons(nanosuit);

        int width = imageWidth / 2, height = width / 6;

        int unlockButtonX = this.getGuiLeft();
        int size = (int) (imageWidth * 0.2);
        int buttonY = Math.min(this.getGuiTop() + size * 5, this.getGuiTop() + this.imageHeight - height);

        this.repositionCloseButton(unlockButtonX, width, buttonY, height);
        this.repositionSelectedUpgradeButton(unlockButtonX, width, buttonY, height);

        if (this.hudAdjusters != null) {
            for (NanosuitHudAdjuster adjuster : this.hudAdjusters)
                adjuster.loadBounds();
        }
    }

    private void repositionCloseButton(int unlockButtonX, int width, int buttonY, int height) {
        this.closeButton.setX(unlockButtonX + imageWidth - width);
        this.closeButton.setY(buttonY);
        this.closeButton.setWidth(width);
        this.closeButton.setHeight(height);
    }

    private void repositionSelectedUpgradeButton(int unlockButtonX, int width, int buttonY, int height) {
        this.unlockButton.setX(unlockButtonX); this.unlockButton.setY(buttonY);
        this.unlockButton.setWidth(width); this.unlockButton.setHeight(height);
        this.disableButton.setX(unlockButtonX); this.disableButton.setY(buttonY);
        this.disableButton.setWidth(width); this.disableButton.setHeight(height);
        this.enableButton.setX(unlockButtonX); this.enableButton.setY(buttonY);
        this.enableButton.setWidth(width); this.enableButton.setHeight(height);
    }

    private void generateUpgradeList() {

        ItemStack[] nanosuit = NanosuitUtilities.GetFullSuit(menu.getPlayer());
        // the right side of all the upgrade lists

        if (this.page == UpgradePage.Hud) {
            this.generateHudManagementUi();
        } else {
            this.cleanUpHudManagementUi();;
        }

        switch (this.page) {
            case Suit -> this.generateSuitUpgradeList(nanosuit);
            case Armor -> this.generateArmorUpgradeList(nanosuit);
        }

    }

    @SuppressWarnings("unused")
    void positionNextPrevButtons(ItemStack[] nanosuit) {

        final int x = this.getGuiLeft();
        final int y = this.getGuiTop();
        final int size = this.getTileSize();

        final int armorCount = nanosuit.length - 1;
        int right = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, armorCount);

        this.positionNextButton(right, size, y);

        this.positionPreviousButton(x, size, y);

    }

    private void positionNextButton(int right, int size, int y) {
        final int nextButtonX = (int) (right + size * 1.5f);
        final int nextButtonY = (int) (y + imageHeight * 0.5) - size;
        final int height = size * 2;

        this.nextPageButton.setX(nextButtonX);
        this.nextPageButton.setY(nextButtonY);
        this.nextPageButton.setWidth(size);
        this.nextPageButton.setHeight(height);
    }

    private void positionPreviousButton(int x, int size, int y) {
        final int previousButtonX = (int) (x - size * 1.5f);
        final int previousButtonY = (int) (y + imageHeight * 0.5) - size;
        final int height = size * 2;

        this.previousPageButton.setX(previousButtonX);
        this.previousPageButton.setY(previousButtonY);
        this.previousPageButton.setWidth(size);
        this.previousPageButton.setHeight(height);
    }

    private int getTileSize() {
        return (int) (imageWidth * 0.15);
    }

    private void repositionUpgradeList(ItemStack[] nanosuit) {
        final int x = this.getGuiLeft();
        final int y = this.getGuiTop();
        final int size = this.getTileSize();

        for (int i = 0; i < nanosuit.length; i++) {
            final int xStep = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, i);
            this.scrollers[i].setPosAndTileSize(xStep, y, size);
        }
    }

    private void generateSuitUpgradeList(ItemStack[] nanosuit) {
        final int x = this.getGuiLeft();
        final int y = this.getGuiTop();
        final int size = this.getTileSize();

        for (int i = 0; i < nanosuit.length; i++) {
            NanosuitItem item = ((NanosuitItem) nanosuit[i].getItem());
            final int xStep = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, i);

            NanosuitUpgradeTileScroller scroller = this.scrollers[i];
            {
                scroller.visible = true;
                scroller.setPosition(xStep, y);
                scroller.setTileSize(size);
                scroller.clearUpgrades();
                scroller.scrollTo(0);

                for (int j = 0; j < item.getUpgrades().length; j++) {
                    scroller.addUpgrade(item.getUpgrades()[j]);
                }
            }
        }
    }

    @SuppressWarnings("deprecation")
    private void generateArmorUpgradeList(ItemStack[] nanosuit) {
        final int x = this.getGuiLeft();
        final int y = this.getGuiTop();
        final int size = this.getTileSize();

        for (int i = 0; i < nanosuit.length; i++) {
            ItemStack item = nanosuit[i];
            final int xStep = NanosuitUpgradeScreen.getTileScrollerXForIndex(x, size, i);

            NanosuitUpgradeTileScroller scroller = this.scrollers[i];
            {
                scroller.visible = true;
                scroller.setPosition(xStep, y);
                scroller.setTileSize(size);
                scroller.clearUpgrades();
                scroller.scrollTo(0);

                for (Map.Entry<ResourceKey<Enchantment>, Enchantment> upgrade : BuiltInRegistries.ENCHANTMENT.entrySet()) {
                    Enchantment value = upgrade.getValue();
                    if (value.canEnchant(item) && !value.isCurse()) {
                        scroller.addUpgrade(new NanosuitArmorUpgrade(value));
                    }
                }
            }
        }
    }

    private void generateHudManagementUi() {
        for (NanosuitUpgradeTileScroller element : this.scrollers) {
            element.visible = false;
        }

        if (this.hudAdjusters == null)
            this.hudAdjusters = new NanosuitHudAdjuster[1];

        if (this.hudAdjusters[0] == null)
            this.hudAdjusters[0] = new NanosuitHudAdjuster(
                Component.translatable("nanosuit.upgrade.energy_adjuster"),
                CrysisModClientConfigs.GetNanosuitEnergyXPercentCache(),
                CrysisModClientConfigs::SetNanosuitEnergyXPercentCache,
                CrysisModClientConfigs.GetNanosuitEnergyYPercentCache(),
                CrysisModClientConfigs::SetNanosuitEnergyYPercentCache,
                CrysisModClientConfigs.GetNanosuitEnergyWidthPercentCache(),
                CrysisModClientConfigs::SetNanosuitEnergyWidthPercentCache,
                CrysisModClientConfigs::CompleteNanosuitEnergyModification
            );

        for (NanosuitHudAdjuster adjuster : this.hudAdjusters)
            this.addRenderableWidget(adjuster);
    }

    private void cleanUpHudManagementUi() {
        if (this.hudAdjusters == null)
            return;

        for (NanosuitHudAdjuster adjuster : this.hudAdjusters)
            this.removeWidget(adjuster);
    }

        // ====================================================================
    // Screen Flash
    // ====================================================================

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

    // ====================================================================
    // Events
    // ====================================================================

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    public boolean mouseDragged(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {

        if (this.page == UpgradePage.Hud) {
            return this.dragHud(pMouseX, pMouseY, pButton, pDragX, pDragY);
        }

        return super.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
    }

    private boolean dragHud(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {
        if (this.hudAdjusters == null)
            return false;

        for (NanosuitHudAdjuster adjuster : this.hudAdjusters)
            if (adjuster.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY))
                return true;

        return false;
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (this.errorDialog != null)
            return super.mouseReleased(x, y, button);

        NanosuitUpgradeTileScroller first = scrollers[0];

        if (x < first.getX() || y < first.getY())
            return super.mouseReleased(x, y, button);

        NanosuitUpgradeTileScroller last = scrollers[scrollers.length - 1];

        if (x > last.getX() + last.getWidth() || y > last.getY() + last.getHeight())
            return super.mouseReleased(x, y, button);

        if (this.selectedScroller != -1)
            this.scrollers[this.selectedScroller].clearSelection();

        this.selectedScroller = -1;
        {
            this.makeUnlockButtonDisappear();
        }

        for (int i = 0; i < scrollers.length; i++) {
            if (scrollers[i].contains(x, y)) {
                this.selectedScroller = i;
                {
                    if (this.scrollers[this.selectedScroller].mouseSelect(x, y, button)) {
                        this.makeUnlockButtonAppear();
                    }
                }
                break;
            }
        }
        return super.mouseReleased(x, y, button);
    }

    private void makeUnlockButtonDisappear() {
        super.renderables.set(this.unlockButtonRenderableIndex, this.emptyWidget);
        @SuppressWarnings("unchecked") List<GuiEventListener> children = ((List<GuiEventListener>) super.children());
        {
            children.set(this.unlockButtonChildrenIndex, this.emptyWidget);
        }
    }

    private void makeUnlockButtonAppear() {
        if (this.getSelectedUpgrade() != null) { // <- this verifies this -> \/
            NanosuitUpgradeTileScroller scroller = this.getSelectedScrollerUnchecked();
            ItemStack nanosuitPiece = scroller.getNanosuitItemStack();
            NanosuitItem item = (NanosuitItem) nanosuitPiece.getItem();

            @SuppressWarnings("unchecked") List<GuiEventListener> children = (List<GuiEventListener>) super.children();

            if (page == UpgradePage.Suit) {

                if (!item.isSuitUpgradeUnlocked(nanosuitPiece, scroller.getSelectedUpgradeIndex())) {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.unlockButton);
                    children.set(this.unlockButtonChildrenIndex, this.unlockButton);
                } else if (!item.isUpgradeEnabled(nanosuitPiece, scroller.getSelectedUpgradeIndex())) {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.enableButton);
                    children.set(this.unlockButtonChildrenIndex, this.enableButton);
                } else {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.disableButton);
                    children.set(this.unlockButtonChildrenIndex, this.disableButton);
                }

            } else {

                NanosuitArmorUpgrade upgrade = (NanosuitArmorUpgrade) scroller.getSelectedUpgrade();

                if (!upgrade.isUnlocked(nanosuitPiece)) {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.unlockButton);
                    children.set(this.unlockButtonChildrenIndex, this.unlockButton);
                } else if (!upgrade.isEnabled(nanosuitPiece)) {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.enableButton);
                    children.set(this.unlockButtonChildrenIndex, this.enableButton);
                } else {
                    super.renderables.set(this.unlockButtonRenderableIndex, this.disableButton);
                    children.set(this.unlockButtonChildrenIndex, this.disableButton);
                }

            }
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int modifiers, int i) {
        InputConstants.Key mouseKey = InputConstants.getKey(keyCode, modifiers);

        if (this.errorDialog != null && this.errorDialog.checkKeyForResponse(keyCode))
            return true;

        if (KeyBinding.UPGRADE.isActiveAndMatches(mouseKey)) {
            this.onClose();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_TAB) {
            this.cyclePage();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_LEFT) {
            int select = 0;
            if (this.hasSelectedScroller()) {
                select = this.scrollers[this.selectedScroller].getSelectedUpgradeIndex();
                this.scrollers[this.selectedScroller].clearSelection();
                this.selectedScroller--;
                if (this.selectedScroller < 0) {
                    this.selectedScroller = this.scrollers.length - 1;
                }
            } else {
                this.selectedScroller = this.scrollers.length - 1;
            }

            this.scrollers[this.selectedScroller].select(select);
            this.makeUnlockButtonAppear();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_RIGHT) {
            int select = 0;
            if (this.hasSelectedScroller()) {
                NanosuitUpgradeTileScroller scroller = this.getSelectedScrollerUnchecked();
                select = scroller.getSelectedUpgradeIndex();
                scroller.clearSelection();
                this.selectedScroller++;
                if (this.selectedScroller >= this.scrollers.length) {
                    this.selectedScroller = 0;
                }
            } else {
                this.selectedScroller = this.scrollers.length - 1;
            }

            this.scrollers[this.selectedScroller].select(select);
            this.makeUnlockButtonAppear();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_UP) {
            if (this.hasSelectedScroller()) {
                this.getSelectedScrollerUnchecked().keyNavigateUp();
            } else {
                this.selectedScroller = 0;
                this.getSelectedScrollerUnchecked().select(0);
            }
            this.makeUnlockButtonAppear();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_DOWN) {
            if (this.hasSelectedScroller()) {
                this.getSelectedScrollerUnchecked().keyNavigateDown();
            } else {
                this.selectedScroller = 0;
                this.getSelectedScrollerUnchecked().select(0);
            }
            this.makeUnlockButtonAppear();
            return true;
        } else if (keyCode == GLFW.GLFW_KEY_SPACE || keyCode == GLFW.GLFW_KEY_ENTER) {
            if (this.hasSelectedScroller()) {
                ((NanosuitUpgradeButton) super.renderables.get(this.unlockButtonRenderableIndex)).onPress();
            } else {
                this.selectedScroller = 0;
                this.getSelectedScrollerUnchecked().select(0);
            }
            this.makeUnlockButtonAppear();
            return true;
        }
        return super.keyPressed(keyCode, modifiers, i);
    }
    private void previousPage() {
        if (this.page.ordinal() == 0)
            return;

        if (this.page.ordinal() == 1)
            this.getPreviousPageButton().active = false;
        else if (this.page.ordinal() == UpgradePage.values().length - 1)
            this.getNextPageButton().active = true;

        this.page = switch (this.page) {
            case Suit -> this.page;
            case Armor -> UpgradePage.Suit;
            case Hud -> UpgradePage.Armor;
        };

        this.generateUpgradeList();
    }

    private void cyclePage() {
        this.page = switch (this.page) {
            case Suit -> UpgradePage.Armor;
            case Armor -> UpgradePage.Hud;
            case Hud -> UpgradePage.Suit;
        };

        this.generateUpgradeList();
    }

    private void nextPage() {
        if (this.page.ordinal() == UpgradePage.values().length - 1)
            return;

        if (this.page.ordinal() == 0)
            this.getPreviousPageButton().active = true;
        else if (this.page.ordinal() == UpgradePage.values().length - 2)
            this.getNextPageButton().active = false;

        this.page = switch (this.page) {
            case Suit -> UpgradePage.Armor;
            case Armor -> UpgradePage.Hud;
            case Hud -> this.page;
        };

        this.generateUpgradeList();
    }
    // ====================================================================
    // Getters And Setters
    // ====================================================================

    public int getSelectedScrollerIndex() {
        for (int i = 0; i < scrollers.length; i++) {
            NanosuitUpgradeTileScroller scroller = scrollers[i];
            if (scroller.getSelectedUpgrade() != null) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasSelectedScroller() {
        return this.selectedScroller >= 0 && this.selectedScroller < this.scrollers.length;
    }

    public NanosuitUpgradeTileScroller getSelectedScrollerUnchecked() {
        return this.scrollers[this.selectedScroller];
    }

    public NanosuitUpgrade getSelectedUpgrade() {
        if (this.hasSelectedScroller())
            return this.getSelectedScrollerUnchecked().getSelectedUpgrade();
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
