package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class EnergySyncS2CPacket {
    private final float energy;
    private final UUID player;

    public EnergySyncS2CPacket(float energy, Player player) {
        this.energy = energy;
        this.player = player.getUUID();
    }

    public EnergySyncS2CPacket(FriendlyByteBuf buf) {
        this.energy = buf.readFloat();
        this.player = buf.readUUID();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeFloat(this.energy);
        buf.writeUUID(this.player);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.GetProxy().getLevelOverworld();
            if (level == null)
                return;
            ICrysisModPlayer player = ICrysisModPlayer.Cast(level.getPlayerByUUID(this.player));
            if (player != null && player.hasNanosuit()) {
                player.getNanosuit().setEnergy(this.energy);
            }
        });
        return true;
    }
}
