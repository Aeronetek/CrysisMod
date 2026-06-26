package com.blaster.crysismod.client.render.world;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.awt.*;

public class Graphics3D {

    public static void drawLine(PoseStack poseStack, Vec3 pos1, Vec3 pos2) {
        drawLine(poseStack, pos1, pos2, 1, Color.BLACK);
    }
    public static void drawLine(PoseStack poseStack, Vec3 pos1, Vec3 pos2, float lineThickness) {
        drawLine(poseStack, pos1, pos2, lineThickness, Color.BLACK);
    }
    public static void drawLine(PoseStack poseStack, Vec3 pos1, Vec3 pos2, Color color) {
        drawLine(poseStack, pos1, pos2, 1, color);
    }
    public static void drawLine(PoseStack poseStack, Vec3 pos1, Vec3 pos2, float lineThickness, Color color) {

        Vec3 normal = pos2.subtract(pos1);

        RenderSystem.setShader(GameRenderer::getRendertypeLinesShader);

        GlStateManager._disableCull();

        RenderSystem.lineWidth(lineThickness);

        Matrix4f matrix4f = poseStack.last().pose();
        BufferBuilder bufferbuilder = Tesselator.getInstance().getBuilder();
        bufferbuilder.begin(VertexFormat.Mode.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL);

        bufferbuilder.vertex(matrix4f, (float)pos1.x, (float)pos1.y, (float) pos1.z).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).normal((float) normal.x, (float) normal.y, (float) normal.z).endVertex();
        bufferbuilder.vertex(matrix4f, (float)pos2.x, (float)pos2.y, (float) pos2.z).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).normal((float) normal.x, (float) normal.y, (float) normal.z).endVertex();

        BufferUploader.drawWithShader(bufferbuilder.end());

        GlStateManager._enableCull();

    }

}
