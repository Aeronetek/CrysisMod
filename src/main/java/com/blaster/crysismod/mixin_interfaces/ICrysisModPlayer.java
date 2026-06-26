package com.blaster.crysismod.mixin_interfaces;

import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

import java.util.Optional;
import java.util.UUID;

public interface ICrysisModPlayer {
    // ************************************************************************
    //                          Nanosuit
    // ************************************************************************

    Nanosuit getNanosuit();
    void setNanosuit(Nanosuit suit);
    boolean hasNanosuit();

    // ************************************************************************
    //                          Carrying
    // ************************************************************************

    boolean hasCarriedEntity();
    Entity getCarriedEntity();
    Optional<UUID> getCarriedUUID();
    void setCarriedEntity(Entity entity);

    default Player get() { return (Player) this; }
    default boolean isCarrying() {
        return getCarriedEntity() != null;
    }

    static ICrysisModPlayer Cast(Player player) {
        return (ICrysisModPlayer) player;
    }

}
