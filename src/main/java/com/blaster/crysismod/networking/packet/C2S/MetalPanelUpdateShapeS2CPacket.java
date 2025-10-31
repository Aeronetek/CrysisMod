package com.blaster.crysismod.networking.packet.C2S;

import com.blaster.crysismod.block.custom.MetalPanelBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class MetalPanelUpdateShapeS2CPacket {
    private final BlockPos pos;

    public MetalPanelUpdateShapeS2CPacket(BlockPos pos) {
        this.pos = pos;
    }

    public MetalPanelUpdateShapeS2CPacket(FriendlyByteBuf buf) {
        this.pos = buf.readBlockPos();
    }

    public void toBytes(FriendlyByteBuf buf) {
        buf.writeBlockPos(pos);
    }

    public boolean handle(Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context context = supplier.get();
        context.enqueueWork(() -> {
          
                Player player = context.getSender();
                if (player != null) {
                    Level level = player.level();
                    if (level.getBlockState(pos).getBlock() instanceof MetalPanelBlock block) {
                        BlockState state = level.getBlockState(pos);
                        block.updateShape(state, Direction.UP, state, level, pos, pos);
                    }
                }
            
        });
        return true;
    }
}