package com.blaster.crysismod.entity.projectile;

import com.blaster.crysismod.item.custom.GunItem;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.ProjectileOwnerSyncS2CPacket;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class Bullet extends AbstractModProjectile {

    public Bullet(EntityType<? extends AbstractModProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public Bullet(EntityType<? extends AbstractModProjectile> entityType, Level level, LivingEntity entity) {
        super(entityType, entity, level);
//        if (entity.getMainHandItem().getItem() instanceof GunItem item) {
//            Vec3 angle = entity.getHandHoldingItemAngle(item);
//            System.out.println("pos: " + entity.getEyePosition());
//            System.out.println("angle: " + angle);
//            System.out.println("x: " + item.getArmPositionRightLeft());
//            System.out.println("Y: " + item.getArmPositionUpDown());
//            System.out.println("Z: " + item.getArmPositionFrontBack());
//            this.setPos(entity.getEyePosition().add(angle).add(item.getArmPositionRightLeft(), item.getArmPositionUpDown(), item.getArmPositionFrontBack()));
//        }
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!level().isClientSide()) {
            Vec3 pos = result.getLocation();
            ServerLevel server = (ServerLevel) level();
            float speed = (float) Mth.ceil(this.getDeltaMovement().length());
            double impactPower = Math.min(0.2F + speed / 15.0F, 2.5D);
            int count = (int)(150.0D * impactPower);
            server.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level().getBlockState(result.getBlockPos())), pos.x, pos.y, pos.z, count, 0.0D, 0.0D, 0.0D, 0.15D);
        }
        this.discard();
    }

    @Override
    public void remove(@NotNull RemovalReason reason) {
        if (reason == RemovalReason.UNLOADED_TO_CHUNK)
            reason = RemovalReason.DISCARDED;
        super.remove(reason);
    }
}
