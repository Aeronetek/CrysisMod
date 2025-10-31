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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ThrowEntityC2SPacket {

//    private static Vector3f getHoldLocation(Player player, Entity entity){
//        Vector3f direction = ClientNanoSuitEvents.calculateViewVector(0, player.yBodyRot).toVector3f();
//
//        Vector3f right = new Vector3f(-direction.z, direction.y, direction.x).mul(0.55f);
//        direction.mul(0.5f).add(right).sub(0, entity.getBbHeight() * 0.85f, 0);
//        return direction;
//    }

    private final Vec3 velocity;

    public ThrowEntityC2SPacket(Vec3 velocity) {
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

            ServerLevel level = (ServerLevel) player.level();

            Entity entity = ICrysisModPlayer.get(player).getCarriedEntity();
            if (entity == null)
                return;

            ICrysisModPlayer.get(player).setCarriedEntity(null);
            ICarriable.get(entity).setCarrier(null);

            Messages.sendToClients(new CarrierSyncS2CPacket(entity, null));
            Messages.sendToClients(new CarriedSyncS2CPacket(player, null));

            entity.stopRiding();

            if (entity instanceof Mob mob){
                mob.setNoAi(false);
            }

            entity.setDeltaMovement(velocity);

            entity.moveTo(player.getEyePosition());

        });
        return true;
    }
}
