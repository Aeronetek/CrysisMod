package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.SuitModeSwitchS2CPacket;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class SuitModeSwitchC2SPacket {
    private final int mode;

    // private because you should use SuitModeSwitchC2SPacket.send() instead
    private SuitModeSwitchC2SPacket(int mode) {
        this.mode = mode;
    }

    public SuitModeSwitchC2SPacket(FriendlyByteBuf buf) {
        mode = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
            buf.writeInt(mode);
    }

    public Boolean handle(Supplier<NetworkEvent.Context> supplier) {

        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null)
                return;

            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
            if (!modPlayer.hasNanosuit()) {
                modPlayer.setNanosuit(NanosuitUtilities.ForceGetNanosuitChestplate(modPlayer.get()).createNanosuit(modPlayer.get()));
            }

            @NotNull Nanosuit nanosuit = modPlayer.getNanosuit();
            {
                SuitMode mode = SuitMode.TranslateModeFromInt(this.mode);

                nanosuit.switchSuitModeServer(mode);
            }

            Messages.sendToAllNearbyPlayers(new SuitModeSwitchS2CPacket(player, this.mode), player, 64.0D);
        });

        return true;
    }
    
    public static void Send(Player player, int mode) {
        if (player == null)
            return;

        Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
        if (suit != null) {
            SuitMode suitMode = SuitMode.TranslateModeFromInt(mode);

            suit.switchSuitModeClient(suitMode);
        }

    	Messages.sendToServer(new SuitModeSwitchC2SPacket(mode));
    }
    public static void Send(Player player, SuitMode mode) {
    	Send(player, mode.getModeNumber());
    }

}
