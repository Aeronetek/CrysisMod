package com.blaster.crysismod.entity.living;

import com.blaster.crysismod.entity.controllers.CalvinLookController;
import com.blaster.crysismod.entity.controllers.CalvinMovementController;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.monster.CaveSpider;
import net.minecraft.world.entity.monster.Silverfish;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class JungleFrogEntity extends Animal {

    private static final int MAX_EAT_TIMER = 4;

    public enum FrogEasterEggs {
        None,
        Calvin
    }

    public static final byte HURT_ANIMATION_KEY = 2;

    public static final double EAT_RANGE_MAXIMUM = 2;

    private static final EntityDataAccessor<Integer> EasterEggs = SynchedEntityData.defineId(JungleFrogEntity.class, EntityDataSerializers.INT);
    public AnimationState swimAnimationState = new AnimationState();
    public AnimationState idlePoseAnimationState = new AnimationState();
    public AnimationState swimmingPoseAnimationState = new AnimationState();
    public AnimationState hurtAnimationState = new AnimationState();
    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState deathAnimationState = new AnimationState();
    public AnimationState jumpAnimationState = new AnimationState();
    public AnimationState landAnimationState = new AnimationState();
    public AnimationState croakAnimationState = new AnimationState();
    public AnimationState tongueAnimationState = new AnimationState();
    public AnimationState calvinAnimationState = new AnimationState();
    public AnimationState grabbedAnimationState = new AnimationState();
    private int jumpTicks;
    private int jumpDuration;
    private boolean wasOnGround;
    private int jumpDelayTicks;

    boolean eating = false;
    int eatTimer = 0;

    public JungleFrogEntity(@NotNull EntityType<? extends Animal> jungleFrog, @NotNull Level level) {
        super(jungleFrog, level);
        this.setPathfindingMalus(BlockPathTypes.WATER, 4.0F);
        this.setPathfindingMalus(BlockPathTypes.TRAPDOOR, -1.0F);
        this.setMaxUpStep(1.0F);
        this.moveControl = new CalvinMovementController(this);
        this.lookControl = new CalvinLookController(this);
    }

    public static AttributeSupplier.Builder CreateAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 8.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.15D)
                .add(Attributes.ATTACK_DAMAGE, 0.1D);
    }

    @Override
    public void aiStep() {
        if (!this.level().isClientSide) {
            LivingEntity target = this.getTarget();

            if (target != null) {
                if (this.eating)
                    this.updateEating(target);
                else
                    this.updateAttack(target);
            }
        }
        super.aiStep();
    }

    private void updateEating(@NotNull LivingEntity target) {
        if (this.eatTimer++ >= JungleFrogEntity.MAX_EAT_TIMER) {
            target.discard();
            this.eating = false;
        }
    }

    private void updateAttack(@NotNull LivingEntity target) {

        if (!this.isLeashed()) {
            if (this.distanceTo(target) < EAT_RANGE_MAXIMUM) {
                this.doHurtTarget(target);
            }
        }
    }

    @Override
    public void push(@NotNull Entity pEntity) {}

    @Override
    public void push(double pX, double pY, double pZ) {}

    public void addAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        compoundTag.putInt("Calvin", getEasterEgg().ordinal());
    }

    public void readAdditionalSaveData(@NotNull CompoundTag compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        this.setEasterEgg(FrogEasterEggs.values()[compoundTag.getInt("Calvin")]);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(EasterEggs, FrogEasterEggs.None.ordinal());
    }

    public FrogEasterEggs getEasterEgg() {
        return FrogEasterEggs.values()[this.entityData.get(EasterEggs)];
    }

    public void setEasterEgg(FrogEasterEggs easterEgg) {
        this.entityData.set(EasterEggs, easterEgg.ordinal());
    }

    protected int getJumpDelay() {
        return this.random.nextInt(20) + 10;

    }

    protected float getJumpPower() {
        return 0.42F * this.getBlockJumpFactor() + this.getJumpBoostPower();
    }

    protected void jumpFromGround() {
        Vec3 vec3 = this.getDeltaMovement();
        this.setDeltaMovement(vec3.x, this.getJumpPower(), vec3.z);
        this.hasImpulse = true;
        this.level().broadcastEntityEvent(this, (byte) 92);
    }


    @Override
    public @NotNull InteractionResult mobInteract(Player player, @NotNull InteractionHand interactionHand) {
        ItemStack itemstack = player.getItemInHand(interactionHand);
        if (itemstack.is(Items.BOOK) && getEasterEgg() != FrogEasterEggs.Calvin) {
            this.setEasterEgg(FrogEasterEggs.Calvin);
            this.setPersistenceRequired();
            float pitch = 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F;
            this.playSound(SoundEvents.METAL_HIT, 1.0F, pitch);
            itemstack.shrink(1);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        if (player.getItemBySlot(EquipmentSlot.MAINHAND).isEmpty() && this.getEasterEgg() == FrogEasterEggs.Calvin) {
            player.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOOK));
            this.setEasterEgg(FrogEasterEggs.None);
            float pitch = 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F;
            this.playSound(SoundEvents.METAL_HIT, 1.0F, pitch);
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean canDrownInFluidType(FluidType type) {
        return false;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (super.hurt(source, amount)) {
            level().broadcastEntityEvent(this, HURT_ANIMATION_KEY);
            return true;
        }
        return false;
    }

    @Override
    public boolean doHurtTarget(Entity entity) {
        Level level = entity.level();

        if (entity.isAlive() && getEasterEgg() == FrogEasterEggs.None) {
            level.broadcastEntityEvent(this, (byte) 4);

            Vec3 directionTo = entity.position().vectorTo(this.position());
            entity.setDeltaMovement(directionTo.normalize().scale(0.75D));
            this.playSound(SoundEvents.FROG_TONGUE);
            this.heal(2);

            this.eatTimer = 0;
            this.eating = true;
        }
        return false;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new TryFindWaterGoal(this));
        this.goalSelector.addGoal(0, new PanicGoal(this, 1.0F));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(3, new JungleFrogEntity.jungleFrogRandomDirectionGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Bee.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, CaveSpider.class, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Silverfish.class, true));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Frog.class, true));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, false));
        super.registerGoals();
    }

    protected float getSoundVolume() {
        return 2.0F;
    }

    @javax.annotation.Nullable
    protected SoundEvent getAmbientSound() {
        return SoundEvents.FROG_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.FROG_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSource) {
        return SoundEvents.FROG_HURT;
    }

    public void handleEntityEvent(byte key) {
        if (key == HURT_ANIMATION_KEY) {
            this.hurtAnimationState.start(this.tickCount);
        } else if (key == 4) {
            this.tongueAnimationState.start(this.tickCount);
        } else if (key == 92) {
            this.jumpAnimationState.start(this.tickCount);
        } else if (onGround()) {
//            this.jumpAnimationState.stop();
            this.landAnimationState.start(this.tickCount);
        }
        super.handleEntityEvent(key);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel p_146743_, @NotNull AgeableMob p_146744_) {
        return null;
    }

    @Override
    public boolean isInvulnerableTo(@NotNull DamageSource src) {
        return src == damageSources().fall() ||
                super.isInvulnerableTo(src);
    }

    public void tick() {
        if (this.level().isClientSide()) {
            this.deathAnimationState.animateWhen(this.isDeadOrDying(), this.tickCount);
            this.swimmingPoseAnimationState.animateWhen(this.isInWater(), this.tickCount);
            this.idlePoseAnimationState.start(this.tickCount);
            this.idleAnimationState.animateWhen(this.isAlive(), this.tickCount);
            this.calvinAnimationState.animateWhen(this.getEasterEgg() == FrogEasterEggs.Calvin, this.tickCount);
            this.croakAnimationState.animateWhen(this.isAlive() && !isAggressive(), this.tickCount);
        }
        super.tick();
    }

    static class JungleFrogMoveControl extends MoveControl {
        private final JungleFrogEntity jungleFrog;
        private float yRot;
        private int jumpDelay;
        private boolean isAggressive;

        public JungleFrogMoveControl(JungleFrogEntity frog) {
            super(frog);
            this.jungleFrog = frog;
            this.yRot = 180.0F * frog.getYRot() / (float) Math.PI;
        }

        public void setDirection(float yRot, boolean isAggressive) {
            this.yRot = yRot;
            this.isAggressive = isAggressive;
        }

        public void tick() {
            this.mob.setYRot(this.rotlerp(this.mob.getYRot(), this.yRot, 90.0F));
            this.mob.yHeadRot = this.mob.getYRot();
            this.mob.yBodyRot = this.mob.getYRot();
            if (this.operation != MoveControl.Operation.MOVE_TO) {
                this.mob.setZza(0.0F);
            } else {
                this.operation = MoveControl.Operation.WAIT;
                if (this.mob.onGround()) {
                    this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                    if (this.jumpDelay-- <= 0) {
                        this.jumpDelay = this.jungleFrog.getJumpDelay();
                        if (this.isAggressive) {
                            this.jumpDelay /= 3;
                        }

                        this.jungleFrog.getJumpControl().jump();
                    } else {
                        this.jungleFrog.xxa = 0.0F;
                        this.jungleFrog.zza = 0.0F;
                        this.mob.setSpeed(0.0F);
                    }
                } else {
                    this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                }

            }
        }
    }

    static class jungleFrogRandomDirectionGoal extends Goal {
        private final JungleFrogEntity jungleFrog;
        private float chosenDegrees;
        private int nextRandomizeTime;

        public jungleFrogRandomDirectionGoal(JungleFrogEntity p_33679_) {
            this.jungleFrog = p_33679_;
            this.setFlags(EnumSet.of(Goal.Flag.LOOK));
        }

        public boolean canUse() {
            return this.jungleFrog.getTarget() == null && (this.jungleFrog.onGround() || this.jungleFrog.isInWater() || this.jungleFrog.isInLava() || this.jungleFrog.hasEffect(MobEffects.LEVITATION)) && this.jungleFrog.getMoveControl() instanceof JungleFrogEntity.JungleFrogMoveControl;
        }

        public void tick() {
            if (--this.nextRandomizeTime <= 0) {
                this.nextRandomizeTime = this.adjustedTickDelay(40 + this.jungleFrog.getRandom().nextInt(60));
                this.chosenDegrees = (float) this.jungleFrog.getRandom().nextInt(360);
            }

            MoveControl movecontrol = this.jungleFrog.getMoveControl();
            if (movecontrol instanceof JungleFrogEntity.JungleFrogMoveControl jungleFrog$jungleFrogmovecontrol) {
                jungleFrog$jungleFrogmovecontrol.setDirection(this.chosenDegrees, false);
            }

        }
    }
}