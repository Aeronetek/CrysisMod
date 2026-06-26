package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "getJumpBoostPower", at = @At("RETURN"), cancellable = true)
    public void getJumpBoostPowerBothSides(CallbackInfoReturnable<Float> cir){
        if (getThis() instanceof Player player) {
            Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
            if (suit != null) {
                cir.setReturnValue(suit.applyStrengthJumpPower(cir.getReturnValue()));
            }
        }
    }

    @Shadow
    protected void hurtArmor(DamageSource pDamageSource, float pDamageAmount){}

    @Inject(method = "getDamageAfterArmorAbsorb", at = @At("HEAD"), cancellable = true)
    public void getDamageAfterArmorAbsorb(DamageSource pDamageSource, float pDamageAmount, CallbackInfoReturnable<Float> cir){
        if (getThis() instanceof Player player) {
            Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
            if (suit != null) {
                this.hurtArmor(pDamageSource, pDamageAmount);
                cir.setReturnValue(CombatRules.getDamageAfterAbsorb(pDamageAmount, (float) getThis().getArmorValue(), (float)getThis().getAttributeValue(Attributes.ARMOR_TOUGHNESS)));
                cir.cancel();
            }
        }
    }

    private LivingEntity getThis() {
        return (LivingEntity) (Object) this;
    }
}
