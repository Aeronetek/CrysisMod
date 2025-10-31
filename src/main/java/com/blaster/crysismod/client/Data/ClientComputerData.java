package com.blaster.crysismod.client.Data;

import com.blaster.crysismod.block.custom.IntelComputerBlock;
import com.blaster.crysismod.block.entity.IntelComputerBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class ClientComputerData {

    public static BlockPos NearestComputerPos = null;


    public static void set(BlockPos pos) {
        NearestComputerPos = pos;
    }

    public static BlockPos getNearestComputerPos() {
        return NearestComputerPos;
    }

    public static BlockState getState() {
           Minecraft instance = Minecraft.getInstance();
		if (instance.level != null && NearestComputerPos != null)
            return instance.level.getBlockState(NearestComputerPos);
        else
            return null;

    }

    public static IntelComputerBlock getComputerBlock() {
        if (getState() != null && getState().getBlock() instanceof IntelComputerBlock)
            return (IntelComputerBlock) getState().getBlock();
        else if (NearestComputerPos != null) {
            set(null);
            return null;
        } else
            return null;
    }

    public static IntelComputerBlockEntity getComputerBlockEntity() {
        Minecraft instance = Minecraft.getInstance();
		if (instance.level != null && instance.level.getBlockEntity(NearestComputerPos) instanceof IntelComputerBlockEntity)
            return (IntelComputerBlockEntity) instance.level.getBlockEntity(NearestComputerPos);
        else if (NearestComputerPos != null) {
            set(null);
            return null;
        } else
            return null;
    }

}
