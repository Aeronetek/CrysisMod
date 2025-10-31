package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.capabilities.energy.EnergyProvider;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.EnergySyncS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class EnergyAddC2SPacket {

    private final int energyAmount;

    public EnergyAddC2SPacket(int energyAmount) {
        this.energyAmount = energyAmount;
    }

    public EnergyAddC2SPacket(FriendlyByteBuf buf) {
        this.energyAmount = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(energyAmount);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                assert player != null;
                player.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> {
                    energy.addEnergy(Math.abs(this.energyAmount));
                    Messages.sendToPlayer(new EnergySyncS2CPacket(energy.getEnergy()), player);
                });

        });
        return true;
    }

}
