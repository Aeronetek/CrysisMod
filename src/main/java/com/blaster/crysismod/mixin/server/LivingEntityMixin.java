package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    @Inject(method = "getJumpBoostPower", at = @At("RETURN"), cancellable = true)
    public void getJumpBoostPower(CallbackInfoReturnable<Float> cir){
        if (getThis() instanceof Player player) {
            Nanosuit suit = NanosuitUtilities.getNanosuit(player);
            if (suit != null && suit.canJump()) {
                Vec3 playerMotion = player.getDeltaMovement();
                cir.setReturnValue(cir.getReturnValue() + (float) Math.max(0, playerMotion.y + 0.2d * suit.getJumpHeight()));
                NanosuitUtilities.setFallDistance(player, (int) (suit.getJumpHeight() * 20 * 5));
                if (!player.level().isClientSide)
                    NanosuitUtilities.useEnergy(player, suit.getJumpEnergyDrain());
                NanosuitUtilities.setRechargeTimer(player);
            }
        }
    }

    @Shadow
    protected void hurtArmor(DamageSource pDamageSource, float pDamageAmount){}

    @Inject(method = "getDamageAfterArmorAbsorb", at = @At("HEAD"), cancellable = true)
    public void getDamageAfterArmorAbsorb(DamageSource pDamageSource, float pDamageAmount, CallbackInfoReturnable<Float> cir){
        if (getThis() instanceof Player player) {
            Nanosuit suit = NanosuitUtilities.getNanosuit(player);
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
