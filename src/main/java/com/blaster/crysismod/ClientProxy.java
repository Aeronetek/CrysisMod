package com.blaster.crysismod;

import com.blaster.crysismod.client.model.NanosuitModel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ClientProxy implements IProxy {

    private static NanosuitModel<LivingEntity> FIRST_PERSON_NANOSUIT_MODEL = null;

    public static NanosuitModel<LivingEntity> GetFirstPersonNanosuitModel() {
        if (FIRST_PERSON_NANOSUIT_MODEL == null)
            FIRST_PERSON_NANOSUIT_MODEL = new NanosuitModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NanosuitModel.LAYER_LOCATION));
        return FIRST_PERSON_NANOSUIT_MODEL;
    }
    /**
     *  ClientProxy: returns true if the 'player' passed in is Minecraft.getInstance().player.
     *  ServerProxy: returns false.
     *  Parameters:
     *   - player: the player to test to see if it is Minecraft.getInstance().player
     * **/
    @Override
    public boolean isMainClientPlayer(Player player) {
        return player == Minecraft.getInstance().player;
    }
    /**
     *  ClientProxy: returns Minecraft.getInstance().player.
     *  ServerProxy: returns null.
     * **/
    @Override
    public Player getMainClientPlayer() {
        return Minecraft.getInstance().player;
    }
    /**
     *  ClientProxy: returns true.
     *  ServerProxy: returns false.
     * **/
    @Override
    public boolean isClientSide() {
        return true;
    }
     /**
     *  ClientProxy: returns false.
     *  ServerProxy: returns true.
     * **/
     @Override
    public boolean isServerSide() {
        return false;
    }
    /**
     *  ClientProxy: returns Minecraft.getInstance().level.
     *  ServerProxy: returns ServerLifecycleHooks.getCurrentServer().overworld().
     * **/
    @Override
    public Level getLevelOverworld() {
        return Minecraft.getInstance().level;
    }

    /**
     *  ClientProxy: unpresses the sprint key if (Minecraft.getInstance().player == player).
     *  ServerProxy: does nothing
     * **/
    public void stopMainClientPlayerFromSprintingIfEquals(@NotNull Player player) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == player)
            minecraft.options.keySprint.setDown(false);
    }

}
