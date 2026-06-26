package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.item.NanosuitProperties;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.ForgeMod;

import java.util.UUID;

public class NanosuitOne extends Nanosuit {
    private static final UUID SPEED_GRAVITY_MODIFIER_UUID = UUID.fromString("987a-9f8b-4102-13DE-2CA2E16D8398");

    public static final AttributeModifier SPEED_GRAVITY_MODIFIER = new AttributeModifier(SPEED_GRAVITY_MODIFIER_UUID, "Speed Gravity Reduction", -0.02, AttributeModifier.Operation.ADDITION);

    public NanosuitOne(String suitName, Player entity, NanosuitProperties properties) {
        super(suitName, entity, properties);
    }

    @Override
    public void applySpeedBuffs() {
        super.applySpeedBuffs();
        AttributeInstance gravity = this.player.getAttribute(ForgeMod.ENTITY_GRAVITY.get());
        if (gravity != null) {
            AttributeModifier modifier = SPEED_GRAVITY_MODIFIER;
            if (!gravity.hasModifier(modifier))
                gravity.addTransientModifier(modifier);
        }
    }

    @Override
    public void removeSpeedBuffs() {
        super.removeSpeedBuffs();
        AttributeInstance gravity = this.player.getAttribute(ForgeMod.ENTITY_GRAVITY.get());
        if (gravity != null) {
            gravity.removeModifier(SPEED_GRAVITY_MODIFIER_UUID);
        }
    }
}
