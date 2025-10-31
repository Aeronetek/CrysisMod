package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.networking.Messages;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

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
                ItemStack stack = NanosuitUtilities.getNanosuitChestItemStack(player);
                if (stack == null)
                    return;

                Nanosuit suit = NanosuitUtilities.getNanosuit(player);
                if (suit != null) {
                    SuitMode mode = SuitMode.translateModeFromInt(this.mode);

                    suit.onSuitModeSwitchServer(stack, mode);
                }
        });

        return true;
    }
    
    public static void send(Player player, int mode) {
        if (player == null)
            return;
        ItemStack stack = NanosuitUtilities.getNanosuitChestItemStack(player);
        if (stack == null)
            return;
        Nanosuit suit = NanosuitUtilities.getNanosuit(player);

        if (suit != null) {
            SuitMode suitMode = SuitMode.translateModeFromInt(mode);

            suit.onSuitModeSwitchClient(stack, suitMode);
        }

    	Messages.sendToServer(new SuitModeSwitchC2SPacket(mode));
    }
    public static void send(Player player, SuitMode mode) {
    	send(player, mode.getModeNumber());
    }

}
