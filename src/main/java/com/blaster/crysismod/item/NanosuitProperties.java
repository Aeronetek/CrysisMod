package com.blaster.crysismod.item;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitCallbacks;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.Item;

import java.awt.*;
import java.util.ArrayList;

public class NanosuitProperties extends Item.Properties {

    private float strengthDamage = 20f, jumpHeight = 2f, movementSpeed = 1.7f, swimSpeed = 1.7f, mineSpeed = 1.7f, attackSpeed = 1.7f, speedEnergyDrain = 0.3f , cloakDrain = 2f, armorDrain = 0.0f;

    private float damageToEnergyMultiplier = 5, jumpEnergyDrain = 20, strengthAttackDrain = 35;
    private float maxRechargeTimer = 1;
    private float rechargePerSecond = (100.f / 6.f);

    private Color themeColor = new Color(189, 233, 158, 255);
    private Color selectionColor = new Color(195, 218, 48, 255);
    private SuitMode defaultSuitMode = SuitMode.MAXIMUM_ARMOR;
    private SuitMode[] energyDependantModes = {SuitMode.CLOAK_ENGAGED};
    private SuitMode[] allowedModes = {SuitMode.MAXIMUM_ARMOR,  SuitMode.MAXIMUM_SPEED, SuitMode.MAXIMUM_STRENGTH, SuitMode.CLOAK_ENGAGED};
    private ArrayList<NanosuitHudElement> hudElements;

    private NanosuitCallbacks.HurtServer hurtServerCallback = null;
    private NanosuitCallbacks.Tick tickServerCallback = null;
    private NanosuitCallbacks.Tick tickClientCallback = null;

    public NanosuitProperties(){
        this.hudElements = new ArrayList<>();
    }

    public NanosuitProperties(NanosuitProperties other){

        this.copyFrom(other);

    }

    public NanosuitProperties copyFrom(NanosuitProperties other){
        this.strengthDamage = other.strengthDamage;
        this.jumpHeight = other.jumpHeight;

        this.movementSpeed = other.movementSpeed;
        this.swimSpeed = other.swimSpeed;
        this.attackSpeed = other.attackSpeed;
        this.mineSpeed = other.mineSpeed;

        this.speedEnergyDrain = other.speedEnergyDrain;

        this.cloakDrain = other.cloakDrain;
        this.armorDrain = other.armorDrain;

        this.damageToEnergyMultiplier = other.damageToEnergyMultiplier;
        this.jumpEnergyDrain = other.jumpEnergyDrain;
        this.strengthAttackDrain = other.strengthAttackDrain;

        this.themeColor = other.themeColor;
        this.selectionColor = other.selectionColor;
        this.defaultSuitMode = other.defaultSuitMode;
        this.energyDependantModes = other.energyDependantModes;
        this.allowedModes = other.allowedModes;
        this.hudElements = other.hudElements;

        this.hurtServerCallback = other.hurtServerCallback;
        this.tickServerCallback = other.tickServerCallback;
        this.tickClientCallback = other.tickClientCallback;

        return this;
    }

    public NanosuitProperties strengthDamage(float damage) {
        this.strengthDamage = damage;
        return this;
    }

    public NanosuitProperties rechargePerSecond(float rechargeTime) {
        this.rechargePerSecond = rechargeTime;
        return this;
    }
    public NanosuitProperties maxRechargeTimer(float maxRechargeTimer) {
        this.maxRechargeTimer = maxRechargeTimer;
        return this;
    }

    public NanosuitProperties jumpHeight(float jumpHeight) {
        this.jumpHeight = jumpHeight;
        return this;
    }

    public NanosuitProperties movementSpeed(float speed) {
        this.movementSpeed = speed;
        return this;
    }

    public NanosuitProperties swimSpeed(float swimSpeed) {
        this.swimSpeed = swimSpeed;
        return this;
    }

    public NanosuitProperties mineSpeed(float mineSpeed) {
        this.mineSpeed = mineSpeed;
        return this;
    }

    public NanosuitProperties attackSpeed(float attackSpeed) {
        this.attackSpeed = attackSpeed;
        return this;
    }

    public NanosuitProperties damageToEnergyMultiplier(float damageToEnergyMultiplier) {
        this.damageToEnergyMultiplier = damageToEnergyMultiplier;
        return this;
    }

    public NanosuitProperties speedDrain(float speedEnergyDrain) {
        this.speedEnergyDrain = speedEnergyDrain;
        return this;
    }

    public NanosuitProperties jumpEnergyDrain(int jumpEnergyDrain) {
        this.jumpEnergyDrain = jumpEnergyDrain;
        return this;
    }

    public NanosuitProperties strengthAttackDrain(float strengthAttackDrain) {
        this.strengthAttackDrain = strengthAttackDrain;
        return this;
    }

    public NanosuitProperties cloakDrain(float cloakDrain) {
        this.cloakDrain = cloakDrain;
        return this;
    }
    public NanosuitProperties armorDrain(float armorDrain) {
        this.armorDrain = armorDrain;
        return this;
    }

