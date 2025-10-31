package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.damagesource.ModDamageSources;

import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.ProjectileOwnerSyncS2CPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.network.NetworkHooks;

import javax.annotation.Nullable;


public class AbstractModProjectile extends Projectile {
    private static final EntityDataAccessor<Byte> ID_FLAGS = SynchedEntityData.defineId(AbstractModProjectile.class, EntityDataSerializers.BYTE);

    public static final int IS_CRITICAL = 1;
    public static final int NO_PHYSICS = 2;

    @Nullable
    protected  BlockState hitBlockState;
    protected boolean inGround;
    protected final float maxLifeInSeconds = 10.0f;
    protected float life = 0;
    protected float baseDamage = 0.0f, critDamage = 0.0f, knockback;
    protected int fallTimer = 60;

    protected AbstractModProjectile(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    protected AbstractModProjectile(EntityType<? extends AbstractModProjectile> entityType, double x, double y, double z, Level level) {
        this(entityType, level);
        this.setPos(x, y, z);
    }

    protected AbstractModProjectile(EntityType<? extends AbstractModProjectile> entityType, LivingEntity entity, Level level) {
        this(entityType, entity.getX(), entity.getEyeY() - (double)0.1F, entity.getZ(), level);
        this.setOwner(entity);
    }

    @Override
    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.level().isClientSide && this.getOwner() != null)
            Messages.sendToClients(new ProjectileOwnerSyncS2CPacket(this.getOwner(), this));
    }

    public boolean shouldRenderAtSqrDistance(double distance) {
        double desiredDistance = this.getBoundingBox().getSize() * 10.0D;
        if (Double.isNaN(desiredDistance)) {
            desiredDistance = 1.0D;
        }
        desiredDistance *= 64.0D * getViewScale();
        return distance < desiredDistance * desiredDistance;
    }

    protected void defineSynchedData() {
        this.entityData.define(ID_FLAGS, (byte)0);
    }

    public void shoot(double x, double y, double z, float xRot, float yRot) {
        super.shoot(x, y, z, xRot, yRot);
    }

    public void lerpTo(double x, double y, double z, float xRot, float yRot, int integer, boolean Unknown) {
        this.setPos(x, y, z);
        this.setRot(xRot, yRot);
    }

    public void lerpMotion(double x, double y, double z) {
        super.lerpMotion(x, y, z);
    }

    public void tick() {
        super.tick();
        
        BlockPos blockpos = this.blockPosition();
        Level level = this.level();
		BlockState blockstate = level.getBlockState(blockpos);
		
        if (this.hitBlockState != blockstate && this.shouldFall()) {
            this.startFalling();
        }
        if (inGround)
        	return;

        life += CrysisMod.getDelta();

        boolean isNoPhysics = this.isNoPhysics();
        Vec3 movement = this.getDeltaMovement();
        if (this.xRotO == 0.0F && this.yRotO == 0.0F) {
            double horozontalMotion = movement.horizontalDistance();
            this.setYRot((float)(Mth.atan2(movement.x, movement.z) * (double)(180F / (float)Math.PI)));
            this.setXRot((float)(Mth.atan2(movement.y, horozontalMotion) * (double)(180F / (float)Math.PI)));
            this.yRotO = this.getYRot();
            this.xRotO = this.getXRot();
        }

        if (!blockstate.isAir() && !isNoPhysics) {
            VoxelShape voxelshape = blockstate.getCollisionShape(level, blockpos);
            if (!voxelshape.isEmpty()) {
                Vec3 position = this.position();

                for(AABB aabb : voxelshape.toAabbs()) {
                    if (aabb.move(blockpos).contains(position)) {
                        this.inGround = true;
                        break;
                    }
                }
            }
        }

        if (this.isInWaterOrRain() || blockstate.is(Blocks.POWDER_SNOW) || this.isInFluidType((fluidType, height) -> this.canFluidExtinguish(fluidType))) {
            this.clearFire();
        }
        if (!level.isClientSide) {
            this.tickDespawn();
        }
        if (!this.inGround || isNoPhysics) {
            Vec3 position = this.position();
            Vec3 nextPosition = position.add(movement);
            HitResult hitresult = level.clip(new ClipContext(position, nextPosition, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this));
            if (hitresult.getType() != HitResult.Type.MISS) {
                nextPosition = hitresult.getLocation();
            }

            while(!this.isRemoved()) {

            	EntityHitResult entityhitresult = this.findHitEntity(position, nextPosition);
                if (entityhitresult != null) {
                    hitresult = entityhitresult;
                }

                if (hitresult != null && hitresult.getType() == HitResult.Type.ENTITY) {
                    Entity entity = ((EntityHitResult) hitresult).getEntity();
                    Entity owner = this.getOwner();
                    if (entity instanceof Player && owner instanceof Player && !((Player)owner).canHarmPlayer((Player)entity)) {
                        hitresult = null;
                        entityhitresult = null;
                    }
                }

                if (hitresult != null && hitresult.getType() != HitResult.Type.MISS && !isNoPhysics && !ForgeEventFactory.onProjectileImpact(this, hitresult)) {
                    this.onHit(hitresult);
                    this.hasImpulse = true;
                }

                if (entityhitresult == null) {
                    break;
                }

                hitresult = null;
            }

            movement = this.getDeltaMovement();
//            double deltaX = movement.x;
//            double deltaY = movement.y;
//            double deltaZ = movement.z;
//
//            double nextX = this.getX() + deltaX;
//            double nextY = this.getY() + deltaY;
//            double nextZ = this.getZ() + deltaZ;
//            double deltaHorizontal = movement.horizontalDistance();
//            if (isNoPhysics) {
//                this.setYRot((float)(Mth.atan2(-deltaX, -deltaZ) * (double)(180F / (float)Math.PI)));
//            } else {
//                this.setYRot((float)(Mth.atan2(deltaX, deltaZ) * (double)(180F / (float)Math.PI)));
//            }
//
//            this.setXRot((float)(Mth.atan2(deltaY, deltaHorizontal) * (double)(180F / (float)Math.PI)));
//            this.setXRot(lerpRotation(this.xRotO, this.getXRot()));
//            this.setYRot(lerpRotation(this.yRotO, this.getYRot()));
            float inertia = 0.99F;

            if (this.isInWater()) {
                for(int j = 0; j < 4; ++j) {
                    level.addParticle(ParticleTypes.BUBBLE, this.getX() * 0.25D, this.getY() * 0.25D, this.getZ() * 0.25D, movement.x, movement.y, movement.z);
                }
                inertia = this.getWaterInertia();
            }

            this.setDeltaMovement(movement.scale(inertia));
            fall();

            this.setPos(this.getX() + movement.x, this.getY() + movement.y, this.getZ() + movement.z);
            this.checkInsideBlocks();
        }
    }

    private void fall() {
        if (!this.isNoGravity() && !isNoPhysics() && canFall()) {
            Vec3 movement = this.getDeltaMovement();
            this.setDeltaMovement(movement.x, movement.y - getFallSpeed(), movement.z);
        }
    }
    protected boolean canFall() {
        return this.life > fallTimer || this.getDeltaMovement() == Vec3.ZERO;
    }

    protected boolean shouldFall() {
        return this.inGround && this.level().noCollision((new AABB(this.position(), this.position())).inflate(0.06D));
    }

    private void startFalling() {
        this.inGround = false;
        Vec3 movement = this.getDeltaMovement();
        this.setDeltaMovement(movement.multiply((double)(this.random.nextFloat() * 0.2F), (double)(this.random.nextFloat() * 0.2F), (double)(this.random.nextFloat() * 0.2F)));
    }

    public void move(MoverType moverType, Vec3 movement) {
        super.move(moverType, movement);
        if (moverType != MoverType.SELF && this.shouldFall()) {
            this.startFalling();
        }
    }
    protected void tickDespawn() {
        if (this.life >= maxLifeInSeconds) {
            this.die();
        }
    }

    void die(){
        this.discard();
    }
    
    @Override
    protected boolean canHitEntity(Entity entity) {
        Entity owner = this.getOwner();
        if (owner != null && owner.isAlliedTo(entity))
        	return false;

    	return super.canHitEntity(entity);
    }

    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Entity entity = result.getEntity();
        
        if (this.isOnFire()) {
            entity.setSecondsOnFire(5);
        }
        if (this.isCritAmmo())
            critDamage = 2.0f;
        else
            critDamage = 0.0f;
       if (entity instanceof LivingEntity livingEntity) {
           livingEntity.hurt(ModDamageSources.BULLETS(this, getOwner()), baseDamage + critDamage);
           livingEntity.invulnerableTime = 0;
           if (this.knockback > 0) {
               double knockbackReduction = Math.max(0.0D, 1.0D - livingEntity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
               Vec3 vec3 = this.getDeltaMovement().multiply(1.0D, 0.0D, 1.0D).normalize().scale((double)this.knockback * 0.6D * knockbackReduction);
               if (vec3.lengthSqr() > 0.0D) {
                   livingEntity.push(vec3.x, 0.1D, vec3.z);
               }
           }

           if (livingEntity instanceof ArmorStand armorStand)
               armorStand.kill();
        }
       else
           entity.hurt(ModDamageSources.BULLETS(this, getOwner()), baseDamage+critDamage);
        if (diesOnHitEntity()) {
            this.discard();
        }
    }

    protected void onHitBlock(BlockHitResult result) {
    	super.onHitBlock(result);
        this.hitBlockState = this.level().getBlockState(result.getBlockPos());
        Vec3 vec3 = result.getLocation().subtract(this.getX(), this.getY(), this.getZ());
        this.setDeltaMovement(vec3);
        Vec3 vec31 = vec3.normalize().scale((double)0.05F);
        this.setPosRaw(this.getX() - vec31.x, this.getY() - vec31.y, this.getZ() - vec31.z);
        this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
        this.inGround = true;
    }

    protected SoundEvent getHitGroundSoundEvent() {
        return SoundEvents.ARROW_HIT;
    }
    @Nullable
    protected EntityHitResult findHitEntity(Vec3 start, Vec3 end) {
        return ProjectileUtil.getEntityHitResult(this.level(), this, start, end, this.getBoundingBox().expandTowards(this.getDeltaMovement()).inflate(1.0D), this::canHitEntity);
    }

    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putShort("life", (short)this.life);
        if (this.hitBlockState != null) {
            tag.put("inBlockState", NbtUtils.writeBlockState(this.hitBlockState));
        }
        tag.putBoolean("inGround", this.inGround);
        tag.putDouble("damage", this.baseDamage);
        tag.putBoolean("crit", this.isCritAmmo());
    }

    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.life = tag.getShort("life");
        if (tag.contains("inBlockState", 10)) {
            this.hitBlockState = NbtUtils.readBlockState(level().holderLookup(Registries.BLOCK), tag.getCompound("inBlockState"));
        }

        this.inGround = tag.getBoolean("inGround");
        if (tag.contains("damage", 99)) {
            this.baseDamage = tag.getFloat("damage");
        }

        this.setCritAmmo(tag.getBoolean("crit"));
    }

    public void setOwner(@Nullable Entity entity) {
        super.setOwner(entity);
    }

    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    public void setBaseDamage(float baseDamage) {
        this.baseDamage = baseDamage;
    }

    public double getBaseDamage() {
        return this.baseDamage;
    }

    public void setKnockback(float knockback) {
        this.knockback = knockback;
    }

    public float getKnockback() {
        return this.knockback;
    }

    public boolean isAttackable() {
        return false;
    }

    protected float getEyeHeight(Pose pose, EntityDimensions entityDimensions) {
        return 0.13F;
    }
    public void setFallTimer(int fallTimer) {
        this.fallTimer = fallTimer;
    }
    public void setCritAmmo(boolean critAmmo) {
        this.setFlag(IS_CRITICAL, critAmmo);
    }

    private void setFlag(int integer, boolean flag) {
        byte mask = this.entityData.get(ID_FLAGS);
        if (flag) {
            this.entityData.set(ID_FLAGS, (byte)(mask | integer));
        } else {
            this.entityData.set(ID_FLAGS, (byte)(mask & ~integer));
        }

    }
    public boolean isCritAmmo() {
        byte mask = this.entityData.get(ID_FLAGS);
        return (mask & 1) != 0;
    }

    public void setCritDamage(float critDamage) {
        this.critDamage = critDamage;
    }

    protected float getWaterInertia() {
        return 1.0F;
    }

    private double getFallSpeed() {
        return 0.05F;
    }

    public void setNoPhysics(boolean noPhysics) {
        this.noPhysics = noPhysics;
        this.setFlag(NO_PHYSICS, noPhysics);
    }

    public boolean isNoPhysics() {
        Level level = this.level();
		if (!level.isClientSide) {
            return this.noPhysics;
        } else {
            return (this.entityData.get(ID_FLAGS) & 2) != 0;
        }
    }
    public boolean diesOnHitEntity() {
        return true;
    }

    @Override
    public void handleEntityEvent(byte byt) {
        super.handleEntityEvent(byt);
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    public float getMaxLifeInSeconds() {
        return maxLifeInSeconds;
    }

    public float getLife(){
        return life;
    }
}
