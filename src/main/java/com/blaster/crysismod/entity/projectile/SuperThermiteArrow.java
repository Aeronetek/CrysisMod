package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.config.CrysisModServerConfigs;
import com.blaster.crysismod.entity.dummy.AwesomeExplosionDummy;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.network.NetworkHooks;


public class SuperThermiteArrow extends AbstractArrow {

    public SuperThermiteArrow(EntityType<SuperThermiteArrow> entityType, Level level) {
        super(entityType, level);
    }
    public SuperThermiteArrow(EntityType<SuperThermiteArrow> entityType, Level level, LivingEntity livingEntity) {
        super(entityType, livingEntity, level);
    }


    @Override
    protected void onHitBlock(BlockHitResult hitBlock) {
        super.onHitBlock(hitBlock);
        explode();
        discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        explode();
        discard();
    }

    private void explode(){
        AwesomeExplosionDummy.create(level(), this, getOwner(), 5.0f, CrysisModServerConfigs.SUPER_THERMITE_DAMAGE_TERRAIN.get(), true);
    }

    @Override
    protected ItemStack getPickupItem() {
            return new ItemStack(ModItems.SUPER_THERMITE_ARROW.get());
    }

    public void handleEntityEvent(byte id) {
            super.handleEntityEvent(id);
    }
    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }



}


