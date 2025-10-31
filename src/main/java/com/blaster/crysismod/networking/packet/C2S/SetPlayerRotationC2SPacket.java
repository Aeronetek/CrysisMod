package com.blaster.crysismod.networking.packet.C2S;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SetPlayerRotationC2SPacket {
    private final float xRot;
    private final float yRot;

    public SetPlayerRotationC2SPacket(float xRot, float yRot, Player player) {
        this.xRot = xRot;
        this.yRot = yRot;

        player.setXRot(xRot);
        player.setYHeadRot(yRot);
        player.setYRot(yRot);
    }

    public SetPlayerRotationC2SPacket(FriendlyByteBuf buf) {
        this.xRot = buf.readFloat();
        this.yRot = buf.readFloat();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeFloat(this.xRot);
        buf.writeFloat(this.yRot);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            player.setXRot(xRot);
            player.setYHeadRot(yRot);
            player.setYRot(yRot);
        });
        return true;
    }

}
