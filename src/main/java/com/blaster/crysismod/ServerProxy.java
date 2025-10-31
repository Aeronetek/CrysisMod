package com.blaster.crysismod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ServerProxy implements IProxy {
    @Override
    public boolean isMainClientPlayer(Player player) {
        return false;
    }

    @Override
    public Player getMainClientPlayer() {
        return null;
    }
    /**
     * returns true if the code that is running is on a client (i.e. an instance of minecraft that renders things)
     * returns false if the code that is running is on a server (i.e. an instance of minecraft that only runs game logic for players to join)
     * **/
    @Override
    public boolean isClientSide(){
        return false;
    }
    /**
     * returns false if the code that is running is on a client (i.e. an instance of minecraft that renders things)
     * returns true if the code that is running is on a server (i.e. an instance of minecraft that only runs game logic for players to join)
     * **/
    @Override
    public boolean isServerSide(){
        return true;
    }
    /**
     * returns the level that is currently in play
     *  - Note: can be null
     * **/
    @Override
    public Level getLevel() {
        return null;
    }
}
