package com.blaster.crysismod.inventory.intel_computer;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.custom.IntelComputerBlock;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.SetDownloadingC2SPacket;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.gui.widget.ExtendedButton;

import java.util.Objects;

public class IntelComputerScreen extends AbstractContainerScreen<IntelComputerMenu> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(CrysisMod.MODID,"textures/gui/container/intel_computer.png");

    ExtendedButton button;

    public IntelComputerScreen(IntelComputerMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    protected void init() {
        super.init();
        button = addRenderableWidget(new ExtendedButton((IntelComputerMenu.slotX+this.leftPos)-(50-8), IntelComputerMenu.slotY+this.topPos+47, 100, 15, Component.literal("DOWNLOAD"), button -> {
            BlockPos pos = menu.blockEntity.getBlockPos();
            Level level = menu.blockEntity.getLevel();
            BlockState state = Objects.requireNonNull(level).getBlockState(pos);
            Block block = state.getBlock();
            if (block instanceof IntelComputerBlock){
                Messages.sendToServer(new SetDownloadingC2SPacket(pos, true));
            }
        }));
    }

    @Override
    protected void renderBg(GuiGraphics poseStack, float partialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        poseStack.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);

        renderProgressBar(poseStack, x, y);
    }

    private void renderProgressBar(GuiGraphics graphics, int x, int y) {
        if(menu.isDownloading()) {
        	int progress = (int) menu.getProgress();
            graphics.blit(TEXTURE, x + 78 ,y + 28+(24 - progress), 176, 24-progress, 24, 24);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, delta);
        renderTooltip(graphics, mouseX, mouseY);
    }
}
