package com.blaster.crysismod.client.animations;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public interface PlayerAnimationStates {

    public static final byte CLAP_ANIMATION_ID = 0;
    public static final byte LOOK_AROUND_ANIMATION_ID = 1;
    public static final byte AIR_STOMP_BEGIN_ANIMATION_ID = 2;
    public static final byte AIR_STOMP_END_ANIMATION_ID = 3;
    public static final byte PULL_UP_ANIMATION_ID = 4;

    float getAirstompSpeed();
    void setAirstompSpeed(float speed);

    AnimationState getClapState();
    AnimationState getPullUp();
    ModPlayerAnimationState getLookAroundState();
    ModPlayerAnimationState getAirStompBegin();
    ModPlayerAnimationState getAirStompEnd();

    float getAnimationTicks();
    void setAnimationTicks(float animationTicks);

    default Player getPlayer() {
        return (Player) this;
    }

    // returns true if any animation is running.
    default boolean hasActiveAnimation(){
        return getClapState().isStarted() || getPullUp().isStarted() || getLookAroundState().isStarted() || getAirStompEnd().isStarted() || getAirStompBegin().isStarted();
    }

    default void handleAnimationPacket(byte animationId) {
        switch (animationId) {
            case CLAP_ANIMATION_ID -> getClapState().start((int) getAnimationTicks());
            case LOOK_AROUND_ANIMATION_ID -> getLookAroundState().start((int) getAnimationTicks());
            case AIR_STOMP_END_ANIMATION_ID -> { getAirStompBegin().stop(); getAirStompEnd().start((int) getAnimationTicks()); }
            case AIR_STOMP_BEGIN_ANIMATION_ID -> {
                Player player = this.getPlayer();
                getAirStompBegin().start((int) getAnimationTicks());

                float height = 0;
                Level level = player.level();

                for (int y = player.getBlockY(); y > -64; y--){
                    if (level.getBlockState(new BlockPos(player.getBlockX(), y, player.getBlockZ())).isSolid())
                        break;
                    height++;
                }

                this.setAirstompSpeed(
                        Math.max(20.0f / height, 1.0f)
                );

            }
            case PULL_UP_ANIMATION_ID -> getPullUp().start((int) getAnimationTicks());
        }
    }


    static PlayerAnimationStates get(Player player) {
        return (PlayerAnimationStates) player;
    }

}
