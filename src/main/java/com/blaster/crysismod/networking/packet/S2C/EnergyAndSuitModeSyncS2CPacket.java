package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class EnergyAndSuitModeSyncS2CPacket {
    UUID player;
    float energy;
    SuitMode suitMode;

    public EnergyAndSuitModeSyncS2CPacket(Player player, float energy, SuitMode suitMode) {
        this.player = player.getUUID();
        this.energy = energy;
        this.suitMode = suitMode;
    }

    public EnergyAndSuitModeSyncS2CPacket(FriendlyByteBuf buf) {
        this.player = buf.readUUID();
        this.energy = buf.readFloat();
        this.suitMode = SuitMode.TranslateModeFromInt(buf.readInt());
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeUUID(this.player);
        buf.writeFloat(this.energy);
        buf.writeInt(SuitMode.TranslateModeToInt(this.suitMode));
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            Level level = CrysisMod.GetProxy().getLevelOverworld();
            if (level == null)
                return;

            ICrysisModPlayer player = ICrysisModPlayer.Cast(level.getPlayerByUUID(this.player));
            if (player == null)
                return;

            if (!player.hasNanosuit()) {
                player.setNanosuit(
                    NanosuitUtilities.ForceGetNanosuitChestplate(player.get())
                            .createNanosuit(player.get())
                );
            }

            player.getNanosuit().setEnergy(this.energy);
            player.getNanosuit().switchSuitModeClient(this.suitMode);
        });
        return true;
    }
}
