package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class CloakUpgrade extends NanoSuitUpgrade {

    private final float cloakDrainMultiplier;

    public CloakUpgrade(Component name, float cloakDrainMultiplier, int price) {
        super(name, price);
        this.texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 64, 0, 64, 64);

        this.cloakDrainMultiplier = cloakDrainMultiplier;
    }

    @Override
    public float getCloakDrain() {
        return cloakDrainMultiplier;
    }

    @Override
    public Component getDescription() {
        MutableComponent component = Component.literal("");
        if (cloakDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.cloak_increases_cloak_tick_drain", getPercentFromMultiplier(cloakDrainMultiplier)));
        else if (cloakDrainMultiplier < 1 && cloakDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.cloak_reduces_cloak_tick_drain", getPercentFromMultiplier(cloakDrainMultiplier)));
        return component;
    }

}
