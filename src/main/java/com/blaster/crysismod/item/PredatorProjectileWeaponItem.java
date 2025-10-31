package com.blaster.crysismod.item;

import com.blaster.crysismod.tags.ModItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;

import java.util.function.Predicate;

public abstract class PredatorProjectileWeaponItem extends ProjectileWeaponItem {

    public PredatorProjectileWeaponItem(Properties properties) {
        super(properties);
    }

    @Override
    public Predicate<ItemStack> getAllSupportedProjectiles() {
        return (itemStack) -> itemStack.is(ModItemTags.PREDATOR_ARROWS);
    }

    @Override
    public int getDefaultProjectileRange() {
        return 25;
    }
}
