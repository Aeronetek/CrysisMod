package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import net.minecraft.network.FriendlyByteBuf;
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
            ICrysisModPlayer player = ICrysisModPlayer.Cast(context.getSender());
            if (player != null && player.hasNanosuit()) {
                Nanosuit nanosuit = player.getNanosuit();
                Parachute parachute = nanosuit.getParachute();
                if (parachute != null)
                    parachute.close();
            }
        });
        return true;
    }
}
