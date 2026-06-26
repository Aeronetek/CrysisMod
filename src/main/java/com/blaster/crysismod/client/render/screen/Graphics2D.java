package com.blaster.crysismod.client.render.screen;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.mojang.math.Axis;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.awt.*;

public class Graphics2D {

    /// ***************************************************** IMAGES *****************************************************
    public static void draw(PoseStack poseStack, Texture texture, float x, float y, float width, float height){
        vanillaBlit(poseStack, texture.getTextureLocation(), x, x+width, y, y+height, 0, texture.getCutoutWidth(), texture.getCutoutHeight(), texture.getU(), texture.getV(), texture.getWidth(), texture.getHeight());
    }
    public static void draw(PoseStack poseStack, Texture texture, float x, float y, float width, float height, Color color){
        vanillaBlit(poseStack, texture.getTextureLocation(), x, x+width, y, y+height, 0, texture.getCutoutWidth(), texture.getCutoutHeight(), texture.getU(), texture.getV(), texture.getWidth(), texture.getHeight(), color);
    }
    public static void draw(PoseStack poseStack, OpenGLTexture texture, float x, float y, float width, float height){
        vanillaBlit(poseStack, texture.getId(), x, x+width, y, y+height, 0, texture.getCutoutWidth(), texture.getCutoutHeight(), texture.getU(), texture.getV(), texture.getWidth(), texture.getHeight());
    }
    public static void draw(PoseStack poseStack, OpenGLTexture texture, float x, float y, float width, float height, Color color){
        vanillaBlit(poseStack, texture.getId(), x, x+width, y, y+height, 0, texture.getCutoutWidth(), texture.getCutoutHeight(), texture.getU(), texture.getV(), texture.getWidth(), texture.getHeight(), color);
    }
    public static void draw(PoseStack poseStack, Texture texture, float x, float y, float width, float height, Color topLeft, Color topRight, Color bottomLeft, Color bottomRight){
        vanillaBlit(poseStack, texture.getTextureLocation(), x, x+width, y, y+height, 0, texture.getCutoutWidth(), texture.getCutoutHeight(), texture.getU(), texture.getV(), texture.getWidth(), texture.getHeight(), topLeft, topRight, bottomLeft, bottomRight);
    }
    public static void draw(PoseStack poseStack, Texture texture, Rectangle bounds){
        draw(poseStack, texture, bounds.x, bounds.y, bounds.width, bounds.height);
    }
    public static void draw(PoseStack poseStack, Texture texture, Rectangle bounds, Color color){
        draw(poseStack, texture, bounds.x, bounds.y, bounds.width, bounds.height, color);
    }
    public static void draw(PoseStack poseStack, OpenGLTexture texture, Rectangle bounds){
        draw(poseStack, texture, bounds.x, bounds.y, bounds.width, bounds.height);
    }
    public static void draw(PoseStack poseStack, OpenGLTexture texture, Rectangle bounds, Color color){
        draw(poseStack, texture, bounds.x, bounds.y, bounds.width, bounds.height, color);
    }
    public static void drawRotated(PoseStack poseStack, Texture texture, float x, float y, float width, float height, float degrees, float pivotPofloatX, float pivotPofloatY) {
        poseStack.rotateAround(Axis.ZP.rotationDegrees(degrees), pivotPofloatX, pivotPofloatY, 0);
        draw(poseStack, texture, x, y, width, height);
        poseStack.rotateAround(Axis.ZP.rotationDegrees(-degrees), pivotPofloatX, pivotPofloatY, 0);
    }
    public static void drawRotated(PoseStack poseStack, Texture texture, float x, float y, float width, float height, float degrees, float pivotPofloatX, float pivotPofloatY, Color color) {
        poseStack.rotateAround(Axis.ZP.rotationDegrees(degrees), pivotPofloatX, pivotPofloatY, 0);
        draw(poseStack, texture, x, y, width, height, color);
        poseStack.rotateAround(Axis.ZP.rotationDegrees(-degrees), pivotPofloatX, pivotPofloatY, 0);
    }
    /// ****************** VANILLA COPIES BECAUSE THEY WERE PRIVATE ************************************************************

