package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.ElectroArrow;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ElectroArrowItem extends ArrowItem {

    public ElectroArrowItem(Properties p_40512_) {
        super(p_40512_);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammoStack, LivingEntity livingEntity) {
        return new ElectroArrow(ModEntityTypes.ELECTRO_ARROW.get(), level, livingEntity);
    }

}
