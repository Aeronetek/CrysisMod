package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.item.custom.MinigunItem;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SetMainHandMinigunSpinningC2SPacket {
	private final boolean spin;

    public SetMainHandMinigunSpinningC2SPacket(boolean spin) {
	  	this.spin = spin;
    }

    public SetMainHandMinigunSpinningC2SPacket(FriendlyByteBuf buf) {
    	this.spin = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
    	buf.writeBoolean(spin);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                ItemStack stack = player.getMainHandItem();
                if (player != null) {
                	if (stack.getItem() instanceof MinigunItem item) {
                		item.setSpinning(spin, stack);
                	}
                }
        });
        return true;
    }
}
