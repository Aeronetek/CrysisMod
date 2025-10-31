package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.mixin_interfaces.ICarryTickManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.entity.EntityTickList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin implements ICarryTickManager {

    @Shadow @Final
    final EntityTickList tickingEntities = new EntityTickList();

    @Shadow public abstract List<AbstractClientPlayer> players();

    ClientLevel getThis() {
        return (ClientLevel) (Object) this;
    }

    // in vanilla this method is used to tick passengers on a 'non-passenger'
    // so I've told it here to also tick carried entities at the same time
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

    public void tickCarriedEntity(Entity carryingEntity, Entity carriedEntity) {
        ICarriable carried = (ICarriable) carriedEntity;
        if (!carriedEntity.isRemoved() && carried.getCarrier() == carryingEntity) {
            if (carriedEntity instanceof Player || this.tickingEntities.contains(carriedEntity)) {
//                carriedEntity.setOldPosAndRot();
                ++carriedEntity.tickCount;
                carried.carryTick();
            }
        }
    }
}
