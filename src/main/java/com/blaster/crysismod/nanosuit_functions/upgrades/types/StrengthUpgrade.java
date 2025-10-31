package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class StrengthUpgrade extends NanoSuitUpgrade {
    final float punchMultiplier, jumpMultiplier;
    final float punchEnergyDrainMultiplier, jumpEnergyDrainMultiplier;

    public StrengthUpgrade(Component name, float punchMultiplier, float jumpMultiplier, float punchEnergyDrainMultiplier, float jumpEnergyDrainMultiplier, int price) {
        super(name, price);
        this.texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 64, 64, 64, 64);
        this.punchMultiplier = punchMultiplier;
        this.punchEnergyDrainMultiplier = punchEnergyDrainMultiplier;
        this.jumpMultiplier = jumpMultiplier;
        this.jumpEnergyDrainMultiplier = jumpEnergyDrainMultiplier;
    }

    @Override
    public float getJumpHeight() {
        return jumpMultiplier;
    }

    @Override
    public float getStrengthDamage() {
        return punchMultiplier;
    }

    @Override
    public float getStrengthAttackDrain() {
        return punchEnergyDrainMultiplier;
    }

    @Override
    public float getJumpEnergyDrain() {
        return jumpEnergyDrainMultiplier;
    }

    @Override
    public Component getDescription() {
        MutableComponent component = Component.literal("");
        if (punchMultiplier > 1)
            component.append(Component.translatable("upgrades.description.strength_increases_punch", getPercentFromMultiplier(punchMultiplier)));
        else if (punchMultiplier < 1  && punchMultiplier != -1)
            component.append(Component.translatable("upgrades.description.strength_reduces_punch", getPercentFromMultiplier(punchMultiplier)));
        if (punchEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.strength_increases_punch_drain", getPercentFromMultiplier(punchEnergyDrainMultiplier)));
        else if (punchEnergyDrainMultiplier < 1 && punchEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.strength_reduces_punch_drain", getPercentFromMultiplier(punchEnergyDrainMultiplier)));
        if (jumpMultiplier > 1)
            component.append(Component.translatable("upgrades.description.strength_increases_jump", getPercentFromMultiplier(jumpMultiplier)));
        else if (jumpMultiplier < 1 && jumpMultiplier != -1)
            component.append(Component.translatable("upgrades.description.strength_reduces_jump", getPercentFromMultiplier(jumpMultiplier)));
        if (jumpEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.strength_increases_jump_drain", getPercentFromMultiplier(jumpEnergyDrainMultiplier)));
        else if (jumpEnergyDrainMultiplier < 1 && jumpEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.strength_reduces_jump_drain", getPercentFromMultiplier(jumpEnergyDrainMultiplier)));
        return component;
    }
}
