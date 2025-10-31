package com.blaster.crysismod.client.render.block;

import com.blaster.crysismod.block.entity.ModContainerBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraftforge.items.ItemStackHandler;

public class RenderObjectsOnOneRowContainer implements BlockEntityRenderer<ModContainerBlockEntity> {

    public RenderObjectsOnOneRowContainer(BlockEntityRendererProvider.Context context) {

    }

    @Override
    public void render(ModContainerBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        if (blockEntity.rendersObjects) {
            ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
            ItemStackHandler itemStackHandler = blockEntity.itemStackHandler;
            if (itemStackHandler != null) {
                for (int i = 0; i < itemStackHandler.getSlots(); i++) {
                    poseStack.pushPose();

                    ItemStack stack = itemStackHandler.getStackInSlot(i);

                    float x = switch (i) {
                        case 0, 1, 2 -> 0.25f;
                        case 3, 4, 5 -> 0.5f;
                        case 6, 7, 8 -> 0.75f;
                        default -> i % 3f + 0.01f / i;
                    };

                    float z = switch (i) {
                        case 0, 3, 6 -> 0.25f;
                        case 1, 4, 7 -> 0.5f;
                        case 2, 5, 8 -> 0.75f;
                        default -> i % 3f + 0.01f / i;
                    };

                    float y = 1.1f;

                    float size = 0.25f;

                    poseStack.translate(x, y, z);
                    poseStack.scale(size, size, size);
                    poseStack.mulPose(Axis.XP.rotationDegrees(90));

                    if (blockEntity.getLevel() != null)
                        itemRenderer.renderStatic(stack, ItemDisplayContext.GUI, getLightLevel(blockEntity.getLevel(), blockEntity.getBlockPos()), OverlayTexture.NO_OVERLAY, poseStack, bufferSource, blockEntity.getLevel(), 1);

                    poseStack.popPose();
                }
            }
        }
    }

    private int getLightLevel(Level level, BlockPos pos) {
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        return LightTexture.pack(bLight, sLight);
    }
}