package com.blaster.crysismod.entity.living;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.ai.ChangeSuitModeGoal;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.UUID;

public class NanoSoldier extends Soldier {
    private static final UUID MAXIMUM_STRENGTH_ATTACK_BOOST_UUID = UUID.fromString("BC1F-9566-4402-BC1F-2EE2A276D836");
    private static final AttributeModifier MAXIMUM_STRENGTH_ATTACK_BOOST = new AttributeModifier(MAXIMUM_STRENGTH_ATTACK_BOOST_UUID, "Maximum Strength Damage Boost", 16D, AttributeModifier.Operation.ADDITION);
    private static final UUID MAXIMUM_STRENGTH_KNOCKBACK_BOOST_UUID = UUID.fromString("BC2F-1566-3402-BC5F-2EE28206D036");
    private static final AttributeModifier MAXIMUM_STRENGTH_KNOCKBACK_BOOST = new AttributeModifier(MAXIMUM_STRENGTH_KNOCKBACK_BOOST_UUID, "Maximum Strength Knockback Boost", 8, AttributeModifier.Operation.ADDITION);
    private static final UUID MAXIMUM_STRENGTH_JUMP_BOOST_UUID = UUID.fromString("BA5F-9506-4402-BC1F-2EE2A256D826");
    private static final AttributeModifier MAXIMUM_STRENGTH_JUMP_BOOST = new AttributeModifier(MAXIMUM_STRENGTH_JUMP_BOOST_UUID, "Maximum Strength Damage Boost", 3.5D, AttributeModifier.Operation.MULTIPLY_BASE);

    private static final EntityDataAccessor<Float> ENERGY = SynchedEntityData.defineId(NanoSoldier.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> SUIT_MODE = SynchedEntityData.defineId(NanoSoldier.class, EntityDataSerializers.INT);

    private static final byte HURT_BLOCKED_FLAG = (byte) -106;

    public static final float MAX_CLOAK_TICK = 0.1f;


    private float cloakTick;
    private float energyReloadCooldown;


    public NanoSoldier(EntityType<? extends Soldier> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(ENERGY, 100f);
        this.entityData.define(SUIT_MODE, 0);
        super.defineSynchedData();
    }

    // Attributes
    public static AttributeSupplier.Builder CreateAttributes() {
        return Soldier.CreateAttributes().add(Attributes.ARMOR, 20);
    }
    // Extra Goals
    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(2, new ChangeSuitModeGoal(this));
    }

    @Override
    public void handleEntityEvent(byte flag) {
        if (flag == HURT_BLOCKED_FLAG) {
            this.hurtDuration = 10;
            this.hurtTime = this.hurtDuration;
        } else {
            super.handleEntityEvent(flag);
        }
    }

