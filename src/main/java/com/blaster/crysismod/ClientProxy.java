package com.blaster.crysismod;

import com.blaster.crysismod.client.model.NanosuitModel;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class ClientProxy implements IProxy {

    private static NanosuitModel<LivingEntity> FIRST_PERSON_NANOSUIT_MODEL = null;

    public static NanosuitModel<LivingEntity> getFirstPersonNanosuitModel() {
        if (FIRST_PERSON_NANOSUIT_MODEL == null)
            FIRST_PERSON_NANOSUIT_MODEL = new NanosuitModel<>(Minecraft.getInstance().getEntityModels().bakeLayer(NanosuitModel.LAYER_LOCATION));
        return FIRST_PERSON_NANOSUIT_MODEL;
    }

    @Override
    public boolean isMainClientPlayer(Player player) {
        return player == Minecraft.getInstance().player;
    }

    @Override
    public Player getMainClientPlayer() {
        return Minecraft.getInstance().player;
    }

    @Override
    public boolean isClientSide() {
        return true;
    }
    @Override
    public boolean isServerSide() {
        return false;
    }
    /**
     * returns the level that is currently in play
     *  - Note: can be null
     * **/
    @Override
    public Level getLevel() {
        return Minecraft.getInstance().level;
    }
}
