package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.client.Data.ClientEnergyData;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class EnergySyncS2CPacket {
    private final float energy;

    public EnergySyncS2CPacket(float energy) {
            this.energy = energy;
    }

    public EnergySyncS2CPacket(FriendlyByteBuf buf) {
            this.energy = buf.readFloat();
    }

    public void toBytes(FriendlyByteBuf buf) {
            buf.writeFloat(energy);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ClientEnergyData.set(energy);
        });
        return true;
    }
}
