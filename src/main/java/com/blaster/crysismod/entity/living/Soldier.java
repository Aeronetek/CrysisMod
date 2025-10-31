package com.blaster.crysismod.entity.living;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.SoldierAnimations;
import com.blaster.crysismod.entity.Navigations.OpenDoorNavigation;
import com.blaster.crysismod.entity.ai.RangedGunAttackGoal;
import com.blaster.crysismod.entity.ai.SoldierMeleeGoal;
import com.blaster.crysismod.entity.controllers.SoldierLookController;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.custom.GunItem;
import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class Soldier extends Monster {
    private static final UUID FOLLOW_DISTANCE_SNIPER_UUID = UUID.fromString("9566-9566-4402-BC1F-2EE2A276D836");
    private static final AttributeModifier FOLLOW_DISTANCE_MODIFIER_SNIPER = new AttributeModifier(
            FOLLOW_DISTANCE_SNIPER_UUID,
            "Sniper Sight Boost",
            32D,
            AttributeModifier.Operation.ADDITION
    );

    public static final double DEFAULT_FOLLOW_DISTANCE = 45;
    public static final float MELEE_DISTANCE_SQUARED = 2.5f * 2.5f;
    public static final double STALKING_DISTANCE = DEFAULT_FOLLOW_DISTANCE / 2;
    public static final float SECONDS_TILL_NOTICE_ENEMY = 1.5f;

    protected boolean // ->
            isSniper = false,
            isScoped = false,
            stoppingDownload = false,
            punching = false;

    public int ammo;

    public float noticeEnemyTime = 0.0f;

    private float targetPosCoolDown = 0;

    // random look around
    private int randomLookTimer = 0;
    private static final int MaxRandomLookTimer = 100;

    public final AnimationState // ->
            punchState = new AnimationState(),
            death1 = new AnimationState(),
            death2 = new AnimationState(),
            death3 = new AnimationState(),
            lookLeftState = new AnimationState(),
            lookRightState = new AnimationState(),
            scopeUpState = new AnimationState(),
            scopeDownState = new AnimationState(),
            shootState = new AnimationState(),
            startCancelingDownloadState = new AnimationState(),
            keepCancelingDownloadState = new AnimationState(),
            stopCancelingDownloadState = new AnimationState();

    public static final byte // ->
            PUNCH_ANIMATION_FLAG = -128,
            SHOOT_ANIMATION_FLAG = -127,
            SCOPE_UP_ANIMATION_FLAG = -126,
            SCOPE_DOWN_ANIMATION_FLAG = -125,
            DEATH_ANIMATION_FLAG = -120,
            LOOK_ANIMATION_FLAG = -119,
            START_CANCELING_DOWNLOAD_FLAG = -118,
            STOP_CANCELING_DOWNLOAD_FLAG = -117;

    public Soldier(EntityType<? extends Soldier> type, Level level) {
        super(type, level);
        this.lookControl = new SoldierLookController(this);
        this.navigation = new OpenDoorNavigation(this, level);
        this.setPersistenceRequired();
        ((GroundPathNavigation) this.getNavigation()).setCanOpenDoors(true);
        this.setPathfindingMalus(BlockPathTypes.WATER, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, -1.0F);
        this.xpReward = 10;
    }

    public static AttributeSupplier.Builder CreateAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35F)
                .add(Attributes.FOLLOW_RANGE, DEFAULT_FOLLOW_DISTANCE);
    }

    @Override
    protected void registerGoals() {

        int preference = 0;

        this.goalSelector.addGoal(preference++, new FloatGoal(this));
        this.goalSelector.addGoal(preference++, new SoldierMeleeGoal(this, 1.15f, true));
        this.goalSelector.addGoal(preference++, new RangedGunAttackGoal<>(this, 1.0D, 8.0F));
        this.goalSelector.addGoal(preference++, new RandomStrollGoal(this, 0.6D));
        this.goalSelector.addGoal(preference++, new LookAtPlayerGoal(this, Player.class, 15.0F, 1.0F));
        this.goalSelector.addGoal(preference, new LookAtPlayerGoal(this, Mob.class, 15.0F));

        int targetPreference = 1;

        this.targetSelector.addGoal(targetPreference++, (new HurtByTargetGoal(this, Soldier.class)).setAlertOthers());
        this.targetSelector.addGoal(targetPreference++, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(targetPreference, new NearestAttackableTargetGoal<>(this, Monster.class, true, (entity) -> {
            return !(entity instanceof Soldier);
        }));
        this.targetSelector.addGoal(targetPreference, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    @Override
    public void handleEntityEvent(byte flag) {
        switch (flag) {
            case PUNCH_ANIMATION_FLAG -> {
                punchState.start(this.tickCount);
                punching = true;
            }
            case SHOOT_ANIMATION_FLAG -> {
                scopeUpState.stop();
                shootState.start(this.tickCount);
            }
            case SCOPE_UP_ANIMATION_FLAG -> {
                if (!scopeUpState.isStarted()) {
                    isScoped = true;
                    scopeUpState.start(this.tickCount);
                    shootState.stop();
                    scopeDownState.stop();
                }
            }
            case SCOPE_DOWN_ANIMATION_FLAG -> {
                if (!scopeDownState.isStarted()) {
                    isScoped = false;
                    scopeUpState.stop();
                    shootState.stop();
                    scopeDownState.start(this.tickCount);
                }
            }
            case DEATH_ANIMATION_FLAG -> {
                int choice = random.nextInt(3);
                switch (choice) {
                    case 0 -> death1.start(this.tickCount);
                    case 1 -> death2.start(this.tickCount);
                    case 2 -> death3.start(this.tickCount);
                }
            }
            case LOOK_ANIMATION_FLAG -> {
                int choice = random.nextInt(2);
                switch (choice) {
                    case 0 -> {
                        lookLeftState.start(this.tickCount);
                    }
                    case 1 -> {
                        lookRightState.start(this.tickCount);
                    }
                }
            }
            case START_CANCELING_DOWNLOAD_FLAG -> {
                startCancelingDownloadState.start(this.tickCount);
            }
            case STOP_CANCELING_DOWNLOAD_FLAG -> {
                startCancelingDownloadState.stop();
                keepCancelingDownloadState.stop();
                stopCancelingDownloadState.start(this.tickCount);
            }
            default -> super.handleEntityEvent(flag);
        }
    }

    @Override
    public boolean isAlliedTo(@NotNull Entity pEntity) {
        if (super.isAlliedTo(pEntity))
            return true;
        return pEntity instanceof Soldier;
    }

    @SuppressWarnings("deprecation")
    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(@NotNull ServerLevelAccessor accessor, @NotNull DifficultyInstance instance, @NotNull MobSpawnType type,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        populateDefaultEquipmentSlots(random, instance);
        if (getMainHandItem().getItem() instanceof GunItem item)
            ammo = item.getClipSize();
        return super.finalizeSpawn(accessor, instance, type, data, tag);
    }

    @Override
    protected void populateDefaultEquipmentSlots(@NotNull RandomSource source, @NotNull DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(source, difficulty);

        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.FY71.get()));

        if (difficulty.getEffectiveDifficulty() >= Difficulty.NORMAL.ordinal()) {
            int random = source.nextInt(7);
            if (difficulty.getEffectiveDifficulty() >= Difficulty.HARD.ordinal() && (random == 0 || random == 5)) {
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.SHOTGUN.get()));
            } else if (random == 0) {
                this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.SHOTGUN.get()));
            }
        }

    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        this.punching = false;
        return super.doHurtTarget(pEntity);
    }

    @Override
    public void aiStep() {
        if (isNoAi())
            return;
        Level level = level();
        if (!level.isClientSide) {
            tickServer();
        } else { // this.level.isClientSide()
            tickClient();
        }

        super.aiStep();
    }

    public void tickClient() {
        if (stoppingDownload && startCancelingDownloadState
                .getAccumulatedTime() >= SoldierAnimations.CancelDownload.lengthInSeconds() * 1000) {
            startCancelingDownloadState.stop();
            keepCancelingDownloadState.startIfStopped(this.tickCount);
        }

        if (this.random.nextInt(24) == 0 && !this.isSilent()) {
            this.level().playLocalSound(this.getX() + 0.5D, this.getY() + 0.5D, this.getZ() + 0.5D,
                    getAmbientSound(), this.getSoundSource(), 1.0F + this.random.nextFloat(),
                    this.random.nextFloat() * 0.7F + 0.3F, false);
        }
    }

    public void tickServer() {
        LivingEntity target = getTarget();
        if (target != null) {
            this.aim(target);
        } else { // getTarget() == null
            randomLookTimer++;
            if (randomLookTimer >= MaxRandomLookTimer) {
                if (random.nextInt(10) < 3)
                    animateLookAround();
                randomLookTimer = 0;
            }
        }
        tickParachute();
    }

    @SuppressWarnings("deprecation")
    public void tickParachute() {
        // 3 is the height at which you take damage.
        // 6 is after that and gives some nice time for falling before the parachute opens
        // and don't open a parachute when dying
        if (fallDistance < 6 || deathTime != 0)
            return;

        Level level = this.level();
        BlockPos pos = getOnPos();
        boolean solid = false;
        for (int i = 1; i < 4; i++) {
            if (level.getBlockState(pos.below(i)).isSolid()) {
                solid = true;
                break;
            }
        }
        if (!solid) {
            Parachute parachute = new Parachute(level, this);
            level.addFreshEntity(parachute);
        }
    }

    @Override
    protected void tickDeath() {
        if (!this.level().isClientSide() && deathTime == 0)
            animateDeath();
        ++this.deathTime;
        if (this.deathTime >= 50 && !this.level().isClientSide() && !this.isRemoved()) {
            this.level().broadcastEntityEvent(this, (byte) 60);
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    private void setSniper(boolean sniper) {
        isSniper = true;
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.PRECISION_RIFLE.get()));
        AttributeInstance instance = this.getAttribute(Attributes.FOLLOW_RANGE);
        if (instance == null)
            return;
        if (sniper) {
            if (!instance.hasModifier(FOLLOW_DISTANCE_MODIFIER_SNIPER))
                instance.addTransientModifier(FOLLOW_DISTANCE_MODIFIER_SNIPER);
        } else {
            if (instance.hasModifier(FOLLOW_DISTANCE_MODIFIER_SNIPER))
                instance.removeModifier(FOLLOW_DISTANCE_MODIFIER_SNIPER);
        }
    }

    @Override
    public void setItemSlot(@NotNull EquipmentSlot slot, @NotNull ItemStack stack) {
        if (slot == EquipmentSlot.MAINHAND)
            if (!isSniper) {
                if (stack.getItem() instanceof GunItem item && item.isSniper())
                    setSniper(true);
            } else { // is Sniper
                if (getMainHandItem().getItem() instanceof GunItem item && item.isSniper()) // if the old item in the
                    // main hand was a sniper
                    if (!(stack.getItem() instanceof GunItem newItem && newItem.isSniper())) // and if the new one is
                        // not
                        setSniper(false);
            }
        super.setItemSlot(slot, stack);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.VILLAGER_NO;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.PLAYER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PLAYER_DEATH;
    }

    public void reload() {
        if (this.getMainHandItem().getItem() instanceof GunItem item) {
            ammo = item.getClipSize();
        }
    }

    @Override
    public @NotNull EntityDimensions getDimensions(@NotNull Pose pose) {
        if (isDeadOrDying())
            return EntityDimensions.scalable(0.6F, 0.6f);
        else
            return EntityDimensions.scalable(0.6F, 1.8F);
    }

    public void animatePunch() {
        if (isNoAi())
            return;
        if (stoppingDownload)
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(PUNCH_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animatePunch() was called from the client");
        } else {
            level().broadcastEntityEvent(this, PUNCH_ANIMATION_FLAG);
            punching = true;
        }
    }

    public void animateShoot() {
        if (isNoAi())
            return;
        if (stoppingDownload)
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(SHOOT_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateShoot() was called from the client");
        } else {
            level().broadcastEntityEvent(this, SHOOT_ANIMATION_FLAG);
        }
    }

    public void animateScopeUp() {
        if (isNoAi())
            return;
        if (stoppingDownload)
            return;
        if (isScoped)
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(SCOPE_UP_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateScopeUp() was called from the client");
        } else if (getTarget() != null && distanceToSqr(getTarget()) < MELEE_DISTANCE_SQUARED) {
            level().broadcastEntityEvent(this, SCOPE_UP_ANIMATION_FLAG);
            isScoped = true;
        }
    }

    public void animateScopeDown() {
        if (isNoAi())
            return;
        if (stoppingDownload)
            return;
        if (!isScoped)
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(SCOPE_DOWN_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateScopeDown() was called from the client");

        } else {
            level().broadcastEntityEvent(this, SCOPE_DOWN_ANIMATION_FLAG);
            isScoped = false;
        }
    }

    @Override
    public void move(@NotNull MoverType moveType, @NotNull Vec3 deltaMovement) {
        if (stoppingDownload)
            return;
        super.move(moveType, deltaMovement);
    }

    @Override
    public void setYRot(float yRot) {
        super.setYRot(yRot);
    }

    public void animateDeath() {
        if (isNoAi())
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(DEATH_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateDeath() was called from the client");
        } else {
            level().broadcastEntityEvent(this, DEATH_ANIMATION_FLAG);
        }
    }

    public void animateLookAround() {
        if (isNoAi())
            return;
        if (stoppingDownload)
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(LOOK_ANIMATION_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateLookAround() was called from the client");
        } else {
            level().broadcastEntityEvent(this, LOOK_ANIMATION_FLAG);
        }
    }

    public void animateBeginStoppingDownload() {
        if (isNoAi())
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(START_CANCELING_DOWNLOAD_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateLookAround() was called from the client");
        } else {
            level().broadcastEntityEvent(this, START_CANCELING_DOWNLOAD_FLAG);
        }
    }

    public void animateFinishStoppingDownload() {
        if (isNoAi())
            return;
        Level level = this.level();
        if (level.isClientSide) {
            handleEntityEvent(STOP_CANCELING_DOWNLOAD_FLAG);
            LogUtils.getLogger().error(
                    "Animations are meant to be run from the server but animateLookAround() was called from the client");
        } else {
            level().broadcastEntityEvent(this, STOP_CANCELING_DOWNLOAD_FLAG);
        }
    }

    public boolean isStoppingDownload() {
        return stoppingDownload;
    }

    public void setStoppingDownload(boolean stoppingDownload) {
        this.stoppingDownload = stoppingDownload;
        if (stoppingDownload)
            this.animateBeginStoppingDownload();
        else
            this.animateFinishStoppingDownload();
    }

    public void aim(LivingEntity target) {
        targetPosCoolDown += CrysisMod.getDelta();
        if (targetPosCoolDown >= 0.1f) {
            targetPosCoolDown = 0;
            this.getLookControl().setLookAt(target.getX(), target.getEyeY(), target.getZ(), 5.0F, 5.0F);
        }
    }

    public boolean isPunching() {
        if (this.level().isClientSide())
            return punchState.isStarted();
        else
            return punching;
    }
}