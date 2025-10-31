package com.blaster.crysismod.utilities;

import net.minecraft.world.level.LevelAccessor;

public class Utilities {

	public static String getSideName(LevelAccessor level) {
		return level.isClientSide() ? "Client" : "Server";
	}
	
}
