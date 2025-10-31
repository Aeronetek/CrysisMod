package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.capabilities.suit_mode.SuitModeCapability;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.client.animations.ModPlayerAnimationState;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitRegistry;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Inject;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;

import static com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents.calculateViewVector;

@Mixin(Player.class)
public class PlayerMixin implements PlayerAnimationStates, ICrysisModPlayer {
    //******************************************************************************************************************
    //*********************************************PlayerAnimationStates************************************************
    //******************************************************************************************************************

    public final ModPlayerAnimationState clapState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState lookAroundState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState beginAirStompState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState endAirStompState = new ModPlayerAnimationState();
    public final ModPlayerAnimationState pullUpState = new ModPlayerAnimationState();
    private float animationTicks = 0.0f;

    private float airstompSpeed = 1.0f;

    public Player getThis(){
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
    public ModPlayerAnimationState getClapState() {
        return clapState;
    }

    @Override
    public ModPlayerAnimationState getLookAroundState() {
        return lookAroundState;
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

    //******************************************************************************************************************
    //********************************************* CrysisModPlayer ****************************************************
    //******************************************************************************************************************

        //******************************************************************************************************************
        //************************************************ Nanosuits *******************************************************
        //******************************************************************************************************************
            Nanosuit nanosuit = null;

            @Override
            public Nanosuit getNanosuit(){
                return nanosuit;
            }
            @Override
            public void setNanosuit(Nanosuit suit){
                if (suit != null)
                    NanosuitRegistry.ReportForDuty(suit);
                else
                    NanosuitRegistry.Resign(this.nanosuit);
                this.nanosuit = suit;
            }

            @Override
            public boolean hasNanosuit() {
                return this.nanosuit != null;
            }
        //******************************************************************************************************************
        //************************************************ Carrying ********************************************************
        //******************************************************************************************************************

            Entity carriedEntity = null;

            @Override @Nullable
            public Entity getCarriedEntity() {
                return carriedEntity;
            }

            @Override
            public void setCarriedEntity(@Nullable Entity entity) {
                this.carriedEntity = entity;
            }

            private Vector3f getHoldLocation(Entity entity){
                Player player = getThis();
                Vector3f direction = calculateViewVector(0, player.getYRot()).toVector3f();

                Vector3f right = new Vector3f(-direction.z, direction.y, direction.x).mul(0.55f);
                direction.mul(0.5f).add(right).sub(0, entity.getBbHeight() * 0.85f, 0);
                return direction.add(player.getEyePosition().toVector3f());
            }

            @Override
            public void positionCarriedEntity(Entity entity) {
                Player player = getThis();
                entity.setPos(new Vec3(getHoldLocation(entity)));
                float yRot = 180+player.getYRot();
                entity.setYRot(yRot);
                entity.setYHeadRot(yRot);
                entity.setYBodyRot(yRot);
            }

            @Override
            public Optional<UUID> getCarriedUUID() {
                if (carriedEntity == null)
                    return Optional.empty();
                else
                    return Optional.of(carriedEntity.getUUID());
            }
}
