package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.client.animations.ModPlayerAnimationState;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.extensions.IForgeEntity;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity implements PlayerAnimationStates, ICrysisModPlayer, IForgeEntity {
    //******************************************************************************************************************
    //*********************************************PlayerAnimationStates************************************************
    //******************************************************************************************************************

    public final ModPlayerAnimationState beginAirStompState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState endAirStompState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState pullUpState = new ModPlayerAnimationState();
    private float animationTicks = 0.0f;

    private float airstompSpeed = 1.0f;

    protected PlayerMixin(EntityType<? extends LivingEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public @NotNull Player getThis(){
        return (Player) (Object) this;
    }

    @Override
    public float getAirstompSpeed() {
        return airstompSpeed;
    }
    @Override
    public void setAirstompSpeed(float speed) {
        this.airstompSpeed = speed;
    }

    @Override
    public ModPlayerAnimationState getAirStompBegin() {
        return beginAirStompState;
    }
    @Override
    public ModPlayerAnimationState getAirStompEnd() {
        return endAirStompState;
    }

    @Override
    public ModPlayerAnimationState getPullUp() {
        return pullUpState;
    }

    @Override
    public float getAnimationTicks() {
        return animationTicks;
    }

    @Override
    public void setAnimationTicks(float animationTicks) {
        this.animationTicks = animationTicks;
    }

    @ModifyVariable(method = "hurt", at = @At("HEAD"), argsOnly = true)
    public float hurt(float pAmount, DamageSource pSource) {
        if (this.nanosuit != null) {
            return this.nanosuit.onHurtServer(pSource, pAmount);
        }
        return pAmount;
    }
    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    public void hurt(DamageSource pSource, float pAmount, CallbackInfoReturnable<Boolean> cir) {
        if (this.nanosuit != null && pAmount == 0.f) {
            if (!net.minecraftforge.common.ForgeHooks.onPlayerAttack(this, pSource, pAmount)) {
                cir.setReturnValue(super.hurt(pSource, pAmount));
            }
            if (this.isInvulnerableTo(pSource)) {
                cir.setReturnValue(super.hurt(pSource, pAmount));
            } else if (getThis().getAbilities().invulnerable && !pSource.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
                cir.setReturnValue(super.hurt(pSource, pAmount));
            } else {
                this.noActionTime = 0;
                if (this.isDeadOrDying()) {
                    cir.setReturnValue(super.hurt(pSource, pAmount));
                } else {
                    // lol: this code is protected: thus it is now an ability of the nanosuit to not lose shoulder entities when hurt. XD
//                    if (!this.level().isClientSide) {
//                        getThis().removeEntitiesOnShoulder();
//                    }

                    if (pSource.scalesWithDifficulty()) {
                        if (this.level().getDifficulty() == Difficulty.PEACEFUL) {
                            pAmount = 0.0F;
                        }

                        if (this.level().getDifficulty() == Difficulty.EASY) {
                            pAmount = Math.min(pAmount / 2.0F + 1.0F, pAmount);
                        }

                        if (this.level().getDifficulty() == Difficulty.HARD) {
                            pAmount = pAmount * 3.0F / 2.0F;
                        }
                    }

                    cir.setReturnValue(super.hurt(pSource, pAmount));
                }
            }
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("RETURN"))
    public void saveHackedData(CompoundTag pNbt, CallbackInfo ci) {
        Player player = this.getThis();

        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
        if (!modPlayer.hasNanosuit())
            return;

        modPlayer.getNanosuit().saveServer(pNbt, player);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("RETURN"))
    public void loadHackedData(CompoundTag pNbt, CallbackInfo ci) {
        Player player = this.getThis();

        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
        {
            if (NanosuitUtilities.HasANanosuitArmorSet(player)) {
                ItemStack stack = NanosuitUtilities.ForceGetNanosuitChestItemStack(player);
                Nanosuit nanosuit = ((NanosuitItem) stack.getItem()).createNanosuit(player);
                {
                    modPlayer.setNanosuit(nanosuit);
                    nanosuit.loadServer(pNbt, player);
                }
            }
        }
    }

    //******************************************************************************************************************
    //********************************************* IForgeEntity ****************************************************
    //******************************************************************************************************************

    @Override
    public boolean shouldRiderSit() {
        return false;
    }

    //******************************************************************************************************************
    //********************************************* CrysisModPlayer ****************************************************
    //******************************************************************************************************************

        //==================================================================================================================
        // Nanosuits
        //==================================================================================================================

            Nanosuit nanosuit = null;

            @Override
            public Nanosuit getNanosuit(){
                return nanosuit;
            }
            @Override
            public void setNanosuit(Nanosuit suit){
                this.nanosuit = suit;
            }

            @Override
            public boolean hasNanosuit() {
                return this.nanosuit != null;
            }

        //==================================================================================================================
        // Carrying
        //==================================================================================================================

            Entity carriedEntity = null;

            @Override
            public boolean hasCarriedEntity() {
                return carriedEntity != null;
            }

            @Override @Nullable
            public Entity getCarriedEntity() {
                return carriedEntity;
            }

            @Override
            public void setCarriedEntity(@Nullable Entity entity) {
                if (this.carriedEntity != null) {
                    ICarriable.Cast(this.carriedEntity)
                        .setCarrier(null);
                    if (this.carriedEntity instanceof Mob mob)
                        mob.setNoAi(false);
                }
                this.carriedEntity = entity;
                if (this.carriedEntity != null) {
                    ICarriable.Cast(this.carriedEntity)
                        .setCarrier(getThis());
                    this.carriedEntity.setXRot(0);
                    if (this.carriedEntity.isPassenger()){
                        this.carriedEntity.stopRiding();
                    }
                    if (this.carriedEntity instanceof Mob mob) {
                        mob.setNoAi(true);
                    }
                }
            }

            @Override
            public Optional<UUID> getCarriedUUID() {
                if (carriedEntity == null)
                    return Optional.empty();
                else
                    return Optional.of(carriedEntity.getUUID());
            }
}
