package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class SmokeGrenade extends Grenade {

    float lifeAfterExplosion = 0;
    float maxLifeAfterExplosion = 20;

    public SmokeGrenade(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public SmokeGrenade(EntityType<? extends AbstractModProjectile> entityType, LivingEntity entity, Level level, float fuseInSeconds) {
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
        for (float i = 0; i < 6.28; i += 0.15)
            level().addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, this.getX(), this.getY(), this.getZ(),  Math.cos(i), 0, Math.sin(i));

        lifeAfterExplosion += CrysisMod.getDelta();
        if (lifeAfterExplosion >= maxLifeAfterExplosion)
            discard();
    }
}
