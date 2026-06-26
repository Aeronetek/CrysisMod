package com.blaster.crysismod.damagesource;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;

public class ModDamageSources {

    public static DamageSource AIR_STOMP (Entity directEntity, Entity indirectEntity) { return new DamageSource(directEntity.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.EXPLOSION), directEntity, indirectEntity);}

}
