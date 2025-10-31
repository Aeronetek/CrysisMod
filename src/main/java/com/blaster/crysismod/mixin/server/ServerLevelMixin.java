package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.mixin_interfaces.ICarryTickManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.entity.EntityTickList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public class ServerLevelMixin implements ICarryTickManager {
    @Shadow @Final
    final EntityTickList entityTickList = new EntityTickList();

    ServerLevel getThis() {
        return (ServerLevel) (Object) this;
    }
    @Inject(method = "tickNonPassenger", at=@At("RETURN"))
    public void tickNonPassenger(Entity entity, CallbackInfo ci) {
        Entity carrier;
        if ((carrier = ICarriable.get(entity).getCarrier()) != null) {
            this.tickCarriedEntity(carrier, entity);
        } else if (entity instanceof Player player) {
            Entity carried = ICrysisModPlayer.get(player).getCarriedEntity();
            if (carried != null)
                if (!carried.isAlive())
                    ICrysisModPlayer.get(player).setCarriedEntity(null);
        }
    }

    @Override
    public void tickCarriedEntity(Entity carryingEntity, Entity carriedEntity) {
        ICarriable carried = (ICarriable) carriedEntity;
        if (!carriedEntity.isRemoved() && carried.getCarrier() == carryingEntity) {
            if (carriedEntity instanceof Player || this.entityTickList.contains(carriedEntity)) {
//                carriedEntity.setOldPosAndRot();
                ++carriedEntity.tickCount;
                if (carriedEntity.canUpdate())
                    carried.carryTick();
            }
        }
    }
}
