package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.item.ModItems;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;



public class CarbonImpactArrow extends AbstractArrow {
    public CarbonImpactArrow(EntityType<CarbonImpactArrow> entityType, Level level) {
        super(entityType, level);
    }
    public CarbonImpactArrow(EntityType<CarbonImpactArrow> entityType, Level level, LivingEntity livingEntity) {
        super(entityType, livingEntity, level);
    }
    public void tick() {
        super.tick();
         if (this.inGround && this.inGroundTime != 0  && this.inGroundTime >= 600) {
            this.level().broadcastEntityEvent(this, (byte)0);
        }
    }


    @Override
    protected ItemStack getPickupItem() {
            return new ItemStack(ModItems.CARBON_IMPACT_ARROW.get());
    }

    @Override
    public void handleEntityEvent(byte byt) {
            super.handleEntityEvent(byt);
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }



}


