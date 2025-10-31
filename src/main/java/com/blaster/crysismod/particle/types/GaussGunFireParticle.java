package com.blaster.crysismod.particle.types;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class GaussGunFireParticle extends TextureSheetParticle {


    protected GaussGunFireParticle(ClientLevel level, double xCoord, double yCoord, double zCoord, SpriteSet spriteSet, double xd, double yd, double zd) {
        super(level, xCoord, yCoord, zCoord);
        this.friction = 1.0f;
        this.quadSize = 0.5f;
        this.lifetime = 20;
        setAlpha(50);
        this.xd = xd;
        this.yd = yd;
        this.zd = zd;
        this.setSize(0.5f,0.5f);
        this.setSpriteFromAge(spriteSet);
    }

    @Override
    public void tick() {
        super.tick();
        age++;
        setAlpha(alpha-age);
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
            return new GaussGunFireParticle(level, x, y, z, this.spriteSet, dx, dy, dz);
        }
    }
}
