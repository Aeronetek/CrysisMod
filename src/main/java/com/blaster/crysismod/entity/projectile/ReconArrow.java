package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.item.ModItems;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.network.NetworkHooks;

import java.util.List;


public class ReconArrow extends AbstractArrow {
    boolean transmitting = false;
    public ReconArrow(EntityType<ReconArrow> entityType, Level level) {
        super(entityType, level);
    }
    public ReconArrow(EntityType<ReconArrow> entityType, Level level, LivingEntity livingEntity) {
        super(entityType, livingEntity, level);
    }

    @Override
    public void tick() {
        super.tick();
        if (transmitting) {
            AABB bounds = this.getBoundingBox().inflate(25.0);
            List<Entity> list = this.level().getEntities(this, bounds);
            for (Entity entity : list) {
                if (entity instanceof LivingEntity livingEntity) {
                    livingEntity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20, 20, false, false, false));
                }
            }
        }
        if (this.inGroundTime < 1200){
            pickup = Pickup.DISALLOWED;
        } else {
            pickup = Pickup.ALLOWED;
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult hitBlock) {
        super.onHitBlock(hitBlock);
        transmitting = true;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
    }

    @Override
    protected ItemStack getPickupItem() {
            return new ItemStack(ModItems.RECON_ARROW.get());
    }

    public void handleEntityEvent(byte p_36869_) {
            super.handleEntityEvent(p_36869_);
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }



}


