package com.blaster.crysismod.mixin_interfaces;

import net.minecraft.world.entity.Entity;

public interface ICarriable {

    Entity getCarrier();

    void setCarrier(Entity carrier);
    
    boolean isCarried();
    
    static ICarriable Cast(Entity entity) {
    	return (ICarriable) entity;
    }
}
