package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.capabilities.crysismod.CrysisModCapabilityProvider;
import com.blaster.crysismod.capabilities.energy.EnergyProvider;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.SuitModeSwitchC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.UpgradeSyncC2SPAcket;
import com.blaster.crysismod.networking.packet.S2C.EnergySyncS2CPacket;
import com.blaster.crysismod.utilities.AbilityConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import java.awt.*;
import java.util.UUID;

public class Nanosuit {

    public static final double PlayerNormalSpeed = 0.1F;
    public static final int UPGRADE_LOCKED = 0;
    public static final int UPGRADE_ENABLED = 1;
    public static final int UPGRADE_DISABLED = 2;
    private static final UUID SPEED_MODIFIER_UUID = UUID.fromString("9576-9586-4502-1ADF-2AA2A17D8398");
    private static final UUID SWIM_SPEED_MODIFIER_UUID = UUID.fromString("9566-9566-4402-1ACF-2AE2A27D8378");

    protected final NanosuitProperties properties;
    protected final NanosuitProperties upgradedProperties;
    protected final Player entity;
    protected final String suitName;

    public Nanosuit(String suitName, Player entity, NanosuitProperties properties) {
        this.properties = new NanosuitProperties(properties);
        this.upgradedProperties = properties;
        this.suitName = suitName;
        this.entity = entity;
    }

    private void reloadSuitUpgrades(byte[] unlockStatus) {
        ItemStack[] suit = NanosuitUtilities.forceGetFullSuit(this.entity);
        upgradedProperties.copyFrom(properties);
        for (ItemStack stack : suit) {
            NanosuitItem item = (NanosuitItem) stack.getItem();
            upgradedProperties.upgrade(item.getUpgrades(), unlockStatus);
        }
    }

    public void unlockSuitUpgrade(ItemStack stack, EquipmentSlot slot, int index) {
        getOrCreateUnlockedSuitUpgrades(stack);
        CompoundTag tag = stack.getOrCreateTag();
        byte[] unlockedUpgradeIndecies = getOrCreateUnlockedSuitUpgrades(stack);
        if (index >= unlockedUpgradeIndecies.length)
            return;
        if (index < 0)
            return;
        if (unlockedUpgradeIndecies[index] == UPGRADE_LOCKED) {
            unlockedUpgradeIndecies[index] = UPGRADE_ENABLED;
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
            reloadSuitUpgrades(unlockedUpgradeIndecies);
        }
    }

    public void setSuitUpgradeEnabled(ItemStack stack, EquipmentSlot slot, int index, boolean enabled) {
        getOrCreateUnlockedSuitUpgrades(stack);
        CompoundTag tag = stack.getOrCreateTag();
        byte[] unlockedUpgradeIndecies = getOrCreateUnlockedSuitUpgrades(stack);
        if (index >= unlockedUpgradeIndecies.length)
            return;
        if (index < 0)
            return;

        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (enabled && unlockedUpgradeIndecies[index] == UPGRADE_DISABLED) {
            unlockedUpgradeIndecies[index] = UPGRADE_ENABLED;
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
            reloadSuitUpgrades(unlockedUpgradeIndecies);
            item.upgrades[index].onEnable(stack);
        } else if (!enabled && unlockedUpgradeIndecies[index] == UPGRADE_ENABLED) {
            unlockedUpgradeIndecies[index] = UPGRADE_DISABLED;
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
            reloadSuitUpgrades(unlockedUpgradeIndecies);
            item.upgrades[index].onDisable(stack);
        }
    }

    public boolean isSuitUpgradeEnabled(ItemStack stack, int index) {
        byte[] unlockedUpgrades = getOrCreateUnlockedSuitUpgrades(stack);
        if (index > -1 && index < unlockedUpgrades.length)
            return unlockedUpgrades[index] == UPGRADE_ENABLED;
        else
            return false;
    }

    public boolean hasSuitUpgrade(ItemStack stack, int index) {
        return isSuitUpgradeEnabled(stack, index);
    }

