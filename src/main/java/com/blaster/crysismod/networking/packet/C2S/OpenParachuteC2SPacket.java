package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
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
                ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);

                if (player != null && !player.onGround() && modPlayer.hasNanosuit()) {
                    Parachute entity = new Parachute(player.level(), player);
                    {
                        player.level().addFreshEntity(entity);
                    }
                    modPlayer.getNanosuit().setParachute(entity);
                }
        });
        return true;
    }
}
