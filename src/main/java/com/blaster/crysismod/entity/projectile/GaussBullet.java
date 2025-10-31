package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class GaussBullet extends Bullet {
    public GaussBullet(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public GaussBullet(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity) {
        super(entityType, level, entity);
        this.setKnockback(1);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (!level().isClientSide()) {
            Entity entity = result.getEntity();
            ServerLevel server = (ServerLevel) level();
            server.sendParticles(ModParticles.GAUSS_BLAST.get(), entity.getX(), entity.getY()+1, entity.getZ(), 1, 0.0d, 0.0d, 0.0d, 0.0d);
        }
        super.onHitEntity(result);

    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (!level().isClientSide()) {
            BlockPos pos = result.getBlockPos();
            ServerLevel server = (ServerLevel) level();
            server.sendParticles(ModParticles.GAUSS_BLAST.get(), pos.getX(), pos.getY()+1, pos.getZ(), 1, 0.0d, 0.0d, 0.0d, 0.0d);
        }
        super.onHitBlock(result);
    }
}
