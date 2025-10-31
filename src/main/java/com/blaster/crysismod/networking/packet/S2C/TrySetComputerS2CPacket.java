package com.blaster.crysismod.networking.packet.S2C;

import com.blaster.crysismod.block.custom.IntelComputerBlock;
import com.blaster.crysismod.client.Data.ClientComputerData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TrySetComputerS2CPacket {
    private final BlockPos pos;

    public TrySetComputerS2CPacket(BlockPos pos) {
        this.pos = pos;
    }

    public TrySetComputerS2CPacket(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBlockPos(pos);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
         
                Minecraft instance = Minecraft.getInstance();
				LocalPlayer player = instance.player;
                if (player != null) {

                    Level level = player.level();

                    BlockState blockState = level.getBlockState(pos);

                    if (blockState.getBlock() instanceof IntelComputerBlock)
                        if (ClientComputerData.getNearestComputerPos() == null || 
                        	player.distanceToSqr(pos.getCenter()) < player.distanceToSqr(ClientComputerData.getNearestComputerPos().getCenter()))
                            ClientComputerData.set(pos);
                }
           

        });
        return true;
    }
}
