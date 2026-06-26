package com.blaster.crysismod.mixin_interfaces;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.entity.EntityTickList;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public interface ICarryTickManager {

    static void TickEntity(Entity entity, EntityTickList tickList) {
        Entity carrier;
        if ((carrier = ICarriable.Cast(entity).getCarrier()) != null) {
            ICarryTickManager.TickCarriedEntity(carrier, entity, tickList);
        } else if (entity instanceof Player player) {
            Entity carried = ICrysisModPlayer.Cast(player).getCarriedEntity();
            if (carried != null)
                if (!carried.isAlive())
                    ICrysisModPlayer.Cast(player).setCarriedEntity(null);

        }
    }

    private static void TickCarriedEntity(Entity carrier, Entity carriedEntity, EntityTickList tickList){
        ICarriable carried = (ICarriable) carriedEntity;
        if (!carriedEntity.isRemoved() && carried.getCarrier() == carrier) {
            if (carriedEntity instanceof Player || tickList.contains(carriedEntity)) {
                float yRot = carrier.getViewYRot(1.f);
                {
                    carrier.setYRot(yRot);
                    carrier.setYBodyRot(yRot);
                }
                ++carriedEntity.tickCount;
                carriedEntity.setDeltaMovement(Vec3.ZERO);

                if (carriedEntity.canUpdate())
                    carriedEntity.tick();
                if (carriedEntity instanceof Mob mob) {
                    mob.walkAnimation.setSpeed(0);
                    mob.walkAnimation.update(0, 0);
                }
                ICarryTickManager.PositionCarriedEntity(carrier, carriedEntity);
            }
        }
    }

    // copied from vanilla Entity because it was protected
    private static Vec3 CalculateViewVector(float xRot, float yRot) {
        float xRadians = xRot * ((float) Math.PI / 180F);
        float yRadians = -yRot * ((float) Math.PI / 180F);
        float cosY = Mth.cos(yRadians);
        float sinY = Mth.sin(yRadians);
        float cosX = Mth.cos(xRadians);
        float sinX = Mth.sin(xRadians);
        return new Vec3(sinY * cosX, -sinX, cosY * cosX);
    }

    private static Vector3f GetHoldLocation(Entity carrier, Entity entity){
        Vector3f direction = CalculateViewVector(0, carrier.getYRot()).toVector3f();
        {
            Vector3f right = new Vector3f(-direction.z * 0.35f, 0, direction.x * 0.35f);
            direction.mul(0.5f)
                    .add(right)
                    .sub(0, entity.getBbHeight() * 0.85f, 0)
                    .add(carrier.getEyePosition().toVector3f());
        }
        return direction;
    }

    private static void PositionCarriedEntity(Entity carrier, Entity entity) {
        entity.setPos(new Vec3(ICarryTickManager.GetHoldLocation(carrier, entity)));
        float yRot = 180 + carrier.getYRot();
        {
            entity.yRotO = 180 + carrier.yRotO;
            entity.setYRot(yRot);
            entity.setYHeadRot(yRot);
            entity.setYBodyRot(yRot);
        }
    }
}
