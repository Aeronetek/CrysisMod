package com.blaster.crysismod.entity.explosive;

import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.List;

/** 
 * extends LivingEntity because it seems the ExplosiveBarrel would not be caught by structure blocks like I want him to 
 */
public class ExplosiveBarrel extends LivingEntity {
    private static final EntityDataAccessor<Float> HEALTH = SynchedEntityData.defineId(ExplosiveBarrel.class, EntityDataSerializers.FLOAT);
    float invFriction = 0.45f;
    public ExplosiveBarrel(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
        this.setMaxUpStep(1);
        this.setNoGravity(false);
        noPhysics = false;
    }
    
    public static AttributeSupplier.Builder CreateAttributes(){
    	return LivingEntity.createLivingAttributes();
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(HEALTH, 3f);
        super.defineSynchedData();
    }

    @Override
    public void tick() {
        super.tick();
        Level level = this.level();
		List<Entity> list = level.getEntities(this, this.getBoundingBox().inflate((double)0.5F, (double)-0.5F, (double)0.5F));
        if (!list.isEmpty()) {
            boolean flag = !level.isClientSide && !(this.getControllingPassenger() instanceof Player);
            for(int j = 0; j < list.size(); ++j) {
                Entity entity = list.get(j);
                if (!entity.hasPassenger(this)) {
                    if (flag && !entity.isPassenger() && entity.getBbWidth() < this.getBbWidth() && entity instanceof LivingEntity && !(entity instanceof WaterAnimal) && !(entity instanceof Player)) {
                        entity.startRiding(this);
                    } else {
                        this.push(entity);
                    }
                }
            }
        }
        float gravity = this.isNoGravity() ? 0.0f : -0.04f;
        this.setDeltaMovement(getDeltaMovement().x * (double)this.invFriction, getDeltaMovement().y + gravity, getDeltaMovement().z * (double)this.invFriction);
        this.move(MoverType.SELF, this.getDeltaMovement());
    }



    @Override
	public void readAdditionalSaveData(CompoundTag tag) {
    	
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
    	
    }
    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) {
            return false;
        } else {
			Level level = this.level();
			if (!level.isClientSide && !this.isRemoved()) {
			    this.entityData.set(HEALTH, this.entityData.get(HEALTH) - amount);
			    this.markHurt();
			    this.gameEvent(GameEvent.ENTITY_DAMAGE, source.getEntity());
			    boolean isCreative = source.getEntity() instanceof Player && ((Player)source.getEntity()).getAbilities().instabuild;
			    if (isCreative || entityData.get(HEALTH) < 0) {
			        this.discard();
			        if (!isCreative && level.getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
			            level.explode(this, getX(), getY(), getZ(), 3.0f, true, Level.ExplosionInteraction.BLOCK);
			        }
			    }

			    return true;
			} else {
			    return true;
			}
		}
    }


    @Override
    public boolean canBeCollidedWith() {
        return true;
    }
    @Override
    public boolean isPushable() {
        return true;
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        return true;
    }
    @Override
    public Direction getMotionDirection() {
        return this.getDirection().getClockWise();
    }
    @Override
    public boolean isPickable() {
        return true;
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return new ClientboundAddEntityPacket(this);
    }

    /** Required for LivingEntit6y */
    
	@Override
	public Iterable<ItemStack> getArmorSlots() {
		return NonNullList.withSize(0, ItemStack.EMPTY);
	}

	@Override
	public ItemStack getItemBySlot(EquipmentSlot slot) {
		return ItemStack.EMPTY;
	}

	@Override
	public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
		
	}

	@Override
	public HumanoidArm getMainArm() {
		return HumanoidArm.RIGHT;
	}
}
