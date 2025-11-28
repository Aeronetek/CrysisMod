package com.blaster.crysismod.item;

import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.sound.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

public class GunProperties extends Item.Properties {

    private float gunDamage = 4.5f, critDamage = 1.5f, projectileSpeed = 1.0f, recoil = 7.0f;

    private Vec3 scopedUpTranslation = Vec3.ZERO;

    private float cooldown = 0.1f;
    private int fallTime = 10, clipSize = 30;

    private SoundEvent fireSound = ModSounds.MACHINE_GUN_SHOOT.get();

    private GunType gunType = GunType.PISTOL;

    public enum GunType {
        PISTOL, RIFLE, MACHINE_GUN, MISSILE_LAUNCHER, SNIPER
    }

    public GunProperties gunDamage(float damage){
        this.gunDamage = damage;
        return this;
    }
    public GunProperties critDamage(float critDamage){
        this.critDamage = critDamage;
        return this;
    }
    public GunProperties projectileSpeed(float speed){
        this.projectileSpeed = speed;
        return this;
    }
    public GunProperties scopingX(float translation){
        this.scopedUpTranslation = new Vec3(translation, scopedUpTranslation.y, scopedUpTranslation.z);
        return this;
    }
    public GunProperties scopingY(float translation){
        this.scopedUpTranslation = new Vec3(scopedUpTranslation.x, translation, scopedUpTranslation.z);
        return this;
    }
    public GunProperties scopingZ(float translation){
        this.scopedUpTranslation = new Vec3(scopedUpTranslation.x, scopedUpTranslation.y, translation);
        return this;
    }
    public GunProperties cooldown(float cooldown){
        this.cooldown = cooldown;
        return this;
    }
    public GunProperties roundsPerMinute(float roundsPerMinute){
        this.cooldown = 1 / roundsPerMinute / 60.0f;
        return this;
    }
    public GunProperties roundsPerSecond(float roundsPerSecond){
        this.cooldown = 1 / roundsPerSecond;
        return this;
    }
    public GunProperties fallTime(int fallTime){
        this.fallTime = fallTime;
        return this;
    }
    public GunProperties clipSize(int clipSize){
        this.clipSize = clipSize;
        return this;
    }
    public GunProperties fireSound(SoundEvent fireSound){
        this.fireSound = fireSound;
        return this;
    }
    public GunProperties type(GunType type){
        this.gunType = type;
        return this;
    }
    public GunProperties recoil(float recoil){
        this.recoil = recoil;
        return this;
    }

    public float getGunDamage() {
        return gunDamage;
    }

    public float getCritDamage() {
        return critDamage;
    }

    public float getProjectileSpeed() {
        return projectileSpeed;
    }

    public Vec3 getScopingTranslation() {
        return scopedUpTranslation;
    }

    public float getCooldown() {
        return cooldown;
    }

    public int getFallTime() {
        return fallTime;
    }

    public int getClipSize() {
        return clipSize;
    }

    public SoundEvent getFireSound() {
        return fireSound;
    }

    public GunType getGunType() {
        return gunType;
    }

    public float getRecoil() {
        return recoil;
    }

}

