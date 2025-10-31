package com.blaster.crysismod.networking.packet.S2C;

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
            Level level = null;
            // 'Minecraft.getInstance().level' will trigger a class load since it is of type 'ClientLevel'
            // 'Minecraft.getInstance().cameraEntity' will not trigger a class load since it is of type 'Entity'
            // 'Minecraft.getInstance().cameraEntity.level()' will not trigger a class load since it is of type 'Level'
            // I don't know how the 'Minecraft.getInstance()' part doesn't trigger a 'Minecraft' class load but it doesn't
            Minecraft instance = Minecraft.getInstance();
            if (instance.cameraEntity != null)
                level = instance.cameraEntity.level();

            if (level == null)
                return;

            Entity target = level.getEntity(targetId);
            Entity carrier = level.getEntity(carrierId);

            if (carrier == null)
                return;

            if (carrier instanceof Player player)
                ICrysisModPlayer.get(player).setCarriedEntity(target);
        });
        return true;
    }
}