    // copied from GuiGraphics to fix a bug
    public static void vanillaBlit(PoseStack poseStack, ResourceLocation location, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight, Color color) {
        int argb = color.getRGB();
        vanillaInnerBlit(poseStack, location, left, right, top, bottom, depth, (u) / fileWidth, (u + uWidth) / fileWidth, (v) / fileHeight, (v + vHeight) / fileHeight, argb, argb, argb, argb);
    }
    // copied from GuiGraphics to fix a bug
    public static void vanillaBlit(PoseStack poseStack, int textureId, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight, Color color) {
        int argb = color.getRGB();
        vanillaInnerBlit(poseStack, textureId, left, right, top, bottom, depth, (u) / fileWidth, (u + uWidth) / fileWidth, (v) / fileHeight, (v + vHeight) / fileHeight, argb, argb, argb, argb);
    }
    // copied from GuiGraphics to fix a bug
    public static void vanillaBlit(PoseStack poseStack, ResourceLocation location, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight, Color topLeft, Color topRight, Color bottomLeft, Color bottomRight) {
        vanillaInnerBlit(poseStack, location, left, right, top, bottom, depth, (u) / fileWidth, (u + uWidth) / fileWidth, (v) / fileHeight, (v + vHeight) / fileHeight, topLeft.getRGB(), topRight.getRGB(), bottomLeft.getRGB(), bottomRight.getRGB());
    }
    // copied from GuiGraphics to fix a bug
    public static void vanillaBlit(PoseStack poseStack, int textureId, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight, Color topLeft, Color topRight, Color bottomLeft, Color bottomRight) {
        vanillaInnerBlit(poseStack, textureId, left, right, top, bottom, depth, (u) / fileWidth, (u + uWidth) / fileWidth, (v) / fileHeight, (v + vHeight) / fileHeight, topLeft.getRGB(), topRight.getRGB(), bottomLeft.getRGB(), bottomRight.getRGB());
    }
    // copied from GuiGraphics to fix a bug
    public static void vanillaInnerBlit(PoseStack poseStack, ResourceLocation location, float left, float right, float top, float bottom, float depth, float uLeft, float uRight, float vTop, float vBottom, int topLeftColor, int topRightColor, int bottomLeftColor, int bottomRightColor) {
        RenderSystem.setShaderTexture(0, location);
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.enableBlend();
        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX);
        {
            bufferbuilder.vertex(matrix4f, left, top, depth).color(topLeftColor).uv(uLeft, vTop).endVertex();
            bufferbuilder.vertex(matrix4f, left, bottom, depth).color(bottomLeftColor).uv(uLeft, vBottom).endVertex();
            bufferbuilder.vertex(matrix4f, right, bottom, depth).color(bottomRightColor).uv(uRight, vBottom).endVertex();
            bufferbuilder.vertex(matrix4f, right, top, depth).color(topRightColor).uv(uRight, vTop).endVertex();
        }
        BufferUploader.drawWithShader(bufferbuilder.end());
        RenderSystem.disableBlend();
    }
    // copied from GuiGraphics to fix a bug
    public static void vanillaInnerBlit(PoseStack poseStack, int textureId, float left, float right, float top, float bottom, float depth, float uLeft, float uRight, float vTop, float vBottom, int topLeftColor, int topRightColor, int bottomLeftColor, int bottomRightColor) {
        RenderSystem.setShaderTexture(0, textureId);
        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
        RenderSystem.enableBlend();
        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR_TEX);
        {
            bufferbuilder.vertex(matrix4f, left, top, depth).color(topLeftColor).uv(uLeft, vTop).endVertex();
            bufferbuilder.vertex(matrix4f, left, bottom, depth).color(bottomLeftColor).uv(uLeft, vBottom).endVertex();
            bufferbuilder.vertex(matrix4f, right, bottom, depth).color(bottomRightColor).uv(uRight, vBottom).endVertex();
            bufferbuilder.vertex(matrix4f, right, top, depth).color(topRightColor).uv(uRight, vTop).endVertex();
        }
        BufferUploader.drawWithShader(bufferbuilder.end());
        RenderSystem.disableBlend();
    }
    // copied from GuiGraphics to fix 2 bugs
    public static void vanillaBlit(PoseStack poseStack, ResourceLocation location, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight) {
        vanillaInnerBlit(poseStack, location, left, right, top, bottom, depth, (u) / (float)fileWidth, (u + (float)uWidth) / (float)fileWidth, (v) / (float)fileHeight, (v + (float)vHeight) / (float)fileHeight);
    }
    // copied from GuiGraphics to fix 2 bugs
    public static void vanillaBlit(PoseStack poseStack, int textureId, float left, float right, float top, float bottom, float depth, float uWidth, float vHeight, float u, float v, float fileWidth, float fileHeight) {
        vanillaInnerBlit(poseStack, textureId, left, right, top, bottom, depth, (u) / (float)fileWidth, (u + (float)uWidth) / (float)fileWidth, (v) / (float)fileHeight, (v + (float)vHeight) / (float)fileHeight);
    }
    // copied from GuiGraphics to fix 2 bugs
    public static void vanillaInnerBlit(PoseStack poseStack, ResourceLocation location, float left, float right, float top, float bottom, float depth, float uLeft, float uRight, float vTop, float vBottom) {
        RenderSystem.setShaderTexture(0, location);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        // fix bug 1
        RenderSystem.enableBlend();
        // end fix bug 1
        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferbuilder.vertex(matrix4f, (float)left, (float)top, (float)depth).uv(uLeft, vTop).endVertex();
        bufferbuilder.vertex(matrix4f, (float)left, (float)bottom, (float)depth).uv(uLeft, vBottom).endVertex();
        bufferbuilder.vertex(matrix4f, (float)right, (float)bottom, (float)depth).uv(uRight, vBottom).endVertex();
        bufferbuilder.vertex(matrix4f, (float)right, (float)top, (float)depth).uv(uRight, vTop).endVertex();
        BufferUploader.drawWithShader(bufferbuilder.end());
        // fix  bug 1 continued
        RenderSystem.disableBlend();
        // end fix bug 1 continued
    }
    // copied from GuiGraphics to fix 2 bugs
    public static void vanillaInnerBlit(PoseStack poseStack, int textureId, float left, float right, float top, float bottom, float depth, float uLeft, float uRight, float vTop, float vBottom) {
        RenderSystem.setShaderTexture(0, textureId);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        // fix bug 1
        RenderSystem.enableBlend();
        // end fix bug 1
        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        bufferbuilder.vertex(matrix4f, left, top, depth).uv(uLeft, vTop).endVertex();
        bufferbuilder.vertex(matrix4f, left, bottom, depth).uv(uLeft, vBottom).endVertex();
        bufferbuilder.vertex(matrix4f, right, bottom, depth).uv(uRight, vBottom).endVertex();
        bufferbuilder.vertex(matrix4f, right, top, depth).uv(uRight, vTop).endVertex();
        BufferUploader.drawWithShader(bufferbuilder.end());
        // fix  bug 1 continued
        RenderSystem.disableBlend();
        // end fix bug 1 continued
    }
    /// ***************************************************** RECTANGLES *****************************************************
    public static void fillRect(GuiGraphics pGraphics, Rectangle rectangle, Color color){
        fillRect(pGraphics, rectangle.x, rectangle.y, rectangle.width, rectangle.height, color);
    }
    public static void fillRect(GuiGraphics pGraphics, float x, float y, float width, float height, Color color){
        pGraphics.fill((int) x, (int) y, (int) (x+width), (int) (y+height), color.getRGB());
    }
    public static void drawRect(GuiGraphics pGraphics, Rectangle rectangle, Color color){
        drawRect(pGraphics, rectangle.x, rectangle.y, rectangle.width, rectangle.height, color);
    }
    public static void drawRect(GuiGraphics pGraphics, float x, float y, float width, float height, Color color){
        pGraphics.renderOutline((int) x, (int) y, (int) width, (int) height, color.getRGB());
    }
    // ***************************************************** LINES *****************************************************

    @Deprecated(since = "drawLine doesn't work and is in development")
    public static void drawLine(PoseStack poseStack, Vec2 pos1, Vec2 pos2) {
        drawLine(poseStack, pos1, pos2, 1, Color.BLACK);
    }
    @Deprecated(since = "drawLine doesn't work and is in development")
    public static void drawLine(PoseStack poseStack, Vec2 pos1, Vec2 pos2, float lineThickness) {
        drawLine(poseStack, pos1, pos2, lineThickness, Color.BLACK);
    }
    @Deprecated(since = "drawLine doesn't work and is in development")
    public static void drawLine(PoseStack poseStack, Vec2 pos1, Vec2 pos2, Color color) {
        drawLine(poseStack, pos1, pos2, 1, color);
    }
    @Deprecated(since = "drawLine doesn't work and is in development")
    public static void drawLine(PoseStack poseStack, Vec2 pos1, Vec2 pos2, float lineThickness, Color color) {
        Vec2 normal = new Vec2(pos1.x - pos2.x, pos1.y - pos2.y);

        RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);

        GlStateManager._disableCull();

        RenderSystem.lineWidth(lineThickness);

        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);

        bufferbuilder.vertex(matrix4f, pos1.x, pos1.y, 0.0f).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).normal( normal.x,  normal.y, 0.0f).endVertex();
        bufferbuilder.vertex(matrix4f, pos2.x, pos2.y, 0.0f).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).normal( normal.x,  normal.y, 0.0f).endVertex();

        BufferUploader.drawWithShader(bufferbuilder.end());

        GlStateManager._enableCull();
    }
    // ***************************************************** Strings *****************************************************
    public static void drawCenteredXWordWrap(GuiGraphics pGraphics, Font pFont, FormattedText pText, int pX, int pY, int pLineWidth, int pColor) {
        for(FormattedCharSequence formattedcharsequence : pFont.split(pText, pLineWidth)) {
            pGraphics.drawCenteredString(pFont, formattedcharsequence, pX, pY, pColor);
            pY += 9;
        }

    }
    // ***************************************************** Items *****************************************************

    /**
     * Renders an item stack for a living entity in a specific level at the specified coordinates with a random seed and
     * a custom GUI offset.
     * @param pEntity the living entity. Can be null.
     * @param pLevel the level in which the rendering occurs. Can be null.
     * @param pStack the item stack to render.
     * @param pX the x-coordinate of the rendering position.
     * @param pY the y-coordinate of the rendering position.
     * @param pZ the z-coordinate of the rendering position.
     * @param pWidth the width of the surface to draw the item over.
     * @param pHeight the height of the surface to draw the item over.
     * @param pSeed the random seed given to item model overrides.
     */
    // copied from GuiGraphics to add functionality
    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight, int pSeed, float xRotation, float yRotation, float zRotation) {
        if (!pStack.isEmpty()) {
            Minecraft minecraft = Minecraft.getInstance();
            PoseStack pose = pGraphics.pose();
            BakedModel bakedmodel = minecraft.getItemRenderer().getModel(pStack, pLevel, pEntity, pSeed);
            pose.pushPose();
            float halfWidth = pWidth * 0.5f;
            float halfHeight = pHeight * 0.5f;

            pose.translate((float)(pX + halfWidth), (float)(pY + halfHeight), (float)(150 + (bakedmodel.isGui3d() ? pZ : 0)));

            pose.scale(pWidth, pHeight, pWidth);

            if (xRotation != 0)
                pose.mulPose(Axis.XP.rotationDegrees(xRotation));
            if (yRotation != 0)
                pose.mulPose(Axis.YP.rotationDegrees(yRotation));
            if (zRotation != 0)
                pose.mulPose(Axis.ZP.rotationDegrees(zRotation));

            try {
                pose.mulPoseMatrix((new Matrix4f()).scaling(1.0F, -1.0F, 1.0F));
                boolean flag = !bakedmodel.usesBlockLight();
                if (flag) {
                    Lighting.setupForFlatItems();
                }

                minecraft.getItemRenderer().render(pStack, ItemDisplayContext.GUI, false, pose, pGraphics.bufferSource(), 15728880, OverlayTexture.NO_OVERLAY, bakedmodel);
                pGraphics.flush();
                if (flag) {
                    Lighting.setupFor3DItems();
                }
            } catch (Throwable throwable) {
                CrashReport crashreport = CrashReport.forThrowable(throwable, "Rendering item");
                CrashReportCategory crashreportcategory = crashreport.addCategory("Item being rendered");
                crashreportcategory.setDetail("Item Type", () -> String.valueOf(pStack.getItem()));
                crashreportcategory.setDetail("Registry Name", () -> String.valueOf(net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(pStack.getItem())));
                crashreportcategory.setDetail("Item Damage", () -> String.valueOf(pStack.getDamageValue()));
                crashreportcategory.setDetail("Item NBT", () -> String.valueOf(pStack.getTag()));
                crashreportcategory.setDetail("Item Foil", () -> String.valueOf(pStack.hasFoil()));
                throw new ReportedException(crashreport);
            }

            pose.popPose();
        }
    }

    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pX, pY, pZ, pWidth, pHeight, 0, 0.f, 0.f, 0.f);
    }

    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight, int pSeed) {
        renderItem(pGraphics, null, null, pStack, pX, pY, pZ, pWidth, pHeight, pSeed, 0.f, 0.f, 0.f);
    }
    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight) {
        renderItem(pGraphics, null, null, pStack, pX, pY, pZ, pWidth, pHeight, 0, 0.f, 0.f, 0.f);
    }
    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, Rectangle pBounds, float pZ, int pSeed) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, pSeed, 0.f, 0.f, 0.f);
    }
    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, Rectangle pBounds, float pZ) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, 0, 0.f, 0.f, 0.f);
    }
    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, Rectangle pBounds, float pZ, int pSeed) {
        renderItem(pGraphics, null, null, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, pSeed, 0.f, 0.f, 0.f);
    }
    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, Rectangle pBounds, float pZ) {
        renderItem(pGraphics, null, null, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, 0, 0.f, 0.f, 0.f);
    }

    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pX, pY, pZ, pWidth, pHeight, 0, xRotation, yRotation, zRotation);
    }

    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight, int pSeed, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, null, null, pStack, pX, pY, pZ, pWidth, pHeight, pSeed, xRotation, yRotation, zRotation);
    }
    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, float pX, float pY, float pZ, float pWidth, float pHeight, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, null, null, pStack, pX, pY, pZ, pWidth, pHeight, 0, xRotation, yRotation, zRotation);
    }
    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, Rectangle pBounds, float pZ, int pSeed, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, pSeed, xRotation, yRotation, zRotation);
    }
    public static void renderItem(GuiGraphics pGraphics, @Nullable LivingEntity pEntity, @Nullable Level pLevel, ItemStack pStack, Rectangle pBounds, float pZ, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, pEntity, pLevel, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, 0, xRotation, yRotation, zRotation);
    }

    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, Rectangle pBounds, float pZ, int pSeed, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, null, null, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, pSeed, xRotation, yRotation, zRotation);
    }
    public static void renderItem(GuiGraphics pGraphics, ItemStack pStack, Rectangle pBounds, float pZ, float xRotation, float yRotation, float zRotation) {
        renderItem(pGraphics, null, null, pStack, pBounds.x, pBounds.y, pZ, pBounds.width, pBounds.height, 0, xRotation, yRotation, zRotation);
    }

}
