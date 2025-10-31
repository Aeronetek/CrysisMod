package com.blaster.crysismod.entity.dummy;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.explosion.Blast;
import com.blaster.crysismod.entity.projectile.ExplosionDebris;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class AwesomeExplosionDummy extends Entity {
    boolean isFirstTick, shouldDamageTerrain = false;
    float explosionRadius = 4.0f;
    Random random = new Random();
    int life;
    public Entity owner;

    public AwesomeExplosionDummy(EntityType<?> type, Level level) {
        super(type, level);
        isFirstTick = true;
    }

    public AwesomeExplosionDummy(EntityType<?> type, Level level, @Nullable Entity owner, double x, double y, double z, float explosionRadius, boolean shouldDamageTerrain, boolean fires) {
        super(type, level);
        this.setPos(x, y, z);
        this.explosionRadius = explosionRadius;
        this.shouldDamageTerrain = shouldDamageTerrain;
        isFirstTick = true;
        this.owner = owner;
    }

    @Override
    public void tick() {
        super.tick();
        setXRot(0);
        this.setYRot(getYRot() + 1);
        setXRot(45);
        Level level = level();
		if (this.isFirstTick) {
            isFirstTick = false;
            explode();
            for (int i = 0; i < 360; i++) {
                if (i % 30 == 0) {
                    if (!level.isClientSide) {
                        ExplosionDebris debris = new ExplosionDebris(ModEntityTypes.EXPLOSION_DEBRIS.get(), level, getX(), getY() + 1, getZ());
                        debris.shootFromRotation(this, this.getXRot(), this.getYRot(), 0.0F, 3F, 1.0F);
                        setXRot(0);
                        setYRot(getYRot() + random.nextInt(180));
                        setXRot(45);
                        level.addFreshEntity(debris);
                    }
                }
            }
            if (!level.isClientSide())
                if (level instanceof ServerLevel server) {
                    server.sendParticles(ParticleTypes.FLASH, getX(), getY(), getZ(), 1, 0.0d, 0.0d, 0.0d, 0.0d);
                }
        } else {
            level.addAlwaysVisibleParticle(ParticleTypes.CAMPFIRE_COSY_SMOKE, true, this.getX(), this.getY(), (double) this.getZ(), 0, 0.07D, 0);
        }


        if (random.nextInt(1, 20) == 7 || random.nextInt(1, 20) == 99) {
            for (int i = 0; i < 360; i++) {
                if (i % 6 == 0) {
                    if (!level.isClientSide())
                        if (level instanceof ServerLevel server) {
                            server.sendParticles(ParticleTypes.LAVA, getX(), getY(), getZ(), 1, (double) (random.nextFloat() / 2.0F), random.nextDouble(2, 5), (double) (random.nextFloat() / 2.0F), 1.0d);
                        }
                }
            }
        }
        life++;
        if (life == 20) {
            discard();
        }
    }

    private Explosion explode() {
        Blast blast = new Blast(this.level(), this, owner, this.getX(), this.getY(), this.getZ(), explosionRadius, false, shouldDamageTerrain ? Explosion.BlockInteraction.DESTROY_WITH_DECAY : Explosion.BlockInteraction.KEEP);
        blast.explode();
        blast.finalizeExplosion(true);
        return blast;
    }

    public static AwesomeExplosionDummy create(Level level, @Nullable Entity owner, double x, double y, double z, float explosionRadius, boolean shouldDamageTerrain, boolean fires) {
        AwesomeExplosionDummy awesomeExplosionDummy = new AwesomeExplosionDummy(ModEntityTypes.AWESOME_EXPLOSION_DUMMY.get(), level, owner, x, y, z, explosionRadius, shouldDamageTerrain, fires);
        level.addFreshEntity(awesomeExplosionDummy);
        return awesomeExplosionDummy;
    }

    public static AwesomeExplosionDummy create(Level level, Entity entity, @Nullable Entity owner, float explosionRadius, boolean shouldDamageTerrain, boolean fires) {
        return create(level, owner, entity.getX(), entity.getY(), entity.getZ(), explosionRadius, shouldDamageTerrain, fires);
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    protected void defineSynchedData() {

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {

    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }


}
