package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.config.CrysisModServerConfigs;
import com.blaster.crysismod.entity.dummy.AwesomeExplosionDummy;
import com.blaster.crysismod.item.custom.DetonatorItem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class C4 extends AbstractModProjectile {
    public Entity entityRiding;
    public double ridePosX = 0, ridePosY = 0,ridePosZ = 0;
    boolean canHitEntity = true;

    public C4(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public C4(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity) {
        super(entityType, entity, level);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        Vec3 vec3 = this.getDeltaMovement();
        this.setPos(this.getX()-vec3.x, this.getY()-vec3.y, this.getZ()-vec3.z);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (canHitEntity(result.getEntity())) {
            Entity entity = result.getEntity();
            canHitEntity = false;
            ridePosX = this.getX() + (this.getDeltaMovement().x * 0.3);
            ridePosY = this.getY() + (this.getDeltaMovement().y * 0.3);
            ridePosZ = this.getZ() + (this.getDeltaMovement().z * 0.3);
            ridePosX = ridePosX - entity.getX();
            ridePosY = ridePosY - entity.getY();
            ridePosZ = ridePosZ - entity.getZ();
            this.setEntityTheC4IsRiding(result.getEntity());
        }
    }

    @Override
    public void tick() {
        super.tick();
            if (this.getOwner() != null) {
                Player owner = (Player) this.getOwner();
                if (owner.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof DetonatorItem detonator && detonator.isTransmitting()) {
                    this.discard();
                    explode();
                }
            }
        if (getEntityRiding() != null) {

            this.setPos(entityRiding.getX()+ridePosX, entityRiding.getY()+ridePosY, entityRiding.getZ()+ridePosZ);
        }
    }

    private void explode(){
        AwesomeExplosionDummy.create(level(), this, getOwner(),4.0f, CrysisModServerConfigs.C4S_DAMAGE_TERRAIN.get(), false);
    }

    @Override
    public boolean diesOnHitEntity() {
        return false;
    }
    @Override
    protected boolean canFall() {
        return true;
    }
    @Override
    protected boolean canHitEntity(Entity entity) {
        boolean isOwner = false;
        if (entity instanceof LivingEntity livingEntity)
            isOwner = livingEntity.equals(getOwner());
        return canHitEntity && !isOwner && !(entity instanceof C4);
    }

    public Entity getEntityRiding() {
        return entityRiding;
    }

    public void setEntityTheC4IsRiding(Entity entityRiding) {
        this.entityRiding = entityRiding;
    }
}
