package com.blaster.crysismod.entity.ai;

import java.util.EnumSet;
import java.util.List;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.item.custom.GunItem;
import com.blaster.crysismod.item.custom.MinigunItem;

import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RangedGunAttackGoal<T extends Soldier> extends Goal {
	   public static final UniformInt PATHFINDING_DELAY_RANGE = TimeUtil.rangeOfSeconds(1, 2);
	   public static final int MAX_SHOTS_BEFORE_COOLDOWN = 4;
	   private final T soldier;
	   private RangedGunAttackGoal.GunState gunState = RangedGunAttackGoal.GunState.UNAWARE;
	   private final double speedModifier;
	   private final float attackRadiusSqr;
	   private int seeTime;
	   private int updatePathDelay;
	   private int shotsFired = 0;
	   private float attackCoolDown = 0;

	   public RangedGunAttackGoal(T pMob, double pSpeedModifier, float pAttackRadius) {
	      this.soldier = pMob;
	      this.speedModifier = pSpeedModifier;
	      this.attackRadiusSqr = pAttackRadius * pAttackRadius;
	      this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	   }

	   /**
	    * Returns whether execution should begin. You can also read and cache any state necessary for execution in this
	    * method as well.
	    */
	   public boolean canUse() {
	      return this.isValidTarget() && this.isHoldingGun();
	   }

	   private boolean isHoldingGun() {
	      return this.soldier.isHolding(stack -> stack.getItem() instanceof GunItem);
	   }

	   /**
	    * Returns whether an in-progress EntityAIBase should continue executing
	    */
	   public boolean canContinueToUse() {
	      return this.isValidTarget() && (this.canUse() || !this.soldier.getNavigation().isDone()) && this.isHoldingGun();
	   }

	   private boolean isValidTarget() {
	      return this.soldier.getTarget() != null && this.soldier.getTarget().isAlive();
	   }

	   /**
	    * Reset the task's internal state. Called when this task is interrupted by another one
	    */
	   public void stop() {
	      super.stop();
	      this.soldier.setAggressive(false);
	      this.soldier.setTarget(null);
	      this.seeTime = 0;
	   }

	   public boolean requiresUpdateEveryTick() {
	      return true;
	   }

	   /**
	    * Keep ticking a continuous task that has already been started
	    */
	   public void tick() {
	      LivingEntity livingentity = this.soldier.getTarget();
	      if (livingentity != null) {
              this.tickHurt();

              boolean hasLineOfSight = this.soldier.getSensing().hasLineOfSight(livingentity); {
                  this.tickSight(hasLineOfSight);
              }

              double distanceSquareToTarget = this.soldier.distanceToSqr(livingentity);
	          boolean cantSeeTarget = (distanceSquareToTarget > (double)this.attackRadiusSqr || this.seeTime < 5) && this.attackCoolDown == 0;
	          if (cantSeeTarget) {
                 --this.updatePathDelay;
                 if (this.updatePathDelay <= 0) {
                    this.soldier.getNavigation().moveTo(livingentity, this.canRun() ? this.speedModifier : this.speedModifier * 0.5D);
                    this.updatePathDelay = PATHFINDING_DELAY_RANGE.sample(this.soldier.getRandom());
                 }
              } else {
                  this.updatePathDelay = 0;
                  this.soldier.getNavigation().stop();
              }

	         if (this.gunState == RangedGunAttackGoal.GunState.UNAWARE) {
                 this.tickUnaware(cantSeeTarget);
             } else if (this.gunState == RangedGunAttackGoal.GunState.NOTICING) {
                 this.tickNoticing();
             } else if (this.gunState == RangedGunAttackGoal.GunState.WAITING) {
                 this.tickWaiting();
             } else if (this.gunState == RangedGunAttackGoal.GunState.READY_TO_ATTACK && hasLineOfSight) {
                 this.tickReadyToAttack();
             }
	         
	      }
	   }

    private void tickHurt() {
        if (soldier.hurtTime > 0 && this.gunState == GunState.READY_TO_ATTACK) {
            if (soldier.getRandom().nextInt(3) == 2) {
                this.attackCoolDown = (float) soldier.getRandom().nextInt(2, 3);
                this.gunState = GunState.WAITING;
            }
        }
    }

    private void tickSight(boolean hasLineOfSight) {
        boolean hasSeenTarget = this.seeTime > 0;
        if (hasLineOfSight != hasSeenTarget) {
           this.seeTime = 0;
        }

        if (hasLineOfSight) {
           this.seeTime++;
        } else {
           this.seeTime--;
        }
    }

    private void tickUnaware(boolean cantSeeTarget) {
        if (!cantSeeTarget) {
           this.gunState = GunState.NOTICING;
        }
    }
    private void tickNoticing() {
        soldier.noticeEnemyTime += (float) CrysisMod.getDelta();
        if (soldier.noticeEnemyTime >= Soldier.SECONDS_TILL_NOTICE_ENEMY) {
            this.gunState = GunState.WAITING;
            soldier.noticeEnemyTime = 0;
        }
    }
    private void tickWaiting() {
        this.attackCoolDown -= (float) CrysisMod.getDelta();
        if (this.attackCoolDown <= 0) {
           this.gunState = GunState.READY_TO_ATTACK;
        }
    }
    private void tickReadyToAttack() {
        ItemStack stack = soldier.getMainHandItem();
        if (stack.getItem() instanceof GunItem item) {
            this.shoot(item);
        }
    }


    private void shoot(GunItem item) {
            soldier.setYRot(soldier.yHeadRot);
	    	RandomSource random = soldier.getRandom();
	        if (soldier.ammo > 0 && soldier.getTarget() != null) {
	            if (canShoot(soldier.level(), soldier.distanceToSqr(soldier.getTarget()))) {
	                for (int i = 0; i < 1; i++)
	                    item.shoot(soldier, soldier.level());
	                soldier.level().playSound(null, soldier.getX(), soldier.getY(), soldier.getZ(), item.getFireSound(), SoundSource.HOSTILE, 5.0f, 0.85f);
	                soldier.animateShoot();
	                soldier.ammo--;
	                this.attackCoolDown = item.getMaxCooldown();
                    this.gunState = RangedGunAttackGoal.GunState.WAITING;
	                this.shotsFired++;
	                if (shotsFired >= MAX_SHOTS_BEFORE_COOLDOWN && !(item instanceof MinigunItem)) {
	                    this.attackCoolDown = (float) random.nextInt(2, 3);
	                    this.shotsFired = 0;
	                    this.gunState = RangedGunAttackGoal.GunState.WAITING;
	                }
	            } else {
	            	this.updatePathDelay = 0;
	            }
	        } else {
	            soldier.reload();
				this.attackCoolDown = (float) random.nextInt(1, 2);
			}
	    }
	    
	    private boolean canShoot(Level level, double distanceSquared){
	        List<Soldier> soldiers = level.getEntitiesOfClass(Soldier.class, soldier.getBoundingBox().inflate(distanceSquared));

	        for (Soldier other : soldiers){
	            Vec3 vectorToSoldier = soldier.getEyePosition().subtract(other.getEyePosition()).normalize();

	            if (vectorToSoldier.dot(soldier.getLookAngle()) > 0.85)
	                return false;
	        }

	         return true;
	     }

	   private boolean canRun() {
	      return this.gunState == RangedGunAttackGoal.GunState.UNAWARE;
	   }

	   enum GunState {
	      UNAWARE,
	      NOTICING,
	      WAITING,
	      READY_TO_ATTACK;
	   }
	}

