package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.config.CrysisModServerConfigs;
import com.blaster.crysismod.entity.dummy.AwesomeExplosionDummy;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class Missile extends AbstractModProjectile {
    protected float ExplosionAmount;

    public Missile(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public Missile(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity, float ExplosionAmount) {
        super(entityType, entity, level);
        this.ExplosionAmount = ExplosionAmount;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        explode();
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        explode();
    }

    @Override
    public void tick() {
        if (getOwner() != null && getOwner() instanceof LivingEntity entity){
            if (entity.getMainHandItem().is(ModItems.MISSILE_LAUNCHER.get())){

                double distance = distanceToSqr(entity);
                Vec3 entityLook = entity.getEyePosition().add(entity.getLookAngle().scale(distance));
                Vec3 MovementDirection = entityLook.subtract(this.getEyePosition()).normalize();

                this.setDeltaMovement(MovementDirection.scale(getDeltaMovement().length()));

            }
        }
        super.tick();
    }

    @Override
    void die() {
        explode();
        super.die();
    }

    private void explode() {
        AwesomeExplosionDummy.create(level(), this, this, ExplosionAmount, shouldDamageTerrain(), false);
    }

    boolean shouldDamageTerrain() {
        return CrysisModServerConfigs.MISSILES_DAMAGE_TERRAIN.get();
    }

    @Override
    protected boolean canFall() {
        return false;
    }

    @Override
    protected float getWaterInertia() {
        return 0.0f;
    }
}
