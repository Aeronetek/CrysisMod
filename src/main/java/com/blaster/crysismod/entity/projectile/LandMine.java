package com.blaster.crysismod.entity.projectile;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class LandMine extends AbstractModProjectile {
    public LandMine(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }
    public LandMine(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity) {
        super(entityType, entity, level);
    }
    @Override
    protected boolean canFall() {
        return true;
    }
    
    @Override
    protected void onHitBlock(BlockHitResult result) {
    	if (result.getDirection().getAxis().isHorizontal()) {
    		Vec3 velocity = getDeltaMovement();
    		this.setDeltaMovement(velocity.multiply(-0.05, 1.0, -0.05));
    		this.playSound(this.getHitGroundSoundEvent(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
    	} else {
    		super.onHitBlock(result);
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
        if (!this.inGround || this.level().isClientSide())
        	return;
        List<Entity> entities = new ArrayList<>(); {
            for (Entity entity : level().getEntities(this, this.getBoundingBox().inflate(1.0))){
                if (!(entity == this.getOwner()) && entity instanceof LivingEntity)
                    entities.add(entity);
            }
        }
        if (entities.size() > 0)
        	explode();
    }
    public void explode() {
    	this.level().explode(this, this.getX(), this.getY(0.0625D), this.getZ(), 4.0F, Level.ExplosionInteraction.NONE);
    	discard();
    }

    @Override
    public boolean diesOnHitEntity() {
        return false;
    }
}
