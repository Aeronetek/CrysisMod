package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICarryTickManager;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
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

    // in vanilla this method is used to tick passengers on a 'non-passenger'
    // so I've told it here to also tick carried entities at the same time
    @Inject(method = "tickNonPassenger", at=@At("RETURN"))
    public void tickNonPassenger(Entity entity, CallbackInfo ci) {
        ICarryTickManager.TickEntity(entity, this.tickingEntities);
    }
}
