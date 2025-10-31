package com.blaster.crysismod.event;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

import java.util.Random;

public class RecoilHandler {

    private final Minecraft minecraft = Minecraft.getInstance();
    private final Random random = new Random();

    private float targetRecoilX = 0, clientRecoilX = 0, clientRecoilXOld = 0, targetRecoilY = 0, clientRecoilY = 0, clientRecoilYOld = 0;
    private float playerXRotBeforeRecoil, playerYRotBeforeRecoil;

    /**
     * returns the clients true xRotation that the player determined before a shot was fired and recoil messed it up
     **/
    private float getClientRealXRot() {
        if (minecraft.player != null)
            return (float) (minecraft.player.getXRot() - clientRecoilXOld);
        return 0;
    }

    /**
     * returns the clients true yRotation that the player determined before a shot was fired and recoil messed it up
     **/
    private float getClientRealYRot() {
        if (minecraft.player != null)
            return (float) (minecraft.player.getYRot() - clientRecoilYOld);
        return 0;
    }

    /**
     * called to start the recoil process by setting the clientRecoil variables' values
     **/
    public void recoil(float recoilVertical, float recoilHorizontal) {
        if (targetRecoilX == 0 && minecraft.player != null) {
            playerXRotBeforeRecoil = minecraft.player.getXRot();
        }
        if (targetRecoilY == 0 && minecraft.player != null) {
            playerYRotBeforeRecoil = minecraft.player.getYRot();
        }
        targetRecoilX = recoilVertical;
        if (random.nextInt(2) == 0)
            targetRecoilY = recoilHorizontal;
        else
            targetRecoilY = -recoilHorizontal;
    }
    
    private void tickXRecoil(Player player) {
        boolean finishedRecoil = false;

        if (targetRecoilX != 0) {

            targetRecoilX -= 0.75;
            targetRecoilX = Math.max(targetRecoilX, 0);
            clientRecoilX -= 0.75;
            if (targetRecoilX == 0)
                finishedRecoil = true;

        }

        if (targetRecoilX == 0){
            if (clientRecoilX != 0) {
            if (finishedRecoil){
                clientRecoilX = Math.abs(player.getXRot() - playerXRotBeforeRecoil) * -1;
                clientRecoilXOld = Math.abs(player.getXRot() - playerXRotBeforeRecoil) * -1;
            }
                clientRecoilX += 0.75f;
                clientRecoilX = Math.min(clientRecoilX, 0);
            }
        }
        if (clientRecoilX != 0) {
            player.setXRot(getClientRealXRot() + clientRecoilX);
            clientRecoilXOld = clientRecoilX;
        }
    }
    
    public void tickYRecoil(Player player) {
        boolean finishedRecoil = false;

        if (targetRecoilY != 0) {

            targetRecoilY -= 0.75;
            targetRecoilY = Math.max(targetRecoilY, 0);
            clientRecoilY -= 0.75;
            if (targetRecoilY == 0)
                finishedRecoil = true;

        }

        if (targetRecoilY == 0){
            if (clientRecoilY != 0) {
            if (finishedRecoil){
                clientRecoilY = Math.abs(player.getYRot() - playerYRotBeforeRecoil) * -1;
                clientRecoilYOld = Math.abs(player.getYRot() - playerYRotBeforeRecoil) * -1;
            }
                clientRecoilY += 0.75f;
                clientRecoilY = Math.min(clientRecoilY, 0);
            }
        }
        if (clientRecoilY != 0){
            player.setYRot(getClientRealYRot() + clientRecoilY);
            clientRecoilYOld = clientRecoilY;
        }

    }
    
    public void reset() {
    	clientRecoilX = 0;
        clientRecoilY = 0;
        clientRecoilXOld = 0;
        clientRecoilYOld = 0;
    }
    /**
     * Called from GunEvents.tickRecoil()
     **/
    public void tick() {
        Player player = minecraft.player;

        if (player != null) {

        	tickXRecoil(player);

        	tickYRecoil(player);
        	
        } else {
        	
            reset();
            
        }

    }

}
