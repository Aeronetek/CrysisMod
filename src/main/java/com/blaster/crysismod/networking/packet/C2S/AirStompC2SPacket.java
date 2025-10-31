package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.dummy.AirStompEntity;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.TriggerPlayerAnimationS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class AirStompC2SPacket {

    public AirStompC2SPacket() {

    }

    public AirStompC2SPacket(FriendlyByteBuf buf) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player != null) {
                    AirStompEntity entity = new AirStompEntity(ModEntityTypes.AIR_STOMP_ENTITY.get(), player.level(), player);
                    Messages.sendToClients(new TriggerPlayerAnimationS2CPacket(PlayerAnimationStates.AIR_STOMP_END_ANIMATION_ID, player));
                    player.level().addFreshEntity(entity);
                }
        });
        return true;
    }
}
