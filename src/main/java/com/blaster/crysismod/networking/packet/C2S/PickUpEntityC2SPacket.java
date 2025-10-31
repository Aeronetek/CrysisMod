package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.mixin_interfaces.ICarriable;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.CarriedSyncS2CPacket;
import com.blaster.crysismod.networking.packet.S2C.CarrierSyncS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasANanosuitArmorSet;

public class PickUpEntityC2SPacket {
    private final int id;

    public PickUpEntityC2SPacket(Entity entity) {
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
                if (hasANanosuitArmorSet(player)) {
                    ICrysisModPlayer.get(player).setCarriedEntity(livingEntity);
                    ICarriable.get(livingEntity).setCarrier(player);

                    Messages.sendToClients(new CarrierSyncS2CPacket(entity, player));
                    Messages.sendToClients(new CarriedSyncS2CPacket(player, entity));

                    if (livingEntity instanceof Mob mob) {
                        mob.setNoAi(true);
                    }
                }
        });
        return true;
    }
}
