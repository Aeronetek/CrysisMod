package com.blaster.crysismod.mixin.server;

import com.blaster.crysismod.mixin_interfaces.ICarryTickManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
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

    @Inject(method = "tickNonPassenger", at=@At("RETURN"))
    public void tickNonPassenger(Entity entity, CallbackInfo ci) {
        ICarryTickManager.TickEntity(entity, this.entityTickList);
    }
}
