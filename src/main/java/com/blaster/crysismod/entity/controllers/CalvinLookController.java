package com.blaster.crysismod.entity.controllers;

import com.blaster.crysismod.entity.living.JungleFrogEntity;
import net.minecraft.world.entity.ai.control.LookControl;

public class CalvinLookController extends LookControl {

    public CalvinLookController(JungleFrogEntity mob) {
        super(mob);
    }

    @Override
    public void tick() {
        if (((JungleFrogEntity) mob).getEasterEgg() != JungleFrogEntity.FrogEasterEggs.None)
            return;
        super.tick();
    }
}
