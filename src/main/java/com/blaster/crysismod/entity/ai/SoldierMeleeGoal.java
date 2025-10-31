package com.blaster.crysismod.entity.ai;

import com.blaster.crysismod.entity.living.Soldier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class SoldierMeleeGoal extends MeleeAttackGoal {

    public SoldierMeleeGoal(Soldier pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen) {
        super(pMob, pSpeedModifier, pFollowingTargetEvenIfNotSeen);
    }

    protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr) {
        double attackReachSqr = this.getAttackReachSqr(pEnemy);
        if (pDistToEnemySqr <= attackReachSqr) {
            if (this.isTimeToAttack()) {
                this.resetAttackCooldown();
                this.mob.doHurtTarget(pEnemy);
            }
            if (this.getTicksUntilNextAttack() <= 20 && !((Soldier)mob).isPunching()) {
                ((Soldier) mob).animatePunch();
//                mob.playWarningSound();
            }
        } else if (pDistToEnemySqr <= attackReachSqr * 2.0D) {
            if (this.isTimeToAttack()) {
                this.resetAttackCooldown();
//                mob.playMissSound();
            }
        } else {
            this.resetAttackCooldown();
        }
    }

    @Override
    protected int adjustedTickDelay(int startingValue) {
        // starting value is == to 20 in resetAttackCooldown
        startingValue *= 1.5;
        return this.requiresUpdateEveryTick() ? startingValue : reducedTickDelay(startingValue);
    }

    public void stop() {
        super.stop();
    }

    protected double getAttackReachSqr(LivingEntity pAttackTarget) {
        return 4.0F + pAttackTarget.getBbWidth();
    }

    @Override
    public boolean canUse() {
        LivingEntity target = this.mob.getTarget();
        if (target != null) {
            if (mob.distanceToSqr(target) < Soldier.MELEE_DISTANCE_SQUARED)
                return super.canUse();
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        LivingEntity target = this.mob.getTarget();
        if (target != null) {
            if (mob.distanceToSqr(target) < Soldier.MELEE_DISTANCE_SQUARED)
                return super.canContinueToUse();
        }
        return false;
    }
}
