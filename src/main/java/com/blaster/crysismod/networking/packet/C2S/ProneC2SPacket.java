package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.Data.PlayerData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ProneC2SPacket {
    private boolean prone;

    public ProneC2SPacket(boolean prone) {
        this.prone = prone;
    }

    public ProneC2SPacket(FriendlyByteBuf buf) {
        prone = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBoolean(prone);
    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {

        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player != null) {
                    PlayerData.setProne(player, prone);
                }
        });

        return true;
    }

}
