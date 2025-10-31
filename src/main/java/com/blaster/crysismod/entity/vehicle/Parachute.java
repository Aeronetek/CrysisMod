package com.blaster.crysismod.entity.vehicle;

import com.blaster.crysismod.entity.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;
import java.util.UUID;

public class Parachute extends Mob {

    public static final double MAX_PARACHUTE_FALL_SPEED = -0.1;

    public static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(Parachute.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Optional<UUID>> OWNER_UUID = SynchedEntityData.defineId(Parachute.class, EntityDataSerializers.OPTIONAL_UUID);

    public static final byte OPEN_ANIMATION_FLAG = (byte) -255,
                             CLOSE_ANIMATION_FLAG = (byte) -254;

    public final AnimationState openAnimation = new AnimationState(),
                                closeAnimation = new AnimationState();

    private int openingTimer = 0;
    private static final int maxOpeningTimer = 20;

    private int closingTimer = 0;
    private static final int maxClosingTimer = 20;

    private boolean open = false;
    private boolean opening = false;
    private boolean closing = false;

    public Parachute(Level level) {
        super(ModEntityTypes.PARACHUTE.get(), level);
    }
    public Parachute(Level level, LivingEntity owner) {
        super(ModEntityTypes.PARACHUTE.get(), level);
        setOwner(owner);
    }
    public Parachute(EntityType<Parachute> EntityType, Level level) {
        super(EntityType, level);
    }

    public static AttributeSupplier.Builder CreateAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.MAX_HEALTH, 1.0).add(Attributes.FOLLOW_RANGE, 0.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(OWNER, -1);
        this.entityData.define(OWNER_UUID, Optional.empty());
    }

    public void open(){
        Level level = level();
		if (!level.isClientSide)
            animateOpen();

        opening = true;
        closing = false;
    }

   public void close(){
        Level level = level();
		if (!level.isClientSide)
            animateClose();

        opening = false;
        closing = true;
    }

    @Override
    public void handleEntityEvent(byte flag) {
        switch (flag) {
            case OPEN_ANIMATION_FLAG -> {
                if (openAnimation.isStarted())
                    break;
                closeAnimation.stop();
                openAnimation.start(this.tickCount);
            }
            case CLOSE_ANIMATION_FLAG -> {
                if (closeAnimation.isStarted())
                    break;
                openAnimation.stop();
                closeAnimation.start(this.tickCount);
            }
            default -> {
                super.handleEntityEvent(flag);
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        Optional<UUID> optionalUUID = getEntityData().get(OWNER_UUID);
        optionalUUID.ifPresent(value ->
                tag.putUUID("Parachute:Owner", value));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        getEntityData().set(OWNER_UUID, Optional.of(tag.getUUID("Parachute:Owner")));
    }

    @Override
    public void tick() {
        super.tick();

        if (!opening && !open)
            open();

        tickParachuteOpening: {

            if (!opening)
                break tickParachuteOpening;

            openingTimer++;

            if (openingTimer >= maxOpeningTimer) {
                open = true;
                opening = false;
            }

        }

        tickParachuteClosing: {

            if (!closing)
                break tickParachuteClosing;

            if (opening)
                break tickParachuteClosing;

            closingTimer++;

            if (closingTimer >= maxClosingTimer) {
                closing = false;
                setRemoved(RemovalReason.DISCARDED);
            }

        }
        Entity owner = getOwner();
        if (owner != null) {
            // do stuff to make it look like the parachute is attatched to it's owner.
            this.setPos(owner.getX(), owner.getY()+owner.getBbHeight()*0.5, owner.getZ());
            this.setRot(owner.getYRot(), (float) Mth.clamp(owner.getXRot(), -0.5, 0.5));
            if (!closing && !owner.onGround() && !owner.isUnderWater() && owner.isAlive()) {
                owner.fallDistance = Math.max(fallDistance - 1, 0);
                owner.setDeltaMovement(this.getLookAngle().x * 0.25, Math.max(owner.getDeltaMovement().y, MAX_PARACHUTE_FALL_SPEED * (owner.isShiftKeyDown() ? 1.5 : 1)), this.getLookAngle().z * 0.25);
                if (owner instanceof LivingEntity entity)
                    entity.walkAnimation.setSpeed(0); // don't walk animate
            } else {
                close();
            }
        } else {

            if (!opening && !open){
                close();
            }

        }
    }

    @Override
    public void remove(RemovalReason reason) {
        close();
        super.remove(reason);
    }

    @Override
    protected void checkFallDamage(double p_20990_, boolean p_20991_, BlockState state, BlockPos pos) {

    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        close();
        return false;
    }

    public void animateOpen() {
        Level level = this.level();
		if (level.isClientSide){
            handleEntityEvent(OPEN_ANIMATION_FLAG);
        } else {
            level().broadcastEntityEvent(this, OPEN_ANIMATION_FLAG);
        }
    }
    public void animateClose() {
        Level level = this.level();
		if (level.isClientSide){
            handleEntityEvent(CLOSE_ANIMATION_FLAG);
        } else {
            level().broadcastEntityEvent(this, CLOSE_ANIMATION_FLAG);
        }
    }

    public Entity getOwner() {
        int id = entityData.get(OWNER);
        if (id == -1){
            if (!level().isClientSide()){
                ServerLevel server = (ServerLevel) level();
                Optional<UUID> optionalUUID = entityData.get(OWNER_UUID);
                if (optionalUUID.isPresent()) {
                    Entity probableOwner = server.getEntity(optionalUUID.get());
                    if (probableOwner != null)
                        setOwner(probableOwner);
                    return probableOwner;
                }
            }
        }
        return level().getEntity(id);
    }

    public void setOwner(Entity owner) {
        if (owner != null) {
            this.setPos(owner.getX(), owner.getY() + owner.getBbHeight() * 0.5, owner.getZ());
            this.setRot(owner.getYRot(), owner.getXRot());
            owner.fallDistance = 0;

            this.entityData.set(OWNER, owner.getId());
            this.entityData.set(OWNER_UUID, Optional.of(owner.getUUID()));
        } else {
            this.entityData.set(OWNER, -1);
            this.entityData.set(OWNER_UUID, Optional.empty());
        }
    }

}