    public byte[] getOrCreateUnlockedSuitUpgrades(ItemStack stack) {
        NanosuitItem item = (NanosuitItem) stack.getItem();
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("unlockedUpgrades")) {
            return tag.getByteArray("unlockedUpgrades");
        } else {
            byte[] unlockedUpgradeIndecies = new byte[item.getUpgrades().length];
            for (int i = 0; i < item.getUpgrades().length; i++) unlockedUpgradeIndecies[i] = 0;
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
            return unlockedUpgradeIndecies;
        }
    }

    public void onSuitModeSwitchServer(ItemStack self, SuitMode mode) {
        if (!this.isAllowedMode(mode)) {
            if (this.getAllowedModes().length == 0) {
                CrysisMod.LOGGER.error("There are no suit modes allowed on this suit?! is this a bug or intentional, Because it's trying to activate " + mode.getName());
                return;
            }
            mode = this.getDefaultSuitMode();
            CrysisMod.LOGGER.error("mode " + mode.getName() + "is not allowed for suit " + this.getSuitName() + ", yet that mode was attempting to be put on that suit in SuitModSwitchC2SPacket::handel(). please add that mode to your nanosuit in NanosuitProperties.allowedModes(SuitMode... modes); In the mean time we will reset that mode to your suit's default");
        }

        if (mode == null)
            mode = this.getDefaultSuitMode();

        // this is a required conversion for the lambda expression.
        final SuitMode finalMode = mode;
        this.entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent((suitModeCapability) -> {
            suitModeCapability.setMode(finalMode);
        });
        // set the suit mode for our synced data hacking. (Where you store SyncedEntityData in another class).
        PlayerData.setMode(this.entity, finalMode);
    }

    public void onSuitModeSwitchClient(ItemStack self, SuitMode mode) {

    }

    /*
     * Parameters:
     *  - mode: should be a variable, not a constant.
     *  - target: should be a constant.
     * Note:
     *  - if 'target' == 'mode' then this.entity's SuitMode will get set to the 'this.getDefaultSuitMode()'
     * */
    protected boolean tryToggleMode(SuitMode mode, SuitMode target) {
        if (mode != target)
            return false;
        // activate the default suit mode if this mode is already on.
        if (PlayerData.getMode(this.entity) == mode)
            mode = this.getDefaultSuitMode();

        // this is a required conversion for the lambda expression.
        final SuitMode finalMode = mode;
        this.entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent((suitModeCapability) -> {
            suitModeCapability.setMode(finalMode);
        });
        // set the suit mode for our synced data hacking. (Where you store SyncedEntityData in another class).
        PlayerData.setMode(this.entity, finalMode);
        return true;
    }

    public boolean canHurt() {
        Level level = this.entity.level();
        return !level.isClientSide;
    }

    public void onHurt(LivingHurtEvent event) {
        ItemStack[] nanosuit = NanosuitUtilities.getFullSuit(this.entity);
        if (nanosuit[0] != ItemStack.EMPTY) {
            this.entity.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> this.entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {
                if (suitModeCapability.getMode() == SuitMode.MAXIMUM_ARMOR) {
                    // if the player has energy we want to take the blow for them here
                    if (energy.getEnergy() != 0) {
                        // Energy Drain is customizable int each nanosuit's nanosuitProperties. it is always going to be equal to:
                        // (the damage the player should take) * (the suits getDamageToEnergyMultiplier()).
                        float EnergyDrain = event.getAmount() * this.getDamageToEnergyMultiplier();
                        this.entity.getItemInHand(InteractionHand.MAIN_HAND).hurtAndBreak((int) (Math.abs(this.getStrengthAttackDrain() / this.getStrengthDamage())), this.entity, Player::sweepAttack);
                        Messages.sendToPlayer(new EnergySyncS2CPacket(energy.getEnergy()), (ServerPlayer) this.entity);
                        NanosuitUtilities.setRechargeTimer(this.entity);
                        if (EnergyDrain < energy.getEnergy()) {
                            event.setCanceled(true);
                        } else {
                            event.setAmount(event.getAmount() - energy.getEnergy() / this.getDamageToEnergyMultiplier());
                        }
                        NanosuitUtilities.useEnergy(this.entity, (int) EnergyDrain);
                    }
                }
            }));
            float percentDamageKept = 1; // 100%
            for (ItemStack stack : nanosuit) {
                NanosuitItem piece = (NanosuitItem) stack.getItem();
                for (int i = 0; i < piece.getUpgrades().length; i++) {
                    if (hasSuitUpgrade(stack, i)) {
                        piece.getUpgrades()[i].onHurt(this.entity, event);
                        percentDamageKept = Math.max(percentDamageKept - piece.getUpgrades()[i].getDamageReduction(), 0.0f);
                    }
                }
            }
            event.setAmount(event.getAmount() * percentDamageKept);
        }

    }

    public boolean canJump() {
        return PlayerData.getMode(this.entity) == SuitMode.MAXIMUM_STRENGTH && this.getEnergy() >= this.upgradedProperties.getJumpEnergyDrain();
    }

    public void onJump() {

    }

    public boolean canMelee() {
        if (PlayerData.getMode(this.entity) == SuitMode.MAXIMUM_STRENGTH || PlayerData.getMode(this.entity) == SuitMode.CLOAK_ENGAGED)
            return NanosuitUtilities.getEnergyServer(this.entity) > 20;
        return false;
    }

    public void onMelee(LivingHurtEvent event) {
        this.entity.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> this.entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {
            if (suitModeCapability.getMode() != SuitMode.CLOAK_ENGAGED) {
                if (!(event.getSource().isIndirect())) {
                    if (energy.getEnergy() != 0) {
                        event.setAmount(event.getAmount() + this.getStrengthDamage());
                        NanosuitUtilities.useEnergy(this.entity, this.getStrengthAttackDrain());
                        NanosuitUtilities.setRechargeTimer(this.entity);
                    }
                }
            } else {
                if (energy.getEnergy() != 0) {
                    NanosuitUtilities.useEnergy(this.entity, energy.getEnergy());
                    NanosuitUtilities.setRechargeTimer(this.entity);
                }
            }
        }));
    }

    public boolean shouldSwitchToDefaultMode() {
        SuitMode current = PlayerData.getMode(this.entity);

        if (current == this.getDefaultSuitMode())
            return false;

        for (SuitMode mode : this.getEnergyDependantModes()) {
            if (current == mode)
                return true;
        }
        return false;
    }

    public void tickServer() {
        ItemStack[] nanosuit = NanosuitUtilities.forceGetFullSuit(this.entity);
        if (nanosuit[0] == ItemStack.EMPTY)
            for (ItemStack stack : nanosuit) {
                NanosuitItem piece = (NanosuitItem) stack.getItem();
                for (int i = 0; i < piece.getUpgrades().length; i++) {
                    if (hasSuitUpgrade(stack, i))
                        piece.getUpgrades()[i].tickServer(this.entity);
                }
            }

        this.tickSpeedServer();
        this.entity.setMaxUpStep(this.getMaxUpStep());

        this.entity.getCapability(CrysisModCapabilityProvider.VALUES).ifPresent(crysisModCapability -> {
            /* Tick Down the Recharge Timer.
             * the Recharge Timer counts down since the player last expended energy till the
             * energy may recharge again. **/
            if (crysisModCapability.getRechargeTimer() > 0)
                NanosuitUtilities.setRechargeTimer(this.entity, (float) (crysisModCapability.getRechargeTimer() - CrysisMod.getDelta() * 2));

            /* Ticks down the FallDamageTimer **/
            if (crysisModCapability.getFallDistance() > 0)
                NanosuitUtilities.setFallDistance(this.entity, crysisModCapability.getFallDistance() - 1);

            /* Nanosuit allows player to breath underwater **/
            if (this.entity.isUnderWater())
                this.entity.setAirSupply(this.entity.getMaxAirSupply());

            /* Capabilities are only on the server so if we need to access capability data we do it here
             * we need both energy and suit mode data for the rest of the method **/
            this.entity.getCapability(EnergyProvider.ENERGY).ifPresent(energy -> this.entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {

                /* Speed Energy Drain **/
                if (this.canSpeedRun() && this.shouldEntityUseSpeed()) {
                    NanosuitUtilities.setRechargeTimer(this.entity);
                    if (energy.getEnergy() < 20)
                        NanosuitUtilities.useEnergy(this.entity, this.getSpeedDrain() / 2f);
                    else
                        NanosuitUtilities.useEnergy(this.entity, this.getSpeedDrain());


                    if (energy.getEnergy() <= 0)
                        this.entity.setSprinting(false);
                }
                /* Cloak Energy Drain **/
                if (suitModeCapability.getMode() == SuitMode.CLOAK_ENGAGED) {
                    NanosuitUtilities.setRechargeTimer(this.entity);
                    if (energy.getEnergy() != 0) {
                        NanosuitUtilities.useEnergy(this.entity, (float) (this.getCloakDrain() * Math.max(this.entity.getDeltaMovement().length(), 0.05)));
                    }

                }
                /* Energy Recharge **/
                if (crysisModCapability.getRechargeTimer() == 0 && energy.getEnergy() != 100 && !(getArmorDrain() > 0 && suitModeCapability.getMode() == SuitMode.MAXIMUM_ARMOR)) {
                    NanosuitUtilities.gainEnergy(this.entity, 1);
                    NanosuitUtilities.setRechargeTimer(this.entity, 0.1f);
                }
                /* Armor Mode Drains Energy over time from some Nanosuits **/
                if (getArmorDrain() > 0 && suitModeCapability.getMode() == SuitMode.MAXIMUM_ARMOR) {
                    NanosuitUtilities.setRechargeTimer(this.entity);
                    NanosuitUtilities.useEnergy(this.entity, getArmorDrain());
                }
            }));
        });

    }

    public void tickClient() {
        ItemStack[] nanosuit = NanosuitUtilities.getFullSuit(this.entity);
        for (ItemStack stack : nanosuit) {
            if (stack.isEmpty())
                return;
            NanosuitItem piece = (NanosuitItem) stack.getItem();
            for (int i = 0; i < piece.getUpgrades().length; i++) {
                if (hasSuitUpgrade(stack, i))
                    piece.getUpgrades()[i].tickClient(this.entity);
            }
        }

        this.tickSpeedClient();
        this.entity.setMaxUpStep(this.getMaxUpStep());

        /* switch to default suit mode if energy runs out during an energy dependent mode, like cloak **/
        if (ClientEnergyData.getEnergy() == 0 && this.shouldSwitchToDefaultMode()) {
            SuitModeSwitchC2SPacket.send(this.entity, this.getDefaultSuitMode());
        }
    }

    public float getMaxUpStep() {
        return canUpStep() ? 1.0f : 0.6f;
    }

    public boolean canUpStep() {
        return canSpeedRun() || canJump();
    }

    public boolean canSpeedRun() {
        return PlayerData.getMode(this.entity) == SuitMode.MAXIMUM_SPEED;
    }

    private boolean shouldEntityUseSpeed() {
        return (this.entity.isSprinting() && this.entity.onGround()) || (this.entity.isSwimming() && this.entity.isSprinting());
    }

    public AttributeModifier getSpeedModifier() {
        float modifier = this.getSpeed();
        if (NanosuitUtilities.getEnergyServer(this.entity) <= 20)
            modifier *= 0.5;
        else if (!this.entity.isSprinting())
            modifier *= 0.5;
        return new AttributeModifier(SPEED_MODIFIER_UUID, "Speed Modifier", modifier, AttributeModifier.Operation.MULTIPLY_BASE);
    }

    public AttributeModifier getSwimModifier() {
        return new AttributeModifier(SWIM_SPEED_MODIFIER_UUID, "Swim Speed Modifier", this.getSpeed(), AttributeModifier.Operation.MULTIPLY_BASE);
    }

    public void tickSpeedClient() {
        if (canSpeedRun()) {
            this.entity.getAbilities().setWalkingSpeed(0.0f); // this should hope fully cancel the fov effect for my suits
        } else {
            AttributeInstance speed = this.entity.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speed != null && !speed.hasModifier(this.getSpeedModifier())) {
                this.entity.getAbilities().setWalkingSpeed(AbilityConstants.WalkingSpeed); // the default walk speed in the Abilities class
            }
        }
    }

    public void tickSpeedServer() {
        /* Swim Speed Modifier in speed mode **/
        AttributeInstance speed = this.entity.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance swimSpeed = this.entity.getAttribute(ForgeMod.SWIM_SPEED.get());
        if (this.canSpeedRun()) {
            if (speed != null) {
                AttributeModifier modifier = this.getSpeedModifier();
                if (!speed.hasModifier(modifier))
                    speed.addTransientModifier(modifier);
            }
            if (swimSpeed != null) {
                AttributeModifier modifier = this.getSwimModifier();
                if (!swimSpeed.hasModifier(modifier))
                    swimSpeed.addTransientModifier(modifier);
            }
        } else {
            if (speed != null) {
                AttributeModifier modifier = this.getSpeedModifier();
                if (speed.hasModifier(modifier))
                    speed.removeModifier(modifier.getId());
            }
            if (swimSpeed != null) {
                AttributeModifier modifier = this.getSwimModifier();
                if (swimSpeed.hasModifier(modifier))
                    swimSpeed.removeModifier(modifier);
            }
        }
    }

    /*
     * Parameters:
     * - entity: the entity it is being equipped on.
     * - to: the item stack being equipped. (Note: to.getItem() == this)
     * - from: the item stack being replaced.
     * - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     **/
    public void onEquipServer(ItemStack from, ItemStack to) {
        if (!entity.level().isClientSide()) {
            /* when we equip the nanosuit we want to set suit mode to default **/
            entity.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {
                if (suitModeCapability.getMode() != this.getDefaultSuitMode()) {
                    suitModeCapability.setMode(this.getDefaultSuitMode());
                    PlayerData.setMode(this.entity, this.getDefaultSuitMode());
                }
            });
        } else {
            this.entity.getAbilities().setWalkingSpeed(AbilityConstants.WalkingSpeed);
        }
    }

    /*
     * Parameters:
     * - entity: the entity it is being equipped on.
     * - to: the item stack being equipped.
     * - from: the item stack being replaced. (Note: from.getItem() == this)
     * - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     **/
    public void onUnEquipServer(ItemStack from, ItemStack to) {
        AttributeInstance speed = this.entity.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance swimSpeed = this.entity.getAttribute(ForgeMod.SWIM_SPEED.get());
        if (speed != null) {
            AttributeModifier modifier = this.getSpeedModifier();
            if (speed.hasModifier(modifier))
                speed.removeModifier(modifier.getId());
        }
        if (swimSpeed != null) {
            AttributeModifier modifier = this.getSwimModifier();
            if (swimSpeed.hasModifier(modifier))
                swimSpeed.removeModifier(modifier);
        }
        this.entity.setMaxUpStep(0.6f);
    }
    /* Parameters:
     *   - entity: the entity it is being equipped on.
     *   - to: the item stack being equipped. (Note: to.getItem() == this)
     *   - from: the item stack being replaced.
     *   - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     *   **/
    public void onEquipClient(ItemStack from, ItemStack to) {

    }
    /*
     * Parameters:
     * - entity: the entity it is being equipped on.
     * - to: the item stack being equipped.
     * - from: the item stack being replaced. (Note: from.getItem() == this)
     * - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     **/
    public void onUnEquipClient(ItemStack from, ItemStack to) {

    }

    public boolean isAllowedMode(SuitMode mode) {
        if (getAllowedModes().length == 0)
            return false;
        for (int i = 0; i < getAllowedModes().length; i++) {
            if (getAllowedModes()[i] == mode) {
                return true;
            }
        }
        return false;
    }

    private float getEnergy() {
        return NanosuitUtilities.getEnergy(this.entity);
    }

    public String getHoverTextForSuitMode(SuitMode suitMode, ItemStack self) {
        return suitMode.getName();
    }

    public float getStrengthDamage() {
        return getProperties().getStrengthDamage();
    }

    public float getJumpHeight() {
        return getProperties().getJumpHeight();
    }

    public float getSpeed() {
        return getProperties().getSpeed();
    }

    public float getDamageToEnergyMultiplier() {
        return getProperties().getDamageToEnergyMultiplier();
    }

    public float getJumpEnergyDrain() {
        return getProperties().getJumpEnergyDrain();
    }

    public float getStrengthAttackDrain() {
        return getProperties().getStrengthAttackDrain();
    }

    public float getSpeedDrain() {
        return getProperties().getSpeedDrain();
    }

    public float getCloakDrain() {
        return getProperties().getCloakDrain();
    }

    public float getArmorDrain() {
        return getProperties().getArmorDrain();
    }

    public static double getPlayerNormalSpeed() {
        return PlayerNormalSpeed;
    }

    public SuitMode getDefaultSuitMode() {
        return getProperties().getDefaultSuitMode();
    }

    public String getSuitName() {
        return suitName;
    }
    public Player getEntity() {
        return entity;
    }

    public NanosuitProperties getProperties() {
        return upgradedProperties;
    }

    public SuitMode[] getAllowedModes() {
        return getProperties().getAllowedModes();
    }

    public Color getThemeColor() {
        return getProperties().getThemeColor();
    }

    public Color getSelectionColor() {
        return getProperties().getSelectionColor();
    }

    public Color getSwitcherColor(ItemStack stack, boolean selected, SuitMode suitMode) {
        if (selected)
            return getSelectionColor();
        return getThemeColor();
    }

    public SuitMode[] getEnergyDependantModes() {
        return getProperties().getEnergyDependantModes();
    }

    public void registerOverlays(NanosuitHudElement... elements) {
        getProperties().hudElements(elements);
    }

    public int getOverlayAlpha(SuitMode mode) {
        if (mode == SuitMode.CLOAK_ENGAGED || mode == SuitMode.NULL)
            return 0;
        else if (mode == SuitMode.MAXIMUM_ARMOR) {
            if (this.entity.hurtTime == 0)
                return 0;
            else if (this.entity.hurtTime == this.entity.hurtDuration) {
                this.entity.hurtDuration *= 2;
                this.entity.hurtDuration += 1;
                this.entity.hurtTime *= 2;
            }
            if (this.entity.hurtDuration == 0)
                return 0;
            return (int) (((float) this.entity.hurtTime / (float) this.entity.hurtDuration) * 255);
        } else {
            // (255*0.5) == (half opacity) +
            // (cos(tickCount*0.15) == -1 -> 1); { we multiply tickCount by 0.15 to slow down the oscillation }.
            // (-1 -> 1) + 1 == (0 -> 2)
            // (0 -> 2) * 0.25 == (0 -> 0.5)
            // (0 -> 0.5) * 255 == (0 -> halfOpacity)
            // finally (half opacity) + (0 -> halfOpacity) == (halfOpacity -> fullOpacity)
            return (int) ((255 * 0.5) + ((Math.cos(this.entity.tickCount * 0.15) + 1) * 0.25 * 255));
        }
    }

    public Color getOverlayColor(SuitMode mode) {
        return new Color(mode.getThemeColor().getRed(),
                mode.getThemeColor().getGreen(),
                mode.getThemeColor().getBlue(),
                getOverlayAlpha(mode));
    }
}
