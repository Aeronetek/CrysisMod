package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.block.custom.IntelComputerBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SetDownloadingC2SPacket {
    private final BlockPos pos;
    private final boolean downloading;
    
    public SetDownloadingC2SPacket(BlockPos pos, boolean downloading) {
        this.pos = pos;
        this.downloading = downloading;
    }

    public SetDownloadingC2SPacket(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
        this.downloading = buf.readBoolean();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBlockPos(pos);
        buf.writeBoolean(downloading);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
       
                ServerPlayer player = context.getSender();
                if (player != null) {
                    ServerLevel level = player.serverLevel();

                    BlockState blockState = level.getBlockState(pos);

                    if (blockState.getBlock() instanceof IntelComputerBlock block) {
                        block.setDownloading(level, pos, downloading);
                        if (downloading) {
                    		var blockEntity = block.asEntity(pos, level);
                    		blockEntity.setTarget(player);
                    		blockEntity.deployMindlessDrones();
                    	}
                    }
                }
        

        });
        return true;
    }
}
