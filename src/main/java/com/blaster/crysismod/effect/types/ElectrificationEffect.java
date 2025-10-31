package com.blaster.crysismod.effect.types;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ElectrificationEffect extends MobEffect {

    private int hurtTick;
    public ElectrificationEffect(MobEffectCategory effectCategory, int integer) {
        super(effectCategory, integer);
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int integer) {
        super.applyEffectTick(entity, integer);
        hurtTick++;
        if (hurtTick == 20) {
            entity.hurt(entity.damageSources().onFire(), 3.0f);
            hurtTick = 0;
        }
        if (hurtTick < 10){
            entity.setDeltaMovement(Vec3.ZERO);
        }
    }

    @Override
    public boolean isDurationEffectTick(int integer, int Integer) {
        return true;
    }
}
