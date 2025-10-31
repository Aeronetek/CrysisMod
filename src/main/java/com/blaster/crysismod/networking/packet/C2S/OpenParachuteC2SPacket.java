package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.TriggerPlayerAnimationS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class OpenParachuteC2SPacket {

    public OpenParachuteC2SPacket() {

    }

    public OpenParachuteC2SPacket(FriendlyByteBuf buf) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player != null && !player.onGround()) {
                    Parachute entity = new Parachute(player.level(), player);
                    player.level().addFreshEntity(entity);
                    PlayerData.setParachute(player, entity);
                }
        });
        return true;
    }
}
