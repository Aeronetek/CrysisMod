package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.TriggerPlayerAnimationS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TriggerPlayerAnimationC2SPacket {

    byte animationId;

    public TriggerPlayerAnimationC2SPacket(byte animationId) {
        this.animationId = animationId;
    }

    public TriggerPlayerAnimationC2SPacket(FriendlyByteBuf buf) {
        animationId = buf.readByte();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeByte(animationId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Player player = context.getSender();
            Messages.sendToClients(new TriggerPlayerAnimationS2CPacket(animationId, player));

        });
        return true;
    }

}
