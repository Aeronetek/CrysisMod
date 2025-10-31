package com.blaster.crysismod.mixin_interfaces;

import net.minecraft.world.entity.Entity;

public interface ICarryTickManager {
    void tickCarriedEntity(Entity carrier, Entity carried);
}
