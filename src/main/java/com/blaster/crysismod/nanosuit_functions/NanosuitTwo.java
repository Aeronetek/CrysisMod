package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.EnergyAndSuitModeWithFlagsSyncS2CPacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.awt.*;

public class NanosuitTwo extends Nanosuit {

    public static int MAX_OVERLAY_ALPHA = 160;
    public static int OVERLAY_ALPHA_DECREMENT = 5;

    public static final String MODE_FLAG_NBT_KEY = "Nanosuit2:ModeFlags";

    public static final byte STRENGTH_ACTIVE_BIT_FLAG = 1 << 0;
    public static final byte SPEED_ACTIVE_BIT_FLAG = 1 << 1;

    protected byte modeFlags = 0;
    private int overlayAlpha = 0;

    public NanosuitTwo(String suitName, Player entity, NanosuitProperties properties) {
        super(suitName, entity, properties);
    }

    @Override
    public void saveServer(CompoundTag pNbt, Player player) {
        super.saveServer(pNbt, player);
        pNbt.putByte(MODE_FLAG_NBT_KEY, this.modeFlags);
    }
    @Override
    public void loadServer(CompoundTag pNbt, Player player) {
        super.loadServer(pNbt, player);
        if (pNbt.contains(MODE_FLAG_NBT_KEY)) {
            this.modeFlags = pNbt.getByte(MODE_FLAG_NBT_KEY);
        }
    }

    @Override
    public int getOverlayAlpha(SuitMode mode) {
        if (this.cloakAnimation <= 0)
            if (mode == SuitMode.NULL)
                return overlayAlpha;
        return super.getOverlayAlpha(mode);
    }

    @Override
    public void tickClient() {
        super.tickClient();
        if (overlayAlpha > 0) {
            setOverlayAlpha(this.overlayAlpha-OVERLAY_ALPHA_DECREMENT);
            if (overlayAlpha < 0)
                setOverlayAlpha(0);
        }
        if (this.player.isSprinting() && this.isSpeed())
            setOverlayAlpha(MAX_OVERLAY_ALPHA);
    }

    @Override
    public void onJump() {
        super.onJump();
        if (this.isStrength() || this.isSpeed())
            setOverlayAlpha(MAX_OVERLAY_ALPHA);
    }

    public void setOverlayAlpha(int overlayAlpha){
        this.overlayAlpha = overlayAlpha;
    }
    @Override
    public Color getSwitcherColor(ItemStack stack, boolean selected, SuitMode suitMode) {
        if (suitMode == SuitMode.MAXIMUM_STRENGTH)
            if (this.isStrength())
                return getSelectionColor();
        if (suitMode == SuitMode.MAXIMUM_SPEED)
            if (this.isSpeed())
                return getSelectionColor();
        return super.getSwitcherColor(stack, selected, suitMode);
    }

    @Override
    public void switchSuitMode(SuitMode mode) {
        // a protected method from NanosuitItem that checks:
        //  - if your current suit mode is the second argument
        //  - and if the first argument == the second argument
        // then it sets your mode to the first argument (and because they are equal the second argument too)
        if (this.tryToggleMode(mode, SuitMode.MAXIMUM_ARMOR))
            return;
        if (this.tryToggleMode(mode, SuitMode.CLOAK_ENGAGED))
            return;

        if (mode == SuitMode.MAXIMUM_STRENGTH) {
            this.setStrength(!this.isStrength());
            return;
        }
        if (mode == SuitMode.MAXIMUM_SPEED) {
            this.setSpeed(!this.isSpeed());
            return;
        }

        this.setSuitMode(mode);
    }

    @Override
    public String getHoverTextForSuitMode(SuitMode suitMode, ItemStack self) {
        if (suitMode == SuitMode.MAXIMUM_SPEED)
            return suitMode.getName() + ": " + (this.isSpeed() ? "Enabled" : "Disabled");
        if (suitMode == SuitMode.MAXIMUM_STRENGTH)
            return suitMode.getName() + ": " + (this.isStrength() ? "Enabled" : "Disabled");
        return super.getHoverTextForSuitMode(suitMode, self);
    }

    public void setModeFlags(byte flags) {
        this.modeFlags = flags;
    }

    private void setSpeed(boolean speed) {
        if (speed)
            this.modeFlags = (byte) (this.modeFlags | SPEED_ACTIVE_BIT_FLAG);
        else
            this.modeFlags = (byte) (this.modeFlags & ~SPEED_ACTIVE_BIT_FLAG);
    }

    private void setStrength(boolean strength) {
        if (strength)
            this.modeFlags = (byte) (this.modeFlags | STRENGTH_ACTIVE_BIT_FLAG);
        else
            this.modeFlags = (byte) (this.modeFlags & ~STRENGTH_ACTIVE_BIT_FLAG);
    }

    @Override
    public boolean isStrength() {
        return (this.modeFlags & STRENGTH_ACTIVE_BIT_FLAG) > 0;
    }

    @Override
    public boolean canStrengthJump() {
        return this.isStrength() && this.energy >= this.properties.getJumpEnergyDrain();
    }

    @Override
    public boolean isSpeed() {
        return (this.modeFlags & SPEED_ACTIVE_BIT_FLAG) > 0;
    }

    @Override
    public boolean needsSyncWithClientsAfterLoad() {
        return super.needsSyncWithClientsAfterLoad() || this.modeFlags != 0;
    }

    @Override
    public void syncSuitFromServer() {
        Messages.sendToClients(new EnergyAndSuitModeWithFlagsSyncS2CPacket(this.player, this.energy, this.suitMode, this.modeFlags));
    }
}
