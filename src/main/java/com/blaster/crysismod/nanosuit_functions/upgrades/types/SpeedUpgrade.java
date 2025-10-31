package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class SpeedUpgrade extends NanoSuitUpgrade {

    private final float speedMultiplier;
    private final float speedEnergyDrainMultiplier;

    public SpeedUpgrade(Component name, float speedMultiplier, float speedEnergyDrainMultiplier, int price) {
        super(name, price);
        this.texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 0, 64, 64, 64);
        this.speedMultiplier = speedMultiplier;
        this.speedEnergyDrainMultiplier = speedEnergyDrainMultiplier;
    }

    @Override
    public float getSpeed() {
        return speedMultiplier;
    }

    @Override
    public float getSpeedDrain() {
        return speedEnergyDrainMultiplier;
    }

    @Override
    public Component getDescription() {
        MutableComponent component = Component.literal("");
        if (speedMultiplier > 1)
            component.append(Component.translatable("upgrades.description.speed_increases_speed", getPercentFromMultiplier(speedMultiplier)));
        else if (speedMultiplier < 1  && speedMultiplier != -1)
            component.append(Component.translatable("upgrades.description.speed_reduces_speed", getPercentFromMultiplier(speedMultiplier)));
        if (speedEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.speed_increases_speed_drain", getPercentFromMultiplier(speedEnergyDrainMultiplier)));
        else if (speedEnergyDrainMultiplier < 1 && speedEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.speed_reduces_speed_drain", getPercentFromMultiplier(speedEnergyDrainMultiplier)));
        return component;
    }

}
