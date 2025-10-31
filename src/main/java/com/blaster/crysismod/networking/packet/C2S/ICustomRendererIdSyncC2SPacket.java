package com.blaster.crysismod.networking.packet.C2S;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ICustomRendererIdSyncC2SPacket {
    private final long id;

    public ICustomRendererIdSyncC2SPacket(long id) {
        this.id = id;
    }

    public ICustomRendererIdSyncC2SPacket(FriendlyByteBuf buf) {
        this.id = buf.readLong();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeLong(id);
    }
    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            if (player == null)
                return;

            player.getMainHandItem().getOrCreateTag().putLong("ICustomRenderer", id);
        });
        return true;
    }

}
