package com.blaster.crysismod.networking.packet.S2C;

import java.util.function.Supplier;

import com.blaster.crysismod.block.entity.IntelComputerBlockEntity;
import com.blaster.crysismod.entity.living.Soldier;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

public class ComputerSyncHandelingSoldierS2CPacket {
	
	private final int soldierID;
	private final BlockPos computerPos;
	
	public ComputerSyncHandelingSoldierS2CPacket(Soldier soldier, IntelComputerBlockEntity entity){
		soldierID = soldier.getId();
		computerPos = entity.getBlockPos();
	}
	public ComputerSyncHandelingSoldierS2CPacket(FriendlyByteBuf buf) {
		soldierID = buf.readInt();
		computerPos = buf.readBlockPos();

	}
	public void toBytes(FriendlyByteBuf buf) {
		buf.writeInt(soldierID);
		buf.writeBlockPos(computerPos);
	}
	public boolean handle(Supplier<NetworkEvent.Context> supplier) {
		NetworkEvent.Context context = supplier.get();
		context.enqueueWork(()->{
			Minecraft instance = Minecraft.getInstance();
			
			BlockEntity blockEntity = instance.level.getBlockEntity(computerPos);
			
			if (!(blockEntity instanceof IntelComputerBlockEntity computer))
				return;
			
			Entity entity = instance.level.getEntity(soldierID);
			
			if (!(entity instanceof Soldier soldier)) 
				return;
			
			computer.setHandelingSoldier(soldier);
		});
		
		return true;
	}
}
