package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class SpeedUpgrade extends NanosuitUpgrade {

    private final float speedMultiplier;
    private final float swimSpeedMultiplier;
    private final float mineSpeedMultiplier;
    private final float attackSpeedMultiplier;
    private final float speedEnergyDrainMultiplier;

    public SpeedUpgrade(Component name, float speedMultiplier, float swimSpeedMultiplier, float mineSpeedMultiplier, float attackSpeedMultiplier, float speedEnergyDrainMultiplier, int price) {
        super(name, price, ICON_SPRITES.createSubImage(0, 64, 64, 64));

        this.speedMultiplier = speedMultiplier;
        this.swimSpeedMultiplier = swimSpeedMultiplier;
        this.mineSpeedMultiplier = mineSpeedMultiplier;
        this.attackSpeedMultiplier = attackSpeedMultiplier;
        this.speedEnergyDrainMultiplier = speedEnergyDrainMultiplier;
    }

    @Override
    public float getMovementSpeed() {
        return this.speedMultiplier;
    }

    @Override
    public float getSwimSpeed() {
        return this.swimSpeedMultiplier;
    }

    @Override
    public float getAttackSpeed() {
        return this.attackSpeedMultiplier;
    }

    @Override
    public float getMineSpeed() {
        return this.mineSpeedMultiplier;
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
        if (swimSpeedMultiplier > 1)
            component.append(Component.translatable("upgrades.description.swim_speed_increases_speed", getPercentFromMultiplier(swimSpeedMultiplier)));
        else if (swimSpeedMultiplier < 1  && swimSpeedMultiplier != -1)
            component.append(Component.translatable("upgrades.description.swim_speed_reduces_speed", getPercentFromMultiplier(swimSpeedMultiplier)));
        if (attackSpeedMultiplier > 1)
            component.append(Component.translatable("upgrades.description.attack_speed_increases_speed", getPercentFromMultiplier(attackSpeedMultiplier)));
        else if (attackSpeedMultiplier < 1  && attackSpeedMultiplier != -1)
            component.append(Component.translatable("upgrades.description.attack_speed_reduces_speed", getPercentFromMultiplier(attackSpeedMultiplier)));
        if (mineSpeedMultiplier > 1)
            component.append(Component.translatable("upgrades.description.mining_speed_increases_speed", getPercentFromMultiplier(mineSpeedMultiplier)));
        else if (mineSpeedMultiplier < 1  && mineSpeedMultiplier != -1)
            component.append(Component.translatable("upgrades.description.mining_speed_reduces_speed", getPercentFromMultiplier(mineSpeedMultiplier)));
        if (speedEnergyDrainMultiplier > 1)
            component.append(Component.translatable("upgrades.description.speed_increases_speed_drain", getPercentFromMultiplier(speedEnergyDrainMultiplier)));
        else if (speedEnergyDrainMultiplier < 1 && speedEnergyDrainMultiplier != -1)
            component.append(Component.translatable("upgrades.description.speed_reduces_speed_drain", getPercentFromMultiplier(speedEnergyDrainMultiplier)));
        return component;
    }

}
