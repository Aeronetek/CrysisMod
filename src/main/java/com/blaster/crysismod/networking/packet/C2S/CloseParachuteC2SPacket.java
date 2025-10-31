package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.entity.vehicle.Parachute;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class CloseParachuteC2SPacket {

    public CloseParachuteC2SPacket() {

    }

    public CloseParachuteC2SPacket(FriendlyByteBuf buf) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player != null) {
                    Parachute parachute = PlayerData.getParachute(player);
                    if (parachute != null)
                        parachute.close();
                }
        });
        return true;
    }
}
