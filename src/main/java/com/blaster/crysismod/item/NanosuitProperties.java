package com.blaster.crysismod.item;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;

import java.awt.*;
import java.util.ArrayList;

public class NanosuitProperties extends Item.Properties {

    private float strengthDamage = 20f, jumpHeight = 2f, speed = 1.7f, speedEnergyDrain = 0.3f , cloakDrain = 2f, armorDrain = 0.0f;

    private float damageToEnergyMultiplier = 5, jumpEnergyDrain = 20, strengthAttackDrain = 35;

    private Color themeColor = new Color(189, 233, 158, 255);
    private Color selectionColor = new Color(195, 218, 48, 255);
    private SuitMode defaultSuitMode = SuitMode.MAXIMUM_ARMOR;
    private SuitMode[] energyDependantModes = {SuitMode.CLOAK_ENGAGED};
    private SuitMode[] allowedModes = {SuitMode.MAXIMUM_ARMOR,  SuitMode.MAXIMUM_SPEED, SuitMode.MAXIMUM_STRENGTH, SuitMode.CLOAK_ENGAGED};
    private ArrayList<NanosuitHudElement> hudElements;

    public NanosuitProperties(){
        this.hudElements = new ArrayList<>();
    }

    public NanosuitProperties(NanosuitProperties other){

        this.copyFrom(other);

    }

    public NanosuitProperties copyFrom(NanosuitProperties other){
        this.strengthDamage = other.strengthDamage;
        this.jumpHeight = other.jumpHeight;
        this.speed = other.speed;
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
        return this;
    }

    public NanosuitProperties strengthDamage(float damage) {
        this.strengthDamage = damage;
        return this;
    }

    public NanosuitProperties jumpHeight(float jumpHeight) {
        this.jumpHeight = jumpHeight;
        return this;
    }

    public NanosuitProperties speed(float speed) {
        this.speed = speed;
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

    public float getStrengthDamage() {
        return strengthDamage;
    }

    public float getJumpHeight() {
        return jumpHeight;
    }

    public float getSpeed() {
        return speed;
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

    public void serialize(CompoundTag tag){
        tag.putFloat("damageToEnergyMultiplier", damageToEnergyMultiplier);
        tag.putFloat("strengthAttackDrain", strengthAttackDrain);
        tag.putFloat("speedEnergyDrain", speedEnergyDrain);
        tag.putFloat("jumpEnergyDrain", jumpEnergyDrain);
        tag.putFloat("strengthDamage", strengthDamage);
        tag.putFloat("jumpHeight", jumpHeight);
        tag.putFloat("cloakDrain", cloakDrain);
        tag.putFloat("armorDrain", armorDrain);
        tag.putFloat("speed", speed);
    }
    public void deserialize(CompoundTag tag){
        damageToEnergyMultiplier = tag.getFloat("damageToEnergyMultiplier");
        strengthAttackDrain = tag.getFloat("strengthAttackDrain");
        speedEnergyDrain = tag.getFloat("speedEnergyDrain");
        jumpEnergyDrain = tag.getFloat("jumpEnergyDrain");
        strengthDamage = tag.getFloat("strengthDamage");
        jumpHeight = tag.getFloat("jumpHeight");
        cloakDrain = tag.getFloat("cloakDrain");
        armorDrain = tag.getFloat("armorDrain");
        speed = tag.getFloat("speed");
    }

    public NanosuitProperties upgrade(NanoSuitUpgrade[] upgrades, byte[] unlockStatus) {
        for (int i = 0; i < upgrades.length; i++) {

            NanoSuitUpgrade upgrade = upgrades[i];

            if (unlockStatus[i] == Nanosuit.UPGRADE_LOCKED)
                break;
            if (unlockStatus[i] != Nanosuit.UPGRADE_ENABLED)
                continue;

            this.strengthDamage *= upgrade.getStrengthDamage();
            this.jumpHeight *= upgrade.getJumpHeight();
            this.speed *= upgrade.getSpeed();
            this.speedEnergyDrain *= upgrade.getSpeedDrain();
            this.cloakDrain *= upgrade.getCloakDrain();
            this.armorDrain *= upgrade.getArmorDrain();
            this.damageToEnergyMultiplier *= upgrade.getDamageToEnergyMultiplier();
            this.jumpEnergyDrain *= upgrade.getJumpEnergyDrain();
            this.strengthAttackDrain *= upgrade.getStrengthAttackDrain();

        }
        return this;
    }
}