    public NanosuitProperties defaultSuitMode(SuitMode defaultSuitMode) {
        this.defaultSuitMode = defaultSuitMode;
        return this;
    }
    public NanosuitProperties energyDependantModes(SuitMode... modes){
        this.energyDependantModes = modes;
        return this;
    }
    public NanosuitProperties allowedModes(SuitMode... modes){
        this.allowedModes = modes;
        return this;
    }
    public NanosuitProperties hudElements(NanosuitHudElement... hudElements){
        for (NanosuitHudElement element : hudElements)
            if (element != null)
                this.hudElements.add(element);
        return this;
    }
    public NanosuitProperties themeColor(Color themeColor){
        this.themeColor = themeColor;
        return this;
    }
    public NanosuitProperties selectionColor(Color selectionColor){
        this.selectionColor = selectionColor;
        return this;
    }

    public float onHurtServer(Nanosuit pSuit, DamageSource pSource, float pAmount) {
        if (this.hurtServerCallback != null)
            return this.hurtServerCallback.onHurtServer(pSuit, pSource, pAmount);
        return pAmount;
    }

    public void onTickServer(Nanosuit pSuit) {
        if (this.tickServerCallback != null)
            this.tickServerCallback.onTick(pSuit);
    }

    public void onTickClient(Nanosuit pSuit) {
        if (this.tickClientCallback != null)
            this.tickClientCallback.onTick(pSuit);
    }

    public float getStrengthDamage() {
        return strengthDamage;
    }

    public float getJumpHeight() {
        return jumpHeight;
    }

    public float getMovementSpeed() {
        return movementSpeed;
    }

    public float getSwimSpeed() {
        return swimSpeed;
    }

    public float getMineSpeed() {
        return mineSpeed;
    }

    public float getAttackSpeed() {
        return attackSpeed;
    }

    public float getDamageToEnergyMultiplier() {
        return damageToEnergyMultiplier;
    }

    public float getSpeedDrain() {
        return speedEnergyDrain;
    }

    public float getJumpEnergyDrain() {
        return jumpEnergyDrain;
    }

    public float getStrengthAttackDrain() {
        return strengthAttackDrain;
    }

    public float getCloakDrain() {
        return cloakDrain;
    }
    public float getArmorDrain() {
        return armorDrain;
    }
    public SuitMode getDefaultSuitMode() {
        return defaultSuitMode;
    }

    public SuitMode[] getEnergyDependantModes() {
        return energyDependantModes;
    }
    public SuitMode[] getAllowedModes() {
        return allowedModes;
    }
    public ArrayList<NanosuitHudElement> getHudElements() {
        return hudElements;
    }

    public Color getThemeColor() {
        return themeColor;
    }

    public Color getSelectionColor() {
        return selectionColor;
    }

    public NanosuitProperties upgrade(NanosuitUpgrade[] upgrades, byte[] unlockStatus) {
        for (int i = 0; i < upgrades.length; i++) {

            NanosuitUpgrade upgrade = upgrades[i];

            if (unlockStatus[i] != Nanosuit.UPGRADE_ENABLED)
                continue;

            this.strengthDamage *= upgrade.getStrengthDamage();
            this.jumpHeight *= upgrade.getJumpHeight();
            this.movementSpeed *= upgrade.getMovementSpeed();
            this.swimSpeed *= upgrade.getSwimSpeed();
            this.mineSpeed *= upgrade.getMineSpeed();
            this.attackSpeed *= upgrade.getAttackSpeed();
            this.speedEnergyDrain *= upgrade.getSpeedDrain();
            this.cloakDrain *= upgrade.getCloakDrain();
            this.armorDrain *= upgrade.getArmorDrain();
            this.damageToEnergyMultiplier *= upgrade.getDamageToEnergyMultiplier();
            this.jumpEnergyDrain *= upgrade.getJumpEnergyDrain();
            this.strengthAttackDrain *= upgrade.getStrengthAttackDrain();

            NanosuitCallbacks.HurtCallback hurtCallback = upgrade.onHurtServer();
            if (hurtCallback != null) {
                if (this.hurtServerCallback == null) {
                    this.hurtServerCallback = new NanosuitCallbacks.HurtServer(hurtCallback);
                } else {
                    NanosuitCallbacks.HurtServer other = this.hurtServerCallback;
                    while (other.next != null)
                        other = other.next;
                    other.next = new NanosuitCallbacks.HurtServer(hurtCallback);
                }
            }

            NanosuitCallbacks.TickCallback serverTickCallback = upgrade.tickServer();
            if (serverTickCallback != null) {
                if (this.tickServerCallback == null) {
                    this.tickServerCallback = new NanosuitCallbacks.Tick(serverTickCallback);
                } else {
                    NanosuitCallbacks.Tick other = this.tickServerCallback;
                    while (other.next != null)
                        other = other.next;
                    other.next = new NanosuitCallbacks.Tick(serverTickCallback);
                }
            }

            NanosuitCallbacks.TickCallback clientTickCallback = upgrade.tickClient();
            if (clientTickCallback != null) {
                if (this.tickClientCallback == null) {
                    this.tickClientCallback = new NanosuitCallbacks.Tick(clientTickCallback);
                } else {
                    NanosuitCallbacks.Tick other = this.tickClientCallback;
                    while (other.next != null)
                        other = other.next;
                    other.next = new NanosuitCallbacks.Tick(clientTickCallback);
                }
            }

        }
        return this;
    }

    public float getMaxRechargeTimer() {
        return maxRechargeTimer;
    }

    public float getRechargePerSecond() {
        return rechargePerSecond;
    }
}
