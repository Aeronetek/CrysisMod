package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.effect.ModEffects;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.network.NetworkHooks;

import java.util.List;
import java.util.Random;


public class ElectroArrow extends AbstractArrow {
    private double radius = 10.0;

    private Random random = new Random();
    private boolean inWater(Level level, double size){
        return level.getBlockStates(this.getBoundingBox().inflate(size))
                .filter(blockState -> blockState.is(Blocks.WATER)).toArray().length > 0;
    }
    public ElectroArrow(EntityType<ElectroArrow> entityType, Level level) {
        super(entityType, level);
    }
    public ElectroArrow(EntityType<ElectroArrow> entityType, Level level, LivingEntity livingEntity) {
        super(entityType, livingEntity, level);
    }
    @Override
    protected void onHitBlock (BlockHitResult hitBlock){
        super.onHitBlock(hitBlock);
    }

    @Override
    protected void onHitEntity (EntityHitResult result){
        super.onHitEntity(result);

    }

    @Override
    public void tick() {
        super.tick();
        if (this.inWater(this.level(), 1.0)) {
            AABB bounds = this.getBoundingBox().inflate(25.0);
            List<Entity> list = this.level().getEntities(this, bounds);
            for (Entity entity : list) {
                if (entity instanceof LivingEntity livingEntity && livingEntity.isInWater()) {
                    livingEntity.addEffect(new MobEffectInstance(ModEffects.ELECTRIFICATION.get(), 20, 20, false, false, false));
                }
            }
        }
        if (this.inGroundTime < 400){
            pickup = Pickup.DISALLOWED;
        } else {
            pickup = Pickup.ALLOWED;
        }
        if (inWater(this.level(), 1.0d)) {
            if (this.inGroundTime < 400) {
                this.level().addParticle(ModParticles.ZAP_PARTICLE.get(), this.getRandomX(radius), this.getRandomY() + random.nextInt((int) -radius, (int) radius), this.getRandomZ(radius), 0.0d, 0.0d, 0.0d);
            }
        }
    }





        @Override
        protected ItemStack getPickupItem () {
            return new ItemStack(ModItems.ELECTRO_ARROW.get());
        }

        public void handleEntityEvent ( byte Byte){
            super.handleEntityEvent(Byte);
        }
        @Override
        public Packet<ClientGamePacketListener> getAddEntityPacket () {
            return NetworkHooks.getEntitySpawningPacket(this);
        }



}


