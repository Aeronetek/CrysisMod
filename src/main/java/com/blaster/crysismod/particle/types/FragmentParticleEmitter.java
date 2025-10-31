package com.blaster.crysismod.particle.types;

import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

public class FragmentParticleEmitter extends NoRenderParticle {

    private int life;
    private final int lifeTime = 12;
    ParticleEngine engine;
    private boolean isFirstTick = true;

    FragmentParticleEmitter(ClientLevel level, double x, double y, double z, ParticleEngine engine) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D);
        this.engine = engine;
    }

    public void tick() {
        this.life++;
        if (this.life == this.lifeTime) {
            this.remove();
         }
        if (isFirstTick) {
            createParticleBall(0.5, 2);
            isFirstTick = false;
        }
    }

    private void createParticle(double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            this.engine.createParticle(ModParticles.FRAGMENT.get(), x, y, z, xSpeed, ySpeed, zSpeed);
    }

    private void createParticleBall(double thickness, int size) {
        double xPos = this.x;
        double yPos = this.y;
        double zPos = this.z;
        for(int i = -size; i <= size; ++i) {
            for(int j = -size; j <= size; ++j) {
                for(int k = -size; k <= size; ++k) {
                    double y = (double)j + (this.random.nextDouble() - this.random.nextDouble()) * 0.5D;
                    double x = (double)i + (this.random.nextDouble() - this.random.nextDouble()) * 0.5D;
                    double z = (double)k + (this.random.nextDouble() - this.random.nextDouble()) * 0.5D;
                    double sqrt = Math.sqrt(y * y + x * x + z * z) / thickness + this.random.nextGaussian() * 0.05D;
                    this.createParticle(xPos, yPos, zPos, y / sqrt, x / sqrt, z / sqrt);
                    if (i != -size && i != size && j != -size && j != size) {
                        k += size * 2 - 1;
                    }
                }
            }
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {

        @SuppressWarnings("unused")
		private SpriteSet spriteSet;

        public Provider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double dx, double dy, double dz) {
            Minecraft instance = Minecraft.getInstance();
			return new FragmentParticleEmitter(level, x, y, z, instance.particleEngine);
        }

    }

}