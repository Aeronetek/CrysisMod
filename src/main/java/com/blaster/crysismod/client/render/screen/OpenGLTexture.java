package com.blaster.crysismod.client.render.screen;

import com.mojang.blaze3d.pipeline.RenderTarget;

public class OpenGLTexture {
    // the OpenGL id of the texture
    private final int id;
    private final int width, height;
    private int u = 0, v = 0, cutoutWidth = 0, cutoutHeight = 0;

    // create a new texture, not a cutout.
    // id - the OpenGL id of the texture
    public OpenGLTexture(RenderTarget target){
        this.id = target.getColorTextureId();
        this.width = target.width;
        this.height = target.height;
        this.cutoutWidth = target.width;
        this.cutoutHeight = target.height;
    }
    // create a new texture cutout.
    // id - the OpenGL id of the texture
    // u and v - the x and y coordinates on the image in pixels.
    // textureWidth and textureHeight - the width and height pixels that we will draw.
    public OpenGLTexture(RenderTarget target, int u, int v, int textureWidth, int textureHeight){
        this.id = target.getColorTextureId();
        this.width = target.width;
        this.height = target.height;
        this.u = u;
        this.v = v;
        this.cutoutWidth = textureWidth;
        this.cutoutHeight = textureHeight;
    }
    // create a new texture, not a cutout.
    // id - the OpenGL id of the texture
    // width and height - the width and height of the full image on the GPU
    public OpenGLTexture(int id, int width, int height){
        this.id = id;
        this.width = width;
        this.height = height;
        this.cutoutWidth = width;
        this.cutoutHeight = height;
    }
    // create a new texture cutout.
    // id - the OpenGL id of the texture
    // width and height - the width and height of the full image on the GPU
    // u and v - the x and y coordinates on the image in pixels.
    // textureWidth and textureHeight - the width and height pixels that we will draw.
    public OpenGLTexture(int id, int width, int height, int u, int v, int textureWidth, int textureHeight){
        this.id = id;
        this.width = width;
        this.height = height;
        this.u = u;
        this.v = v;
        this.cutoutWidth = textureWidth;
        this.cutoutHeight = textureHeight;
    }
    // u and v - the x and y coordinates on the image in pixels.
    // textureWidth and textureHeight - the width and height pixels that we will draw.
    public OpenGLTexture getSubImage(int u, int v, int textureWidth, int textureHeight){
        return new OpenGLTexture(id, width, height, this.u+u, this.v+v, textureWidth, textureHeight);
    }

    public int getId() {
        return id;
    }
    // returns the width of the file at "textureLocation". Minecraft doesn't store that information anywhere which is the main purpose of this class
    public int getWidth() {
        return width;
    }
    // returns the height of the file at "textureLocation". Minecraft doesn't store that information anywhere which is the main purpose of this class
    public int getHeight() {
        return height;
    }
    // sets the x (or u) coordinates on the image in pixels.
    public void setU(int u) {
        this.u = u;
    }
    // returns the x (or u) coordinates on the image in pixels.
    public int getU() {
        return u;
    }
    // sets the y (or v) coordinates on the image in pixels.
    public void setV(int v) {
        this.v = v;
    }
    // returns the y (or v) coordinates on the image in pixels.
    public int getV() {
        return v;
    }
    // returns the width pixels that we will draw from on the image.
    public int getCutoutWidth() {
        return cutoutWidth;
    }
    // sets the width pixels that we will draw from on the image.
    public void setCutoutWidth(int textureWidth) {
        this.cutoutWidth = textureWidth;
    }
    // returns the height pixels that we will draw from on the image.
    public int getCutoutHeight() {
        return cutoutHeight;
    }
    // sets the height pixels that we will draw from on the image.
    public void setCutoutHeight(int textureHeight) {
        this.cutoutHeight = textureHeight;
    }
}
