package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.capabilities.suit_mode.SuitModeCapability;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.event.custom.EntityLoadEvent;
import com.blaster.crysismod.event.custom.EntitySaveEvent;
import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;

import com.blaster.crysismod.nanosuit_functions.ClientNanosuitScanner;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.awt.*;
import java.util.Optional;

// Set the class we will be mixing into
@Mixin(Entity.class)
public abstract class EntityMixin implements ICarriable /* add the Carriable interface to The Entity class,
 	* this really adds the interface to the class itself 
 	*/{
    // a Method to return the Mixin standard way of converting the Mixin class into an Object reference of the class it's for
    @Unique
    public Entity getThis() {
        return (Entity)(Object)this;
    }

    // create a variable only accessible from this class
    @Unique
    Entity carrier = null;
    // from the Carriable interface. we will be able to cast any Entity into a "Carriable" and use this method
    @Override
    public Entity getCarrier() {
        return carrier;
    }
    // from the Carriable interface. we will be able to cast any Entity into a "Carriable" and use this method
    @Override
    public void setCarrier(Entity carrier) {
        this.carrier = carrier;
    }
    @Override
    public boolean isCarried() {
    	return carrier != null;
    }

    @Override
    public void carryTick() {
        getThis().setDeltaMovement(Vec3.ZERO);
        if (getThis() instanceof Mob mob)
            mob.getLookControl().setLookAt(mob, 0, 0);
        if (getThis().canUpdate())
            getThis().tick();
        if (this.getCarrier() instanceof Player player)
            ICrysisModPlayer.get(player).positionCarriedEntity(getThis());
    }

    @Inject(method = "isSteppingCarefully", at = @At("RETURN"), cancellable = true)
    public void isSteppingCarefully(CallbackInfoReturnable<Boolean> cir) {
        if (getThis().isShiftKeyDown())
            return;
        if (!(getThis() instanceof Player player))
            return;
        if (NanosuitUtilities.hasANanosuitArmorSet(player)) {
//            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
            Optional<SuitModeCapability> capability = player.getCapability(SuitModeProvider.SUIT_MODE).resolve();
            if (capability.isPresent() && capability.get().getMode() == SuitMode.CLOAK_ENGAGED) {
                cir.setReturnValue(true);
            }
        }
    }

    @Inject(method = "canBeCollidedWith", at = @At("HEAD"), cancellable = true)
    public void canBeCollidedWith(CallbackInfoReturnable<Boolean> cir) {
        if(this.isCarried()) 
            cir.setReturnValue(false);
    }
    @Inject(method = "saveWithoutId", at = @At("RETURN"))
    public void saveWithoutId(CompoundTag tag, CallbackInfoReturnable<CompoundTag> cir) {
        if (carrier != null)
        tag.putInt("Crysismod:Carrier", carrier.getId());
        MinecraftForge.EVENT_BUS.post(new EntitySaveEvent(getThis(), tag));
    }
    @Inject(method = "load", at = @At("RETURN"))
    public void load(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("Crysismod:Carrier"))
            carrier = getThis().level().getEntity(tag.getInt("Crysismod:Carrier"));
        MinecraftForge.EVENT_BUS.post(new EntityLoadEvent(getThis(), tag));
    }


    @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
    public void getTeamColor(CallbackInfoReturnable<Integer> cir){
        if (ClientNanosuitScanner.ScanningEntities.contains(getThis()) && !ClientNanosuitScanner.ScannedEntities.contains(getThis()))
            cir.setReturnValue(new Color(166, 180, 202, 255).getRGB());
    }
    @Inject(method = "isCurrentlyGlowing", at = @At("HEAD"), cancellable = true)
    public void isCurrentlyGlowing(CallbackInfoReturnable<Boolean> cir) {
        if (ClientNanosuitScanner.ScannedEntities.contains(getThis()) || ClientNanosuitScanner.ScanningEntities.contains(getThis()))
            cir.setReturnValue(true);
    }

}
