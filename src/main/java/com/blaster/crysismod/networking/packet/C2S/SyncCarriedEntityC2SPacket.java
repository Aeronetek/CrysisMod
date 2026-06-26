package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;

import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;


public class SyncCarriedEntityC2SPacket {

    public SyncCarriedEntityC2SPacket() {

    }

    public SyncCarriedEntityC2SPacket(FriendlyByteBuf buf) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            Optional<UUID> optionalUUID = ICrysisModPlayer.Cast(player).getCarriedUUID();
            if(optionalUUID.isPresent()) {
                Entity carried = ((ServerLevel) player.level()).getEntity(optionalUUID.get());
                ICrysisModPlayer.Cast(player).setCarriedEntity(carried);
            }

        });
        return true;
    }

}
