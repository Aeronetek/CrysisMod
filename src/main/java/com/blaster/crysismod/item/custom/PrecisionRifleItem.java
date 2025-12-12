package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.PrecisionRifleRenderer;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IRenderable;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class PrecisionRifleItem extends GunItem implements IRenderable {
    public PrecisionRifleItem(GunProperties gunProperties) {
        super(gunProperties);
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            final PrecisionRifleRenderer renderer = new PrecisionRifleRenderer();
            @Override
            public @NotNull CustomItemRenderer getCustomRenderer() {
                return renderer;
            }
        });
    }
}
