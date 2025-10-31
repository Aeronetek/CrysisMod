package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.entity.explosion.FragmentationExplosion;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;

public class FragGrenade extends Grenade {

    public FragGrenade(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public FragGrenade(EntityType<? extends AbstractModProjectile> entityType, LivingEntity entity, Level level, float fuseInSeconds) {
        super(entityType, entity, level, fuseInSeconds);
    }

    @Override
    protected void explode() {
        FragmentationExplosion explosion = new FragmentationExplosion(level(), this, getOwner(), this.getX(), this.getY(), this.getZ(), 4.0f, false, Explosion.BlockInteraction.KEEP);
        explosion.explode();
        explosion.finalizeExplosion(true);
        discard();
    }

}
