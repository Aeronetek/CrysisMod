package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.blaster.crysismod.entity.projectile.Missile;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class MissileLauncherItem extends GunItem{
    public MissileLauncherItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public Item getAmmoType() {
        return ModItems.MISSILE.get();
    }

    @Override
    public AbstractModProjectile createAmmo(Level level, LivingEntity livingEntity) {
        return new Missile(ModEntityTypes.MISSILE.get(), level, livingEntity, getGunDamage()+getCritDamage());
    }
}
