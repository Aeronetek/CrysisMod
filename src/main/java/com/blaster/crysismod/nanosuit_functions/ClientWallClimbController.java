package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.TriggerPlayerAnimationC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class ClientWallClimbController {
	
    private static final int MAX_CLIMB_COOL_DOWN = 10;

    public static Vec3 climbToLocation = null;
    public static int climbCoolDown = 0;

    public static void tick(Player player) {
        if (climbToLocation != null) {
            Vec3 pos = player.getPosition(1.0f);

            if ( Math.abs(player.getDeltaMovement().lengthSqr()) < 0.01
                    || ((int) pos.x == (int) climbToLocation.x
                    &&  (int) pos.y == (int) climbToLocation.y
                    &&  (int) pos.z == (int) climbToLocation.z)) {
                climbToLocation = null;
                player.setDeltaMovement(player.getDeltaMovement().scale(0.25));
            }
            if (climbToLocation != null) {
                player.setDeltaMovement(
                        new Vec3(
                                (float) -(player.getX() - climbToLocation.x),
                                (float) -(player.getY() - climbToLocation.y),
                                (float) -(player.getZ() - climbToLocation.z)
                        ).normalize().scale(0.5f)
                );
            }
        } else if (climbCoolDown > 0) {
            climbCoolDown--;
        }
    }

    public static boolean isClimbing() {
        return climbToLocation != null;
    }

    public static void tryClimb() {
        Minecraft instance = Minecraft.getInstance();
        Player player = instance.player;
        if (ClientWallClimbController.climbCoolDown == 0)
            if (NanosuitUtilities.HasANanosuitArmorSet(player)) {
                Level level = player.level();

                Vector3f playerHeadPos = new Vector3f((float) player.getX(), (float) player.getY() + 1, (float) player.getZ());
                Vector3f lookDirection = player.getLookAngle().toVector3f(); {
                    lookDirection.add(0, -lookDirection.y(), 0).normalize().mul(1.25f);
                }
                Vector3f posAhead = new Vector3f(playerHeadPos).add(lookDirection);

                BlockPos pos = new BlockPos((int) Math.floor(playerHeadPos.x()), (int) Math.floor(playerHeadPos.y()), (int) Math.floor(playerHeadPos.z())); {
                    // check for block to grab
                    if (!level.getBlockState(pos).isSolid()) // if can't grab onto block at head position
                        pos = pos.below(); // try feet
                    if (!level.getBlockState(pos).isSolid()) { // if cant grab there either
                        pos = new BlockPos((int) Math.floor(posAhead.x()), (int) Math.floor(posAhead.y()), (int) Math.floor(posAhead.z())); // try in front of the head
                        if (!level.getBlockState(pos).isSolid()) { // and lastly
                            pos = pos.below(); // try in front of the feet
                        }
                    }
                }

                if (level.getBlockState(pos).isSolid()) {
                    BlockPos above = new BlockPos((int) Math.floor(posAhead.x), (int) Math.floor(posAhead.y), (int) Math.floor(posAhead.z)).above();
                    BlockPos aboveAbove = above.above();

                    if (!level.getBlockState(above).isSolid() && !level.getBlockState(aboveAbove).isSolid()) {
                        Vec3 climbToLocation = new Vec3(above.getX() + 0.5, above.getY() + 0.5, above.getZ() + 0.5);
                        ClientWallClimbController.climbToLocation = climbToLocation;
                        climbCoolDown = MAX_CLIMB_COOL_DOWN;
                        player.setDeltaMovement(
                                new Vec3(
                                        (float) -(player.getX() - climbToLocation.x),
                                        (float) -(player.getY() - climbToLocation.y),
                                        (float) -(player.getZ() - climbToLocation.z)
                                ).normalize().scale(0.5f)
                        );

                        player.swing(InteractionHand.MAIN_HAND);
                        Messages.sendToServer(new TriggerPlayerAnimationC2SPacket(PlayerAnimationStates.PULL_UP_ANIMATION_ID));
                        instance.options.keyJump.setDown(false);
                    }
                }
            }
    }
}
