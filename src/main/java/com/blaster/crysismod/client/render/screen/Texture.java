package com.blaster.crysismod.client.render.screen;

import net.minecraft.resources.ResourceLocation;

public class Texture {
    // the path to the texture for instance new ResourceLocation(YourModClass.MODID, "textures/myImage.png");
    private final ResourceLocation textureLocation;
    private final int width, height;
    private int u = 0, v = 0, cutoutWidth = 0, cutoutHeight = 0;

    // create a new texture, not a cutout.
    // textureLocation - the path to the texture for instance new ResourceLocation(YourModClass.MODID, "textures/myImage.png");
    // fileWidth and fileHeight - the width and height of the file at "textureLocation". Minecraft doesn't store that information anywhere which is the main purpose of this class
    public Texture(ResourceLocation textureLocation, int fileWidth, int fileHeight){
        this.textureLocation = textureLocation;
        this.width = fileWidth;
        this.height = fileHeight;
        this.cutoutWidth = fileWidth;
        this.cutoutHeight = fileHeight;
    }
    // create a new texture cutout.
    // textureLocation - the path to the texture for instance new ResourceLocation(YourModClass.MODID, "textures/myImage.png");
    // fileWidth and fileHeight - the width and height of the file at "textureLocation". Minecraft doesn't store that information anywhere which is the main purpose of this class
    // u and v - the x and y coordinates on the image in pixels.
    // textureWidth and textureHeight - the width and height pixels that we will draw.
    public Texture(ResourceLocation textureLocation, int fileWidth, int fileHeight, int u, int v, int textureWidth, int textureHeight){
        this.textureLocation = textureLocation;
        this.width = fileWidth;
        this.height = fileHeight;
        this.u = u;
        this.v = v;
        this.cutoutWidth = textureWidth;
        this.cutoutHeight = textureHeight;
    }
    // u and v - the x and y coordinates on the image in pixels.
    // textureWidth and textureHeight - the width and height pixels that we will draw.
    public Texture createSubImage(int u, int v, int textureWidth, int textureHeight){
        return new Texture(textureLocation, width, height, this.u+u, this.v+v, textureWidth, textureHeight);
    }

    public ResourceLocation getTextureLocation() {
        return textureLocation;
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
