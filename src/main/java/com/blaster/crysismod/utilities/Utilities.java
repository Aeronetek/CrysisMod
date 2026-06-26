package com.blaster.crysismod.utilities;

import net.minecraft.world.level.LevelAccessor;

public class Utilities {

	public static String GetSideName(LevelAccessor level) {
		return level.isClientSide() ? "Client" : "Server";
	}
	
}
