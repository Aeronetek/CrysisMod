package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.CarriedSyncS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ThrowEntityC2SPacket {

    private final Vec3 velocity;

    public static void Send(Vec3 velocity) {
        if (ICrysisModPlayer.Cast(CrysisMod.GetProxy().getMainClientPlayer()).hasCarriedEntity())
            Messages.sendToServer(new ThrowEntityC2SPacket(velocity));
    }

    private ThrowEntityC2SPacket(Vec3 velocity) {
        this.velocity = velocity;
    }

    public ThrowEntityC2SPacket(FriendlyByteBuf buf) {
        this.velocity = new Vec3(buf.readVector3f());
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeVector3f(velocity.toVector3f());
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            Entity entity = ICrysisModPlayer.Cast(player).getCarriedEntity();
            if (entity == null)
                return;

            ICrysisModPlayer.Cast(player).setCarriedEntity(null);

            Messages.sendToClients(new CarriedSyncS2CPacket(player, null));

            entity.stopRiding();

            entity.setDeltaMovement(velocity);

            entity.moveTo(player.getEyePosition());

        });
        return true;
    }
}
