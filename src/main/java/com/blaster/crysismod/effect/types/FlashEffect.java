package com.blaster.crysismod.effect.types;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;

import java.util.Random;

public class FlashEffect extends MobEffect {
    Random random = new Random();

    public FlashEffect(MobEffectCategory harmful, int i) {
        super(harmful, i);
    }


    @Override
    public void applyEffectTick(LivingEntity entity, int integer) {
        super.applyEffectTick(entity, integer);
        if (entity instanceof PathfinderMob mob) {
            mob.setTarget(null);
            if (random.nextInt(60) == 20)
                mob.getNavigation().moveTo(mob.getX() + random.nextInt(-5, 5), mob.getY(), mob.getX() + random.nextInt(-5, 5), 1);
        }
    }

    @Override
    public boolean isDurationEffectTick(int integer, int Integer) {
        return true;
    }

}
