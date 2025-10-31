package com.blaster.crysismod.particle.types;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class GaussBlastParticle extends SimpleAnimatedParticle {
    private final SpriteSet spriteSet;

    public GaussBlastParticle(ClientLevel level, double x, double y, double z, double dx, double dy, double dz, SpriteSet spriteSet) {
        super(level, x, y, z, spriteSet, 0.0F);
        this.friction = 0.92F;
        this.quadSize = 0.5F;
        this.setAlpha(1.0F);
        this.lifetime = 15;
        this.spriteSet = spriteSet;
        this.setSpriteFromAge(spriteSet);
        this.hasPhysics = false;
        this.xd = dx;
        this.yd = dy;
        this.zd = dz;
    }

    @Override
    public void tick() {
        age++;
        this.setSpriteFromAge(spriteSet);
        if (age >= lifetime){
            this.remove();
        }
        this.scale(age*0.15f);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }



    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
            return new GaussBlastParticle(level, x, y, z, dx, dy, dz, this.spriteSet);
        }
    }
}
