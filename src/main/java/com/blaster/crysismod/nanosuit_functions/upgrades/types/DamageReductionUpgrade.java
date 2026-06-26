package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitCallbacks;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;

public class DamageReductionUpgrade extends NanosuitUpgrade {

    private final float percentReduction;

    public DamageReductionUpgrade(Component name, int percentReduction, int price) {
        super(name, price, NanosuitUpgrade.ICON_SPRITES.createSubImage(128, 0, 64, 64));
        this.percentReduction = percentReduction / 100f;
    }

    @Override
    public NanosuitCallbacks.HurtCallback onHurtServer() {
        return (Nanosuit pSuit, DamageSource source, float amount) -> amount * this.percentReduction;
    }

    @Override
    public Component getDescription() {
        return Component.translatable("upgrades.description.damage_reduction", (int) (percentReduction * 100));
    }
}