    // Give Them Personalized Guns
    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor accessor, DifficultyInstance instance, MobSpawnType type, @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        RandomSource source = accessor.getRandom();
        populateDefaultEquipmentSlots(source, instance);
        return super.finalizeSpawn(accessor, instance, type, data, tag);
    }
    @Override
    protected void populateDefaultEquipmentSlots(RandomSource source, DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(source, difficulty);
        int random = source.nextInt(6);
        if (random == 0 || random == 1) {
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.SHOTGUN.get()));
        }
        else if (random == 3){
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.GAUSS_RIFLE.get()));
        }
        else {
            this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(ModItems.MINIGUN.get()));
        }
    }

    // If Armor Mode is active we want to defend the soldier from damage
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (getSuitMode() == SuitMode.MAXIMUM_ARMOR) {
            final float damageToEnergyMultiplier = 5;
            final float damageToEnergy = amount * damageToEnergyMultiplier;
            if (getEnergy() >= damageToEnergy) {
                setEnergy(getEnergy() - damageToEnergy);
                this.energyReloadCooldown = 3.0f;
                level().playSound(null, this, SoundEvents.IRON_GOLEM_HURT, SoundSource.HOSTILE, 30f, 1f);
                level().broadcastEntityEvent(this, NanoSoldier.HURT_BLOCKED_FLAG);
                this.hurtDuration = 10;
                this.hurtTime = this.hurtDuration;
                return false;
            } else {
                float newAmount = Math.max(0, amount - getEnergy() / damageToEnergyMultiplier);
                return super.hurt(source, newAmount);
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    public void aiStep() {
        tickSuitModes();
        tickEnergyReload();
        super.aiStep();
    }

    private void tickEnergyReload() {
        if (energyReloadCooldown <= 0){
            if (getEnergy() < 100) {
                gainEnergy(1);
                energyReloadCooldown = 0.1f;
            }
        }
        else {
            energyReloadCooldown -= CrysisMod.getDelta();
        }
    }
    private void tickSuitModes() {
        // Cloak
        if (getSuitMode() == SuitMode.CLOAK_ENGAGED){
            if (cloakTick > 0) {
                cloakTick -= CrysisMod.getDelta();
            } else {
                cloakTick = NanoSoldier.MAX_CLOAK_TICK;
                useEnergy(1);
            }
        }
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity entity) {
        super.doHurtTarget(entity);
        if (getSuitMode() == SuitMode.MAXIMUM_STRENGTH){
            useEnergy(20);
        }
        return super.doHurtTarget(entity);
    }


    public SuitMode getSuitMode(){
       return SuitMode.translateModeFromInt(entityData.get(SUIT_MODE));
    }

    public void setSuitMode(SuitMode suitMode) {
        SuitMode oldMode = getSuitMode();
        if (oldMode == suitMode)
            return;
        if (suitMode == SuitMode.CLOAK_ENGAGED) {
            cloakTick = NanoSoldier.MAX_CLOAK_TICK;
        } else if (suitMode == SuitMode.MAXIMUM_STRENGTH) {
            this.enableStrengthBuffs();
        } else if (oldMode == SuitMode.MAXIMUM_STRENGTH) {
            this.disableStrengthBuffs();
        }
        entityData.set(SUIT_MODE, SuitMode.translateModeToInt(suitMode));
    }

    private void enableStrengthBuffs() {
        AttributeInstance attack = getAttribute(Attributes.ATTACK_DAMAGE); {
            if (attack != null)
                if (!attack.hasModifier(MAXIMUM_STRENGTH_ATTACK_BOOST))
                    attack.addTransientModifier(MAXIMUM_STRENGTH_ATTACK_BOOST);
        }
        AttributeInstance knockback = getAttribute(Attributes.ATTACK_KNOCKBACK); {
            if (knockback != null)
                if (!knockback.hasModifier(MAXIMUM_STRENGTH_KNOCKBACK_BOOST))
                    knockback.addTransientModifier(MAXIMUM_STRENGTH_KNOCKBACK_BOOST);
        }
        AttributeInstance jump = getAttribute(Attributes.JUMP_STRENGTH); {
            if (jump != null) {
                if (!jump.hasModifier(MAXIMUM_STRENGTH_JUMP_BOOST))
                    jump.addTransientModifier(MAXIMUM_STRENGTH_JUMP_BOOST);
            }
        }
    }

    private void disableStrengthBuffs() {
        AttributeInstance attack = getAttribute(Attributes.ATTACK_DAMAGE);
        if (attack != null)
            if (attack.hasModifier(MAXIMUM_STRENGTH_ATTACK_BOOST))
                attack.removeModifier(MAXIMUM_STRENGTH_ATTACK_BOOST);
        AttributeInstance knockback = getAttribute(Attributes.ATTACK_KNOCKBACK);
        if (knockback != null)
            if (knockback.hasModifier(MAXIMUM_STRENGTH_KNOCKBACK_BOOST))
                knockback.removeModifier(MAXIMUM_STRENGTH_KNOCKBACK_BOOST);
        AttributeInstance jump = getAttribute(Attributes.JUMP_STRENGTH);
        if (jump != null) {
            if (jump.hasModifier(MAXIMUM_STRENGTH_JUMP_BOOST))
                jump.removeModifier(MAXIMUM_STRENGTH_JUMP_BOOST);
        }
    }

    protected float getEnergy(){
        return this.entityData.get(ENERGY);
    }
    protected void setEnergy(float energy) {
        this.entityData.set(ENERGY, energy);
    }
    protected void useEnergy(float amount) {
        this.energyReloadCooldown = NanosuitUtilities.RECHARGE_TIMER_MAX_VALUE;
        this.entityData.set(ENERGY, Math.max(getEnergy()-amount, 0));
    }
    protected void gainEnergy(float amount) {
        this.entityData.set(ENERGY, Math.min(getEnergy()+amount, 100));
    }

    public int getOverlayAlpha() {
    	SuitMode mode = getSuitMode();
        if (mode == SuitMode.CLOAK_ENGAGED || mode == SuitMode.NULL)
            return 0;
        else if (mode == SuitMode.MAXIMUM_ARMOR) {
            if (this.hurtTime == 0)
                return 0;
            else if (this.hurtTime == this.hurtDuration) { // make it last longer
                this.hurtDuration *= 2; // increase the duration
                this.hurtDuration += 1; // make sure the duration is one greater than the hurt time because otherwise we would be back here next call
                this.hurtTime *= 2; // then increase the hurt time
            }
            if (this.hurtDuration == 0)
                return 0;
            return (int)(((float) this.hurtTime / (float) this.hurtDuration) * 255);
        } else {
            // (255*0.5) == (half opacity) +
            // (cos(tickCount*0.15) == -1 -> 1); { we multiply tickCount by 0.15 to slow down the oscillation }.
            // (-1 -> 1) + 1 == (0 -> 2)
            // (0 -> 2) * 0.25 == (0 -> 0.5)
            // (0 -> 0.5) * 255 == (0 -> halfOpacity)
            // finally (half opacity) + (0 -> halfOpacity) == (halfOpacity -> fullOpacity)
            return (int) ((255*0.5) + ((Math.cos(this.tickCount*0.15)+1)*0.25*255));
        }
    }
    public Color getOverlayColor() {
    	SuitMode mode = getSuitMode();
        return new Color(
            mode.getThemeColor().getRed(),
            mode.getThemeColor().getGreen(),
            mode.getThemeColor().getBlue(),
            this.getOverlayAlpha()
        );
    }

}
