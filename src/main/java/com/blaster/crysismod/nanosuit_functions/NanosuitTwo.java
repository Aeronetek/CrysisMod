package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.item.custom.NanosuitItem;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.awt.*;

public class NanosuitTwo extends Nanosuit {

    public static int MAX_OVERLAY_ALPHA = 160;
    public static int OVERLAY_ALPHA_DECREMENT = 5;

    public static final byte STRENGTH_ACTIVE_BIT_FLAG = 1 << 0;
    public static final byte SPEED_ACTIVE_BIT_FLAG = 1 << 1;

    public static final String SUITMODE_NBT_LOCATION = "Crysismod:BackGroundSuitModes";

    private int overlayAlpha = 0;

    public NanosuitTwo(String suitName, Player entity, NanosuitProperties properties) {
        super(suitName, entity, properties);
    }

    @Override
    public int getOverlayAlpha(SuitMode mode) {
        if (mode == SuitMode.NULL)
            return overlayAlpha;
        return super.getOverlayAlpha(mode);
    }

    @Override
    public Color getOverlayColor(SuitMode mode) {
        return super.getOverlayColor(mode);
    }

    @Override
    public void tickClient() {
        super.tickClient();
        if (overlayAlpha > 0) {
            setOverlayAlpha(this.overlayAlpha-OVERLAY_ALPHA_DECREMENT);
            if (overlayAlpha < 0)
                setOverlayAlpha(0);
        }
        if (this.entity.isSprinting() && isSpeed(NanosuitUtilities.forceGetNanosuitChestItemStack(this.entity)))
            setOverlayAlpha(MAX_OVERLAY_ALPHA);
    }

    @Override
    public void onJump() {
        super.onJump();
        if (isSpeed(NanosuitUtilities.forceGetNanosuitChestItemStack(this.entity)))
            setOverlayAlpha(MAX_OVERLAY_ALPHA);
    }

    public void setOverlayAlpha(int overlayAlpha){
        this.overlayAlpha = overlayAlpha;
    }
    @Override
    public Color getSwitcherColor(ItemStack stack, boolean selected, SuitMode suitMode) {
        if (suitMode == SuitMode.MAXIMUM_STRENGTH)
            if (isStrength(stack))
                return getSelectionColor();
        if (suitMode == SuitMode.MAXIMUM_SPEED)
            if (isSpeed(stack))
                return getSelectionColor();
        return super.getSwitcherColor(stack, selected, suitMode);
    }

    @Override
    public void onSuitModeSwitchServer(ItemStack self, SuitMode mode) {

        // a protected method from NanosuitItem that checks:
        //  - if your current suit mode is the second argument
        //  - and if the first argument == the second argument
        // then it sets your mode to the first argument (and because they are equal the second argument too)
        if (tryToggleMode(mode, SuitMode.MAXIMUM_ARMOR))
            return;
        if (tryToggleMode(mode, SuitMode.CLOAK_ENGAGED))
            return;

        if (mode == SuitMode.MAXIMUM_STRENGTH) {
            this.setStrength(self, !this.isStrength(self));
            return;
        }
        if (mode == SuitMode.MAXIMUM_SPEED) {
            this.setSpeed(self, !this.isSpeed(self));
            return;
        }
        super.onSuitModeSwitchServer(self, mode);
    }

    @Override
    public void onSuitModeSwitchClient(ItemStack self, SuitMode mode) {

        if (mode == SuitMode.MAXIMUM_STRENGTH) {
            this.setStrength(self, !this.isStrength(self));
            return;
        }
        if (mode == SuitMode.MAXIMUM_SPEED) {
            this.setSpeed(self, !this.isSpeed(self));
            return;
        }

        super.onSuitModeSwitchClient(self, mode);
    }

    @Override
    public String getHoverTextForSuitMode(SuitMode suitMode, ItemStack self) {
        if (suitMode == SuitMode.MAXIMUM_SPEED)
            return suitMode.getName() + ": " + (isSpeed(self) ? "Enabled" : "Disabled");
        if (suitMode == SuitMode.MAXIMUM_STRENGTH)
            return suitMode.getName() + ": " + (isStrength(self) ? "Enabled" : "Disabled");
        return super.getHoverTextForSuitMode(suitMode, self);
    }

    private void setSpeed(ItemStack self, boolean speed) {
        CompoundTag tag = self.getOrCreateTag();
        if (speed)
            tag.putByte(SUITMODE_NBT_LOCATION, (byte) (tag.getByte(SUITMODE_NBT_LOCATION) | SPEED_ACTIVE_BIT_FLAG));
        else
            tag.putByte(SUITMODE_NBT_LOCATION, (byte) (tag.getByte(SUITMODE_NBT_LOCATION) ^ SPEED_ACTIVE_BIT_FLAG));
    }

    private void setStrength(ItemStack self, boolean strength) {
        CompoundTag tag = self.getOrCreateTag();
        if (strength)
            tag.putByte(SUITMODE_NBT_LOCATION, (byte) (tag.getByte(SUITMODE_NBT_LOCATION) | STRENGTH_ACTIVE_BIT_FLAG));
        else
            tag.putByte(SUITMODE_NBT_LOCATION, (byte) (tag.getByte(SUITMODE_NBT_LOCATION) ^ STRENGTH_ACTIVE_BIT_FLAG));
    }

    public boolean isSpeed(ItemStack self) {
        CompoundTag tag = self.getOrCreateTag();
        return (tag.getByte(SUITMODE_NBT_LOCATION) & SPEED_ACTIVE_BIT_FLAG) > 0;
    }

    public boolean isStrength(ItemStack self) {
        CompoundTag tag = self.getOrCreateTag();
        return (tag.getByte(SUITMODE_NBT_LOCATION) & STRENGTH_ACTIVE_BIT_FLAG) > 0;
    }

    @Override
    public boolean canJump() {
        return isStrength(NanosuitUtilities.forceGetNanosuitChestItemStack(this.entity)) && NanosuitUtilities.getEnergy(this.entity) >= this.properties.getJumpEnergyDrain();
    }

    @Override
    public boolean canMelee() {
        if (isStrength(NanosuitUtilities.forceGetNanosuitChestItemStack(this.entity)) || PlayerData.getMode(this.entity) == SuitMode.CLOAK_ENGAGED)
            return NanosuitUtilities.getEnergyServer(this.entity) > 20;
        return false;
    }

    @Override
    public boolean canSpeedRun() {
        Level level = this.entity.level();

        if (!level.isClientSide() && NanosuitUtilities.getEnergyServer(this.entity) < 20)
            return false;

        if (level.isClientSide() && ClientEnergyData.getEnergy() < 20)
            return false;

        return isSpeed(NanosuitUtilities.forceGetNanosuitChestItemStack(this.entity));
    }

}
