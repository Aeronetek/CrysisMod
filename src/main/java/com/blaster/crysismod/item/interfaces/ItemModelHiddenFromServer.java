package com.blaster.crysismod.item.interfaces;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface ItemModelHiddenFromServer<T extends Model> {
    T getModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<LivingEntity> defaultModel);
}
