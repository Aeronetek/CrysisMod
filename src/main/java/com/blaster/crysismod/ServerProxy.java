package com.blaster.crysismod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.NotNull;

public class ServerProxy implements IProxy {
    /**
     *  ClientProxy: returns true if the 'player' passed in is Minecraft.getInstance().player.
     *  ServerProxy: returns false.
     *  Parameters:
     *   - player: the player to test to see if it is Minecraft.getInstance().player
     * **/
    @Override
    public boolean isMainClientPlayer(Player player) {
        return false;
    }
    /**
     *  ClientProxy: returns Minecraft.getInstance().player.
     *  ServerProxy: returns null.
     * **/
    @Override
    public Player getMainClientPlayer() {
        return null;
    }
    /**
     *  ClientProxy: returns true.
     *  ServerProxy: returns false.
     * **/
    @Override
    public boolean isClientSide(){
        return false;
    }
    /**
     *  ClientProxy: returns false.
     *  ServerProxy: returns true.
     * **/
    @Override
    public boolean isServerSide(){
        return true;
    }
    /**
     *  ClientProxy: returns Minecraft.getInstance().level.
     *  ServerProxy: returns ServerLifecycleHooks.getCurrentServer().overworld().
     * **/
    @Override
    public Level getLevelOverworld() {
        return ServerLifecycleHooks.getCurrentServer().overworld();
    }

    @Override
    public void stopMainClientPlayerFromSprintingIfEquals(@NotNull Player player) {

    }
}
