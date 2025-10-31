package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.effect.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.List;

public class Flashbang extends Grenade{

    public Flashbang(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public Flashbang(EntityType<? extends AbstractModProjectile> entityType, LivingEntity entity, Level level, float fuseInSeconds) {
        super(entityType, entity, level, fuseInSeconds);
    }

    @Override
    public void tick() {
        super.tick();
        if (((int) lifeInSeconds * 20) % 5 == 0)
            level().addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, this.getX(), this.getY(), this.getZ(), 0, 0, 0);
    }

    @Override
    protected void explode() {
        level().addParticle(ParticleTypes.FLASH, this.getX(), this.getY()+1, this.getZ(), 0, 0, 0);
        List<Entity> list = level().getEntities(this, this.getBoundingBox().inflate(8.0f));
        for (Entity entity : list){
            if (entity instanceof LivingEntity livingEntity){
                livingEntity.addEffect(new MobEffectInstance(ModEffects.FLASH.get(), 100, 1, false, false, true));
            }
        }
        discard();
    }
}
