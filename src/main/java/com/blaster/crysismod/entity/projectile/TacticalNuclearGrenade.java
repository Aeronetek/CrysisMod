package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.config.CrysisModServerConfigs;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

public class TacticalNuclearGrenade extends Missile{
    public TacticalNuclearGrenade(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public TacticalNuclearGrenade(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity, float ExplosionAmount) {
        super(entityType, level, entity, ExplosionAmount);
    }

    @Override
    protected boolean canFall() {
        return true;
    }

    @Override
    boolean shouldDamageTerrain() {
        return CrysisModServerConfigs.TAC_CANNON_DAMAGE_TERRAIN.get();
    }
}
