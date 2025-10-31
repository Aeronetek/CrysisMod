package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.blaster.crysismod.entity.projectile.GaussBullet;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class GaussRifleItem extends GunItem{

    public GaussRifleItem(GunProperties properties) {
        super(properties);
    }
    @Override
    public AbstractModProjectile createAmmo(Level level, LivingEntity livingEntity) {
        return new GaussBullet(ModEntityTypes.GAUSS_BULLET.get(), level, livingEntity);
    }

    @Override
    public Item getAmmoType() {
        return ModItems.GAUSS_BULLET.get();
    }

    @Override
    public ParticleOptions fireParticle() {
        return ModParticles.GAUSS_GUN_FIRE.get();
    }
}
