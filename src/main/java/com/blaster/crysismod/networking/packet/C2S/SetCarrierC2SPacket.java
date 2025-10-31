package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SetCarrierC2SPacket {
    private final int targetId, carrierId;

    public SetCarrierC2SPacket(Entity target, Entity carrier) {
        this.targetId = target.getId();
        this.carrierId = carrier.getId();
    }

    public SetCarrierC2SPacket(FriendlyByteBuf buf) {
        this.targetId = buf.readInt();
        this.carrierId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(targetId);
        buf.writeInt(carrierId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            ServerLevel level = player.serverLevel();

            Entity target = level.getEntity(this.targetId);
            if (target == null)
                return;
            Entity carrier = level.getEntity(this.carrierId);

            ((ICarriable)target).setCarrier(carrier);
        });
        return true;
    }
}
