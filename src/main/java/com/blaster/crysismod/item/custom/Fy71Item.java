package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.Fy71Renderer;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IRenderable;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class Fy71Item extends RapidFireGunItem implements IRenderable {
    public Fy71Item(GunProperties properties) {
        super(properties);
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            final Fy71Renderer renderer = new Fy71Renderer();
            @Override
            public @NotNull CustomItemRenderer getCustomRenderer() {
                return renderer;
            }
        });
    }
}
