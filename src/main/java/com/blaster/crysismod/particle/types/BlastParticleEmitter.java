package com.blaster.crysismod.particle.types;

import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.NoRenderParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;

public class BlastParticleEmitter extends NoRenderParticle {

    private int life;
    private final int lifeTime = 12;
    double power;

    BlastParticleEmitter(ClientLevel level, double x, double y, double z, double power) {
        super(level, x, y, z, 0.0D, 0.0D, 0.0D);
        this.power = power;
    }

    @Override
    public void tick() {
        for(int i = 0; i < 10; i++) {
            double locationX = this.x + (this.random.nextDouble() - this.random.nextDouble()) * power;
            double locationY = this.y + (this.random.nextDouble() - this.random.nextDouble()) * power;
            double locationZ = this.z + (this.random.nextDouble() - this.random.nextDouble()) * power;
            this.level.addParticle(ModParticles.BLAST.get(), locationX, locationY, locationZ, (double)((float)this.life / (float)this.lifeTime), this.power, 0.0D);
        }
        createParticleBall(power*0.25, (int) ((int) power*0.25));

        ++this.life;
        if (this.life == this.lifeTime) {
            this.remove();

         }
    }
    private void createParticle(double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
        Minecraft instance = Minecraft.getInstance();
		instance.particleEngine.createParticle(ModParticles.BLAST.get(), x, y, z, xSpeed, ySpeed, zSpeed);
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
                    double distanceFromCenter = Math.sqrt(y * y + x * x + z * z) / thickness + this.random.nextGaussian() * 0.05D;
                    this.createParticle(xPos, yPos, zPos, y / distanceFromCenter, x / distanceFromCenter, z / distanceFromCenter);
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
            return new BlastParticleEmitter(level, x, y, z, dx);
        }

    }

}