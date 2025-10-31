package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.entity.explosion.Blast;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

import java.util.Random;

public class ExplosionDebris extends Grenade {
    float size;
    Random random = new Random();

    public ExplosionDebris(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
        size = random.nextFloat(0.5f, 2.5f);
    }

    public ExplosionDebris(EntityType<? extends AbstractModProjectile> entityType, Level level, double x, double y, double z) {
        super(entityType, level);
        size = random.nextFloat(0.5f, 2.5f);
        this.setPos(x, y, z);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide())
            if (level() instanceof ServerLevel server){
                    server.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, getX()+random.nextDouble(-1, 1), getY()+random.nextDouble(-1, 1), getZ()+random.nextDouble(-1, 1), 1, 0.0d, 0.0d, 0.0d, 1.0d);
            }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        blast();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        blast();
    }

    private Explosion blast(){
        Blast blast = new Blast(this.level(), this, getOwner(), this.getX(), this.getY(), this.getZ(), 1.5f, false,  Explosion.BlockInteraction.KEEP);
        blast.explode();
        blast.finalizeExplosion(true);
        this.discard();
        return blast;
    }

    public float getSize() {
        return size;
    }

}
