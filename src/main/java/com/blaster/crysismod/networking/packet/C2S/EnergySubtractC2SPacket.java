package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.capabilities.energy.EnergyProvider;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.EnergySyncS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class EnergySubtractC2SPacket {
    private final float energy;

    public EnergySubtractC2SPacket(float energy) {
        this.energy = energy;
    }

    public EnergySubtractC2SPacket(FriendlyByteBuf buf) {
        this.energy = buf.readFloat();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeFloat(energy);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                assert player != null;
                player.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> {
                    energy.subtractEnergy(Math.abs(this.energy));
                    Messages.sendToPlayer(new EnergySyncS2CPacket(energy.getEnergy()), player);
                });
           
        });
        return true;
    }
}
