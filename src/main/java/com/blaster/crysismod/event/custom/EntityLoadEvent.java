package com.blaster.crysismod.event.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.entity.EntityEvent;

public class EntityLoadEvent extends EntityEvent {
    private final CompoundTag nbt;

    public EntityLoadEvent(Entity entity, CompoundTag nbt) {
        super(entity);
        this.nbt = nbt;
    }

    public CompoundTag getNbt() {
        return nbt;
    }
}
