package com.blaster.crysismod.entity.ai;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.living.NanoSoldier;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.Random;

public class ChangeSuitModeGoal extends Goal {
    private final NanoSoldier soldier;
    private final Random random = new Random();
    private float suitModeTimer = 0;

    public ChangeSuitModeGoal(NanoSoldier soldier){
        this.soldier = soldier;
    }

    @Override
    public boolean canUse() {
        return soldier.isAlive();
    }

    @Override
    public void tick() {
        LivingEntity livingEntity = soldier.getTarget();
        // When There are no known Enemies ("Known" Because If he's ticking, a player is there, here he just doesn't know it)
        if (livingEntity == null || !livingEntity.isAlive()) {
            if (suitModeTimer > 0)
                suitModeTimer -= CrysisMod.getDelta();
            else {
                chooseRandomSuitMode();
                suitModeTimer = random.nextFloat(5.0f, 7.5f);
            }
        } else { //When he has a target
            SuitMode mode = soldier.getSuitMode();
            if (soldier.getHealth() < 10) {
                if (mode != SuitMode.MAXIMUM_ARMOR) {
                    soldier.setSuitMode(SuitMode.MAXIMUM_ARMOR);
                }
            } else {
                float distance = soldier.distanceTo(livingEntity);
                if (distance < Soldier.MELEE_DISTANCE_SQUARED * 2) {
                    if (mode != SuitMode.MAXIMUM_STRENGTH) {
                        soldier.setSuitMode(SuitMode.MAXIMUM_STRENGTH);
                    }
                } else if (distance > Soldier.STALKING_DISTANCE) {
                    if (mode != SuitMode.CLOAK_ENGAGED) {
                        soldier.setSuitMode(SuitMode.CLOAK_ENGAGED);
                    }
                } else {
                    if (soldier.hasLineOfSight(livingEntity)) {
                        if (mode != SuitMode.MAXIMUM_ARMOR) {
                            soldier.setSuitMode(SuitMode.MAXIMUM_ARMOR);
                        }
                    } else {
                        if (mode != SuitMode.CLOAK_ENGAGED) {
                            soldier.setSuitMode(SuitMode.CLOAK_ENGAGED);
                        }
                    }
                }
            }
        }
        super.tick();
    }

    private void chooseRandomSuitMode() {
        int mode = random.nextInt(3);
        if (mode == 0)
            soldier.setSuitMode(SuitMode.MAXIMUM_ARMOR);
        else if (mode == 1)
            soldier.setSuitMode(SuitMode.MAXIMUM_STRENGTH);
    }


}