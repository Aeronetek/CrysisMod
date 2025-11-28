package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.ScarRenderer;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IRenderable;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class ScarItem extends RapidFireGunItem implements IRenderable {
    public ScarItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            final ScarRenderer renderer = new ScarRenderer();
            @Override
            public @NotNull CustomItemRenderer getCustomRenderer() {
                return renderer;
            }
        });
    }
}
