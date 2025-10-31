package com.blaster.crysismod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public interface IProxy {

    /**
     *  returns true if the 'player' passed in is Minecraft.getInstance().player on client side, and false on server side
     *  Parameters:
     *   - player: the player to test to see if it is Minecraft.getInstance().player
     * **/
    boolean isMainClientPlayer(Player player);
    /**
     *  returns Minecraft.getInstance().player on client side, and null on server side
     * **/
    Player getMainClientPlayer();

    /**
     * returns true if the code that is running is on a client (i.e. an instance of minecraft that renders things)
     * returns false if the code that is running is on a server (i.e. an instance of minecraft that only runs game logic for players to join)
     * **/
    boolean isClientSide();
    /**
     * returns false if the code that is running is on a client (i.e. an instance of minecraft that renders things)
     * returns true if the code that is running is on a server (i.e. an instance of minecraft that only runs game logic for players to join)
     * **/
    boolean isServerSide();
    /**
     * returns the client side level that is currently in play
     *  - Note: will be null on the server side
     * **/
    @Nullable Level getLevel();
}
