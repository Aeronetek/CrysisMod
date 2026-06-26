package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class CloakUpgrade extends NanosuitUpgrade {

    private final float cloakDrainMultiplier;

    public CloakUpgrade(Component name, float cloakDrainMultiplier, int price) {
        super(name, price, ICON_SPRITES.createSubImage(64, 0, 64, 64));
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
