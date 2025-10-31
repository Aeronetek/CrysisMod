package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.blaster.crysismod.entity.projectile.TacticalNuclearGrenade;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class TacCannonItem extends MissileLauncherItem {
    public TacCannonItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public Item getAmmoType() {
        return ModItems.TACTICAL_NUCLEAR_GRENADE.get();
    }

    @Override
    public AbstractModProjectile createAmmo(Level level, LivingEntity livingEntity) {
        return new TacticalNuclearGrenade(ModEntityTypes.TACTICAL_NUCLEAR_GRENADE.get(), level, livingEntity, getGunDamage()+getCritDamage());
    }
}
