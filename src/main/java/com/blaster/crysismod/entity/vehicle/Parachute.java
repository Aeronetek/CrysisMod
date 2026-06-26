package com.blaster.crysismod.entity.vehicle;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;
import java.util.UUID;

public class Parachute extends Mob {

    enum State {
        Open,
        Opening,
        Closing,
        Closed,
    }

    public static final String OWNER_NBT_KEY = "Parachute:Owner";

    public static final double MAX_PARACHUTE_FALL_SPEED = -0.1;
    private static final float MAX_OPENING_TIMER = 1.f;

    public static final EntityDataAccessor<Integer> OWNER = SynchedEntityData.defineId(Parachute.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Optional<UUID>> OWNER_UUID = SynchedEntityData.defineId(Parachute.class, EntityDataSerializers.OPTIONAL_UUID);

    public static final byte OPEN_ANIMATION_FLAG = (byte) -254,
                             CLOSE_ANIMATION_FLAG = (byte) -253;

    public final AnimationState openAnimation = new AnimationState(),
                                closeAnimation = new AnimationState();

    private float openCloseTimer = 0;

    private State state = State.Closed;

    public Parachute(Level level, LivingEntity owner) {
        this(ModEntityTypes.PARACHUTE.get(), level);
        this.setOwner(owner);
    }
    public Parachute(EntityType<Parachute> entityType, Level level) {
        super(entityType, level);
        if (level.isClientSide)
            openAnimation.start(this.tickCount);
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
        if (this.state.ordinal() <= State.Opening.ordinal())
            return;

        Level level = level();
		if (!level.isClientSide)
            this.animateOpen();

        this.state = State.Opening;
    }

   public void close(){
       if (this.state.ordinal() >= State.Closing.ordinal())
           return;

       Level level = level();
		if (!level.isClientSide)
            this.animateClose();

        this.state = State.Closing;
    }

    @Override
    public void handleEntityEvent(byte flag) {
        switch (flag) {
            case OPEN_ANIMATION_FLAG -> {
                if (openAnimation.isStarted())
                    break;
                this.closeAnimation.stop();
                this.openAnimation.start(this.tickCount);
            }
            case CLOSE_ANIMATION_FLAG -> {
                if (this.closeAnimation.isStarted())
                    break;
                this.openAnimation.stop();
                this.closeAnimation.start(this.tickCount);
            }
            default -> {
                super.handleEntityEvent(flag);
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        Optional<UUID> optionalUUID = this.getEntityData().get(OWNER_UUID);
        optionalUUID.ifPresent(value -> tag.putUUID(OWNER_NBT_KEY, value));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.hasUUID(OWNER_NBT_KEY)) {
            this.getEntityData().set(OWNER_UUID, Optional.of(tag.getUUID(OWNER_NBT_KEY)));
            this.state = State.Open;
            this.openCloseTimer = MAX_OPENING_TIMER;
        }
    }

    @Override
    public void tick() {
        super.tick();

        switch (this.state) {
            case Closed -> {
                if (!this.isRemoved()) {
                    /*
                        Cannot put this in constructor as Minecraft will not have synced the entity with clients at that point
                     */
                    this.open();
                }
            }
            case Opening -> {
                this.openCloseTimer += (float) CrysisMod.GetDelta();

                if (this.openCloseTimer >= MAX_OPENING_TIMER) {
                    this.state = State.Open;
                }
            }
            case Closing -> {
                this.openCloseTimer -= (float) CrysisMod.GetDelta();

                if (this.openCloseTimer <= 0) {
                    this.state = State.Closed;

                    this.detachFromOwner();

                    this.discard();
                }
            }
        }

        Entity owner = this.getOwner();
        if (owner != null) {
            // do stuff to make it look like the parachute is attatched to it's owner.
            this.setPos(owner.getX(), owner.getY()+owner.getBbHeight()*0.5, owner.getZ());
            this.setRot(owner.getYRot(), (float) Mth.clamp(owner.getXRot(), -0.5, 0.5));
            if (this.state != State.Closing && Parachute.ShouldStayOpen(owner)) {
                if (owner.getDeltaMovement().y < 0) { // if we're falling
                    float fallSpeedReduction = (float) (CrysisMod.GetDelta() * 3f);
                    float targetVelocity = (float) (MAX_PARACHUTE_FALL_SPEED * (owner.isShiftKeyDown() ? 1.5 : 1));
                    owner.setDeltaMovement(
                        this.getLookAngle().x * 0.25,
                        Math.min(owner.getDeltaMovement().y + fallSpeedReduction, targetVelocity),
                        this.getLookAngle().z * 0.25
                    );
                    owner.fallDistance = (float) -(this.getDeltaMovement().y / targetVelocity);
                }
                if (owner instanceof LivingEntity entity)
                    entity.walkAnimation.setSpeed(0); // don't walk animate
            } else {
                this.close();
            }
        }
    }

    private void detachFromOwner() {
        Entity owner = this.getOwner();
        if (owner instanceof Player player) {
            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
            if (modPlayer.hasNanosuit()) {
                if (!level().isClientSide)
                    modPlayer.getNanosuit().setParachute(null);
            }
        }
    }

    private static boolean ShouldStayOpen(Entity owner) {
        return !owner.onGround() && !owner.isUnderWater() && owner.isAlive();
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
    }

    @Override
    protected void checkFallDamage(double p_20990_, boolean p_20991_, BlockState state, BlockPos pos) {

    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        this.close();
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
                        this.setOwner(probableOwner);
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

            this.entityData.set(OWNER, owner.getId());
            this.entityData.set(OWNER_UUID, Optional.of(owner.getUUID()));
        } else {
            this.entityData.set(OWNER, -1);
            this.entityData.set(OWNER_UUID, Optional.empty());
        }
    }

}
