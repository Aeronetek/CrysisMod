package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.inventory.arsenal.ArsenalMenu;
import com.blaster.crysismod.inventory.arsenal.ArsenalRecipies;
import com.blaster.crysismod.inventory.arsenal.ArsenalScreen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ArsenalMenuSyncC2SPacket {
    public final ArsenalRecipies.Tab tab;
    public final int recipieIndex;

    public ArsenalMenuSyncC2SPacket(ArsenalRecipies.Tab tab, int recipieIndex) {
        this.tab = tab;
        this.recipieIndex = recipieIndex;
    }

    public ArsenalMenuSyncC2SPacket(FriendlyByteBuf buf) {
        this.tab = ArsenalRecipies.Tab.values()[buf.readInt()];
        this.recipieIndex = buf.readInt();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeInt(this.tab.ordinal());
        buf.writeInt(this.recipieIndex);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();

            if (player == null)
                return;

            AbstractContainerMenu menu = player.containerMenu;

            if (!(menu instanceof ArsenalMenu arsenalMenu))
                return;

            arsenalMenu.receivePacket(this);

        });
        return true;
    }

}
