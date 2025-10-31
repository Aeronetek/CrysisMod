package com.blaster.crysismod.entity.controllers;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;

public class SoldierLookController extends LookControl {

    public SoldierLookController(Mob pMob) {
        super(pMob);
    }

    @Override
    public void tick() {
        if (!mob.isDeadOrDying())
            super.tick();
    }

    @Override
    protected boolean resetXRotOnTick() {
        return false;
    }
}
