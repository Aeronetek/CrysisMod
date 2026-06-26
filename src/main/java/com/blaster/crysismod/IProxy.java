package com.blaster.crysismod;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public interface IProxy {

    /**
     *  ClientProxy: returns true if the 'player' passed in is Minecraft.getInstance().player.
     *  ServerProxy: returns false.
     *  Parameters:
     *   - player: the player to test to see if it is Minecraft.getInstance().player
     * **/
    boolean isMainClientPlayer(Player player);
    /**
     *  ClientProxy: returns Minecraft.getInstance().player.
     *  ServerProxy: returns null.
     * **/
    Player getMainClientPlayer();

    /**
     *  ClientProxy: returns true.
     *  ServerProxy: returns false.
     * **/
    boolean isClientSide();
    /**
     *  ClientProxy: returns false.
     *  ServerProxy: returns true.
     * **/
    boolean isServerSide();
    /**
     *  ClientProxy: returns Minecraft.getInstance().level.
     *  ServerProxy: returns ServerLifecycleHooks.getCurrentServer().overworld().
     * **/
    @Nullable Level getLevelOverworld();

    /**
     *  ClientProxy: unpresses the sprint key if (Minecraft.getInstance().player == player).
     *  ServerProxy: does nothing
     * **/
    void stopMainClientPlayerFromSprintingIfEquals(@NotNull Player player);
}
