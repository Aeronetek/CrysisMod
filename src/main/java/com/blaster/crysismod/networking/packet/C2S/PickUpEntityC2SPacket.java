package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.CarriedSyncS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.HasANanosuitArmorSet;

public class PickUpEntityC2SPacket {
    private final int id;

    public static void Send(Entity toPickup) {
        if (!ICarriable.Cast(toPickup).isCarried())
            Messages.sendToServer(new PickUpEntityC2SPacket(toPickup));
    }

    private PickUpEntityC2SPacket(Entity entity) {
        this.id = entity.getId();
    }

    public PickUpEntityC2SPacket(FriendlyByteBuf buf) {
        this.id = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(id);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            ServerLevel level = player.serverLevel();

            Entity entity = level.getEntity(this.id);
            if (entity == null)
                return;

            if (entity instanceof LivingEntity livingEntity)
                if (HasANanosuitArmorSet(player)) {
                    ICrysisModPlayer.Cast(player).setCarriedEntity(livingEntity);

                    Messages.sendToClients(new CarriedSyncS2CPacket(player, entity));
                }
        });
        return true;
    }
}
