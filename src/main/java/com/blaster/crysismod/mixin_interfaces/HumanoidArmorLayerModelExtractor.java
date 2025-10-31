package com.blaster.crysismod.mixin_interfaces;

import com.blaster.crysismod.item.interfaces.ItemModelHiddenFromServer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/*
    this is an extra level of redirection.
     you see, the nanosuit has to tell the client what armor model it uses, but if the server hears about it
     he'll throw a fit.

     So this class contains a model field which is to be extracted from an instance of "ItemModelHiddenFromServer"
     which is sent from the NanosuitItem.
*/
public class HumanoidArmorLayerModelExtractor<A extends HumanoidModel<LivingEntity>> implements Consumer<ItemModelHiddenFromServer<HumanoidModel<? extends Entity>>> {
    private LivingEntity livingEntity;
    private ItemStack itemstack;
    private EquipmentSlot slot;
    public A model;

    public HumanoidArmorLayerModelExtractor () {

    }

    public <T extends LivingEntity> void setContext(T livingEntity, ItemStack itemstack, EquipmentSlot slot, A model) {
        this.livingEntity = livingEntity;
        this.itemstack = itemstack;
        this.slot = slot;
        this.model = model;
    }
    @Override
    public void accept(ItemModelHiddenFromServer itemModelHiddenFromServer) {
        model = (A) itemModelHiddenFromServer.getModel(livingEntity, itemstack, slot, model);
    }

}
