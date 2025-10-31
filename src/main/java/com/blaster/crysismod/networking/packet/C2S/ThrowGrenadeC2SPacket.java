package com.blaster.crysismod.networking.packet.C2S;


import com.blaster.crysismod.item.custom.FragGrenadeItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ThrowGrenadeC2SPacket {

    public ThrowGrenadeC2SPacket() {

    }

    public ThrowGrenadeC2SPacket(FriendlyByteBuf buf) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
      
                ServerPlayer player = context.getSender();
                if (player == null)
                    return;
                for (int i = 0; i < player.getInventory().getContainerSize(); i++){
                    ItemStack stack = player.getInventory().getItem(i);
                    if (stack.getItem() instanceof FragGrenadeItem item){
                        item.throwGrenade(player.serverLevel(), player, stack);
                        return;
                    }
                }
        

        });
        return true;
    }
}
