package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class CarriedSyncS2CPacket {
    private final int carrierId;
    private final int targetId;

    public CarriedSyncS2CPacket(@NotNull Entity carrier, @Nullable Entity target) {
        carrierId = carrier.getId();
        if (target != null)
            this.targetId = target.getId();
        else
            this.targetId = -1;
    }

    public CarriedSyncS2CPacket(FriendlyByteBuf buf) {
        targetId = buf.readInt();
        carrierId = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(targetId);
        buf.writeInt(carrierId);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.GetProxy().getLevelOverworld();

            if (level == null)
                return;

            Entity target = level.getEntity(targetId);
            Entity carrier = level.getEntity(carrierId);

            if (carrier == null)
                return;

            if (carrier instanceof Player player)
                ICrysisModPlayer.Cast(player).setCarriedEntity(target);
        });
        return true;
    }
}
