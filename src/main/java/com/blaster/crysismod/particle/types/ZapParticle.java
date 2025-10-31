package com.blaster.crysismod.particle.types;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class ZapParticle extends SimpleAnimatedParticle {
    protected ZapParticle(ClientLevel level, double xCoord, double yCoord, double zCoord, SpriteSet spriteSet, float gravity) {
        super(level, xCoord, yCoord, zCoord, spriteSet, gravity);
        this.friction = 1.0f;
        this.quadSize = 1.0f;
        this.lifetime = 80;
        this.setSpriteFromAge(spriteSet);
    }

    

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }



    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType particleType, ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
            return new ZapParticle(level, x, y, z, this.spriteSet, 0.0f);
        }
    }
}
