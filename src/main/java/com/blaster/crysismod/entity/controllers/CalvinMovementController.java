package com.blaster.crysismod.entity.controllers;

import com.blaster.crysismod.entity.living.JungleFrogEntity;
import net.minecraft.world.entity.ai.control.MoveControl;

public class CalvinMovementController extends MoveControl {

    public CalvinMovementController(JungleFrogEntity mob) {
        super(mob);
    }

    @Override
    public void tick() {
        if (((JungleFrogEntity) mob).getEasterEgg() != JungleFrogEntity.FrogEasterEggs.None)
            return;
        super.tick();
    }
}
