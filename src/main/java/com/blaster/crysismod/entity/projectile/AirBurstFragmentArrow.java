package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.entity.explosion.FragmentationExplosion;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.network.NetworkHooks;


public class AirBurstFragmentArrow extends AbstractArrow {

    public AirBurstFragmentArrow(EntityType<AirBurstFragmentArrow> entityType, Level level) {
        super(entityType, level);
    }
    public AirBurstFragmentArrow(EntityType<AirBurstFragmentArrow> entityType, Level level, LivingEntity livingEntity) {
        super(entityType, livingEntity, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitBlock) {
        super.onHitBlock(hitBlock);
//        this.level.explode(this, this.getX(), this.getY(), this.getZ(), 4.0f, false, Explosion.BlockInteraction.NONE);
        explode();
        discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
//        this.level.explode(this, this.getX(), this.getY(), this.getZ(), 4.0f, false, Explosion.BlockInteraction.NONE);
        explode();
        discard();
    }

    protected void explode() {
        FragmentationExplosion explosion = new FragmentationExplosion(level(), this, getOwner(), this.getX(), this.getY(), this.getZ(), 4.0f, false, Explosion.BlockInteraction.KEEP);
        explosion.explode();
        explosion.finalizeExplosion(true);
    }

    @Override
    protected ItemStack getPickupItem() {
            return new ItemStack(ModItems.AIR_BURST_FRAGMENT_ARROW.get());
    }

    public void handleEntityEvent(byte p_36869_) {
            super.handleEntityEvent(p_36869_);
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }



}


