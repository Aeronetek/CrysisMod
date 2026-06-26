package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class TriggerPlayerAnimationS2CPacket {

    byte animationId;
    UUID player;

    public TriggerPlayerAnimationS2CPacket(byte animationId, Player playerBeingAnimated) {
        this.animationId = animationId;
        this.player = playerBeingAnimated.getUUID();
    }

    public TriggerPlayerAnimationS2CPacket(FriendlyByteBuf buf) {
        this.animationId = buf.readByte();
        this.player = buf.readUUID();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeByte(this.animationId);
        buf.writeUUID(this.player);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {

            Level level = CrysisMod.GetProxy().getLevelOverworld();
            Player player = level.getPlayerByUUID(this.player);

            if (player != null) {
                PlayerAnimationStates states = PlayerAnimationStates.get(player);
                states.handleAnimationPacket(animationId);
            }
        });
        return true;
    }

}
