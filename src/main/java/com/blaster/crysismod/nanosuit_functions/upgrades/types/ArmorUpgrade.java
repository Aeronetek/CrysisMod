package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ArmorUpgrade extends NanosuitUpgrade {

    private final float speedMultiplier;
    private final float armorTickEnergyDrainMultiplier;
    private final float armorHurtEnergyDrainMultiplier;

    public ArmorUpgrade(Component name, float armorTickEnergyDrainMultiplier, float armorHurtEnergyDrainMultiplier, float speedMultiplier, int price) {
        super(name, price, ICON_SPRITES.createSubImage(192, 0, 64, 64));
        this.speedMultiplier = speedMultiplier;
        this.armorTickEnergyDrainMultiplier = armorTickEnergyDrainMultiplier;
        this.armorHurtEnergyDrainMultiplier = armorHurtEnergyDrainMultiplier;
    }

    @Override
    public float getDamageToEnergyMultiplier() {
        return armorHurtEnergyDrainMultiplier;
    }

    @Override
    public float getArmorDrain() {
        return armorTickEnergyDrainMultiplier;
    }

    @Override
    public float getMovementSpeed() {
        return speedMultiplier;
    }

    @Override
    public Component getDescription() {
        MutableComponent component = Component.literal("");
        if (speedMultiplier > 1)
            component.append(Component.translatable("upgrades.description.armor_increases_speed", getPercentFromMultiplier(speedMultiplier)));
        else if (speedMultiplier < 1  && speedMultiplier != -1)
            component.append(Component.translatable("upgrades.description.armor_reduces_speed", getPercentFromMultiplier(speedMultiplier)));
        if (armorTickEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.armor_increases_armor_tick_drain", getPercentFromMultiplier(armorTickEnergyDrainMultiplier)));
        else if (armorTickEnergyDrainMultiplier < 1 && armorTickEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.armor_reduces_armor_tick_drain", getPercentFromMultiplier(armorTickEnergyDrainMultiplier)));
        if (armorHurtEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.armor_increases_armor_hurt_drain", getPercentFromMultiplier(armorHurtEnergyDrainMultiplier)));
        else if (armorHurtEnergyDrainMultiplier < 1 && armorHurtEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.armor_reduces_armor_hurt_drain", getPercentFromMultiplier(armorHurtEnergyDrainMultiplier)));
        return component;
    }

}
