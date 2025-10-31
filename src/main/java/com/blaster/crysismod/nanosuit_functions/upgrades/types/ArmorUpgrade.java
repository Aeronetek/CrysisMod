package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class ArmorUpgrade extends NanoSuitUpgrade {

    private final float speedMultiplier;
    private final float armorTickEnergyDrainMultiplier;
    private final float armorHurtEnergyDrainMultiplier;

    public ArmorUpgrade(Component name, float armorTickEnergyDrainMultiplier, float armorHurtEnergyDrainMultiplier, float speedMultiplier, int price) {
        super(name, price);
        this.texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 192, 0, 64, 64);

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
    public float getSpeed() {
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
