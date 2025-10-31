package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class Grenade extends AbstractModProjectile {

    protected float lifeInSeconds = 0.0f, fuseInSeconds = 5.0f;
    protected int hits;
    private float bounceHeightReduction = 0.2f;
    private boolean canHitEntity = true;

    public Grenade(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public Grenade(EntityType<? extends AbstractModProjectile> entityType, LivingEntity entity, Level level, float fuseInSeconds) {
        super(entityType, entity, level);
        this.fuseInSeconds = fuseInSeconds;
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
    	if (result.getDirection().getAxis().isHorizontal()) {
    		Vec3 velocity = getDeltaMovement();
    		this.setDeltaMovement(velocity.scale(-0.2));
    		this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
    	} else {
    		super.onHitBlock(result);
    	}
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.hits < 3) {
	        Entity entity = result.getEntity();
	        this.canHitEntity = false;
	        this.hits++;
	        this.bounceHeightReduction = Math.max(this.bounceHeightReduction * 0.5f, 0);
            Vec3 vec3 = this.getDeltaMovement();
            boolean hitInXDirection = entity.getEyePosition().x < this.getEyePosition().x || entity.getEyePosition().x > this.getEyePosition().x && this.getEyePosition().y == entity.getEyePosition().y && this.getEyePosition().z == entity.getEyePosition().z;
            boolean hitInZDirection = entity.getEyePosition().z < this.getEyePosition().z || entity.getEyePosition().z > this.getEyePosition().z && this.getEyePosition().x == entity.getEyePosition().x && this.getEyePosition().y == entity.getEyePosition().y;
            boolean hitInYDirection = entity.getEyePosition().y < this.getEyePosition().y || entity.getEyePosition().y > this.getEyePosition().y && this.getEyePosition().x == entity.getEyePosition().x && this.getEyePosition().z == entity.getEyePosition().z;
            this.setDeltaMovement(hitInXDirection ? (vec3.x * this.bounceHeightReduction) * -1 : vec3.x, hitInYDirection ? (vec3.y * bounceHeightReduction) * -1 : vec3.y, hitInZDirection ? (vec3.z * bounceHeightReduction) * -1 : vec3.z);
        }

    }
    
    @SuppressWarnings("deprecation")
	@Override
    protected SoundEvent getHitGroundSoundEvent() {
    	if (this.hitBlockState != null)
    		return hitBlockState.getBlock().getSoundType(hitBlockState).getHitSound();
    	return SoundEvents.EMPTY;
    }

    @Override
    public void tick() {
        super.tick();
        lifeInSeconds += CrysisMod.getDelta();
        if (lifeInSeconds >= fuseInSeconds)
            explode();

    }

    protected void explode(){
        this.level().explode(this, this.getX(), this.getY(), this.getZ(), 4.0f, false, Level.ExplosionInteraction.MOB);
        discard();
    }

    @Override
    protected boolean canHitEntity(Entity entity) {
        return canHitEntity && entity != this.getOwner();
    }

    @Override
    public boolean diesOnHitEntity() {
        return false;
    }

    @Override
    protected boolean canFall() {
        return true;
    }

}
