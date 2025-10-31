package com.blaster.crysismod.mixin.server;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;

import java.util.function.Predicate;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.blaster.crysismod.mixin_interfaces.ICarriable;

// Set the class we will be mixing into
@Mixin(EntitySelector.class)
public abstract class EntitySelectorMixin {
	
    @Inject(method = "pushableBy", at = @At("RETURN"), cancellable = true)
    private static void pushableBy(Entity entity, CallbackInfoReturnable<Predicate<Entity>> cir){
        cir.setReturnValue(cir.getReturnValue().and((pusher)->{
        	// Carriable.get() is a convenience method to cast an Entity into a Carriable because EntityMixin implements Carriable
        	return !ICarriable.get(entity).isCarried();
        }));
    }

}
