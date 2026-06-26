package com.blaster.crysismod.utilities;

import net.minecraft.world.entity.player.Abilities;

/*
	A set of unchanging values set to the Vanilla default.
	These can be used to set the Player's abilities back to normal Regardless of if Vanilla changes their values in later versions
	- Note: All Abilities are listed here, but only 'WalkingSpeed' is being used right now.
 */
public class AbilityConstants {
	public static boolean Invulnerable = new Abilities().invulnerable;
	public static boolean Flying = new Abilities().flying;
	public static boolean Mayfly = new Abilities().mayfly;
	public static boolean Instabuild = new Abilities().instabuild;
	public static boolean MayBuild = new Abilities().mayBuild;
	public static float FlyingSpeed = new Abilities().getFlyingSpeed();
	public static float WalkingSpeed = new Abilities().getWalkingSpeed();
}
