package com.blaster.crysismod.nanosuit_functions;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.CarriedSyncS2CPacket;
import com.blaster.crysismod.networking.packet.S2C.EnergyAndRechargeSyncS2CPacket;
import com.blaster.crysismod.networking.packet.S2C.EnergyAndSuitModeSyncS2CPacket;
import com.blaster.crysismod.networking.packet.S2C.ParachuteSyncS2CPacket;
import com.blaster.crysismod.utilities.AbilityConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.util.Optional;
import java.util.UUID;

public class Nanosuit {

    // ================================================================================
    // Static
    // ================================================================================

    public static final ResourceLocation DEFAULT_OVERLAY_TEXTURE = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/suit_mode_overlay.png");
    public static final ResourceLocation CLOAK_OVERLAY_1 = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/cloak_animation_1.png");
    public static final ResourceLocation CLOAK_OVERLAY_2 = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/cloak_animation_2.png");
    public static final ResourceLocation CLOAK_OVERLAY_3 = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/cloak_animation_3.png");
    public static final ResourceLocation CLOAK_OVERLAY_4 = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/cloak_animation_4.png");
    public static final ResourceLocation CLOAK_OVERLAY_5 = new ResourceLocation(CrysisMod.MODID, "textures/models/armor/cloak_animation_5.png");

    public static final float MAX_CLOAK_ANIMATION = 0.5f;
    public static final float CLOAK_ANIMATION_STEP_1 = MAX_CLOAK_ANIMATION / 5.f;
    public static final float CLOAK_ANIMATION_STEP_2 = MAX_CLOAK_ANIMATION / 3.5f;
    public static final float CLOAK_ANIMATION_STEP_3 = MAX_CLOAK_ANIMATION / 3.f;
    public static final float CLOAK_ANIMATION_STEP_4 = MAX_CLOAK_ANIMATION / 2.f;
    public static final float CLOAK_ANIMATION_STEP_5 = MAX_CLOAK_ANIMATION;

    public static final String UNLOCK_UPGRADE_NBT_KEY = "unlockedUpgrades";

    public static final String ENERGY_NBT_KEY = "Nanosuit::ENERGY";
    public static final String SUIT_MODE_NBT_KEY = "Nanosuit::SUIT_MODE";
    public static final String AIR_STOMP_NBT_KEY = "Nanosuit::AIR_STOMPING";
    public static final String CLOAK_DUMMY_NBT_KEY = "Nanosuit::CLOAK_DUMMY_ID";
    public static final String CARRIED_NBT_KEY = "Nanosuit::CARRIED_ID";

    public static final int UPGRADE_LOCKED = 0;
    public static final int UPGRADE_ENABLED = 1;
    public static final int UPGRADE_DISABLED = 2;

    public static final byte NANOSUIT_FLAGS_NONE = 0;
    public static final byte NANOSUIT_FLAGS_EQUIPPED = 1 << 0;
    public static final byte NANOSUIT_FLAGS_SPRINTING = 1 << 1;
    public static final byte NANOSUIT_FLAGS_AIR_STOMPING = 1 << 2;
    public static final byte NANOSUIT_FLAGS_HAS_PARACHUTE = 1 << 3;

    private static final UUID SPEED_MODIFIER_UUID = UUID.fromString("9576-9586-4502-1ADF-2AA2A17D8398");
    private static final UUID SWIM_SPEED_MODIFIER_UUID = UUID.fromString("9566-9566-4402-1ACF-2AE2A27D8378");
    private static final UUID ATTACK_SPEED_MODIFIER_UUID = UUID.fromString("9566-1266-4fe2-1c3F-2A8bA27D8378");

    // ================================================================================
    // Fields
    // ================================================================================

    protected final NanosuitProperties properties;
    protected final NanosuitProperties upgradedProperties;
    protected final Player player;
    protected final String suitName;
    protected @Nullable CloakDummy serverCloakDummy = null;
    protected @Nullable Parachute parachute = null;
    protected SuitMode suitMode;
    protected float energy = 100.f;
    protected double rechargeTimer = 0.f;
    protected float cloakAnimation = 0.f;
    private int fallDistance = 0;
    protected byte flags = NANOSUIT_FLAGS_NONE;

    // ================================================================================
    // Constructors
    // ================================================================================

    public Nanosuit(String suitName, Player entity, NanosuitProperties properties) {
        this.properties = properties;
        this.upgradedProperties = new NanosuitProperties(properties);
        {
            this.setSuitMode(this.upgradedProperties.getDefaultSuitMode());
        }
        this.suitName = suitName;
        this.player = entity;
    }

    // ================================================================================
    // Save
    // ================================================================================

    public void saveServer(CompoundTag pNbt, Player player) {
        pNbt.putFloat(Nanosuit.ENERGY_NBT_KEY, this.energy);
        pNbt.putInt(Nanosuit.SUIT_MODE_NBT_KEY, SuitMode.TranslateModeToInt(this.suitMode));
        pNbt.putBoolean(Nanosuit.AIR_STOMP_NBT_KEY, this.isAirStomping());

        this.saveCloakDummy(pNbt);

        this.saveCarriedEntity(pNbt, player);
    }

    private void saveCarriedEntity(CompoundTag pNbt, Player player) {
        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);

        Optional<UUID> optionalUUID = modPlayer.getCarriedUUID();
        {
            optionalUUID.ifPresent(uuid -> pNbt.putUUID(Nanosuit.CARRIED_NBT_KEY, uuid));
        }
    }

    private void saveCloakDummy(CompoundTag pNbt) {
        CloakDummy dummy = this.serverCloakDummy;
        if (dummy != null) {
            CompoundTag dummyTag = new CompoundTag();
            {
                dummy.save(dummyTag);
            }
            pNbt.put(Nanosuit.CLOAK_DUMMY_NBT_KEY, dummyTag);
        }
    }

    // ================================================================================
    // Load
    // ================================================================================

    public void loadServer(CompoundTag pNbt, Player player) {
        if (pNbt.contains(Nanosuit.ENERGY_NBT_KEY)) {
            this.energy = pNbt.getFloat(Nanosuit.ENERGY_NBT_KEY);
        }
        if (pNbt.contains(Nanosuit.SUIT_MODE_NBT_KEY)) {
            this.switchSuitModeServer(SuitMode.TranslateModeFromInt(pNbt.getInt(Nanosuit.SUIT_MODE_NBT_KEY)));
        }
        if (pNbt.contains(Nanosuit.AIR_STOMP_NBT_KEY)) {
            this.setAirStomping(pNbt.getBoolean(Nanosuit.AIR_STOMP_NBT_KEY));
        }

        this.loadCloakDummy(pNbt);
        this.loadCarriedEntity(pNbt, player);
    }

    private void loadCarriedEntity(CompoundTag pNbt, Player player) {
        if (pNbt.hasUUID(Nanosuit.CARRIED_NBT_KEY)) {
            ServerLevel level = (ServerLevel) player.level();
            Entity carried = level.getEntity(pNbt.getUUID(Nanosuit.CARRIED_NBT_KEY));
            {
                ICrysisModPlayer.Cast(player).setCarriedEntity(carried);
            }
        }
    }

    private void loadCloakDummy(CompoundTag pNbt) {
        if (pNbt.contains(Nanosuit.CLOAK_DUMMY_NBT_KEY)) {
            CompoundTag dummyTag = pNbt.getCompound(Nanosuit.CLOAK_DUMMY_NBT_KEY);
            Optional<Entity> entity = EntityType.create(dummyTag, player.level());

            entity.ifPresent(dummy -> {
                ((CloakDummy) dummy).setOwner(player);
                player.level().addFreshEntity(dummy);
                this.serverCloakDummy = (CloakDummy) dummy;
            });
        }
    }

    // ================================================================================
    // Equip
    // ================================================================================

    /*
        Called From NanosuitItem
     **/
    public void onEquipServer() {
        this.flags |= NANOSUIT_FLAGS_EQUIPPED;
        if (this.needsSyncWithClientsAfterLoad())
            this.syncSuitFromServer();

        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(this.player);
        if (modPlayer.hasCarriedEntity())
            Messages.sendToClients(new CarriedSyncS2CPacket(player, modPlayer.getCarriedEntity()));

        this.reloadSuitUpgrades();
    }

    public boolean needsSyncWithClientsAfterLoad() {
        return this.energy < 100.f || this.suitMode != this.getDefaultSuitMode();
    }

    /*
        Called From NanosuitItem
     **/
    public void onUnEquipServer() {
        this.tryCloseParachute();

        if (this.isSpeed()) {
            this.removeSpeedBuffs();
        }

        this.player.setMaxUpStep(0.6f);
        this.flags &= ~NANOSUIT_FLAGS_EQUIPPED;
    }

    public void applySpeedBuffs() {
        AttributeInstance speed = this.player.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance swimSpeed = this.player.getAttribute(ForgeMod.SWIM_SPEED.get());
        AttributeInstance attackSpeed = this.player.getAttribute(Attributes.ATTACK_SPEED);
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
        if (attackSpeed != null) {
            AttributeModifier modifier = this.getAttackModifier();
            if (!attackSpeed.hasModifier(modifier))
                attackSpeed.addTransientModifier(modifier);
        }
    }

    public void removeSpeedBuffs() {
        AttributeInstance speed = this.player.getAttribute(Attributes.MOVEMENT_SPEED);
        AttributeInstance swimSpeed = this.player.getAttribute(ForgeMod.SWIM_SPEED.get());
        AttributeInstance attackSpeed = this.player.getAttribute(Attributes.ATTACK_SPEED);
        if (speed != null) {
            speed.removeModifier(SPEED_MODIFIER_UUID);
        }
        if (swimSpeed != null) {
            swimSpeed.removeModifier(SWIM_SPEED_MODIFIER_UUID);
        }
        if (attackSpeed != null) {
            attackSpeed.removeModifier(ATTACK_SPEED_MODIFIER_UUID);
        }
    }

    /*
        Called From NanosuitEquipS2CPacket
     **/
    public void onEquipClient() {
        this.flags |= NANOSUIT_FLAGS_EQUIPPED;

        this.reloadSuitUpgrades();
    }
    /*
        Called From NanosuitEquipS2CPacket
     **/
    public void onUnEquipClient() {
        this.tryCloseParachute();
        this.flags &= ~NANOSUIT_FLAGS_EQUIPPED;
    }

    private void tryCloseParachute() {
        if (this.parachute != null) {
            this.parachute.close();
            this.parachute = null;
        }
    }

    // ================================================================================
    // Methods
    // ================================================================================

    private void reloadSuitUpgrades() {
        ItemStack[] suit = NanosuitUtilities.ForceGetFullSuit(this.player);
        upgradedProperties.copyFrom(properties);
        for (ItemStack stack : suit) {
            CompoundTag tag = stack.getOrCreateTag();
            byte[] unlockStatus = tag.getByteArray(UNLOCK_UPGRADE_NBT_KEY);
            if (unlockStatus.length > 0)
                this.loadSuitUpgradesFor(stack, unlockStatus);
        }
    }
    private void loadSuitUpgradesFor(ItemStack stack, byte[] unlockStatus) {
        NanosuitItem item = (NanosuitItem) stack.getItem();
        upgradedProperties.upgrade(item.getUpgrades(), unlockStatus);
    }

    public void upgradeMenuClosedBothSides() {
        this.reloadSuitUpgrades();
    }

    public void unlockSuitUpgradeBothSides(ItemStack stack, EquipmentSlot slot, int index) {
        CompoundTag tag = stack.getOrCreateTag();
        byte[] unlockedUpgradeIndecies = getOrCreateUnlockedSuitUpgrades(stack);
        if (index >= unlockedUpgradeIndecies.length)
            return;
        if (index < 0)
            return;
        if (unlockedUpgradeIndecies[index] == UPGRADE_LOCKED) {
            unlockedUpgradeIndecies[index] = UPGRADE_ENABLED;
            tag.putByteArray(UNLOCK_UPGRADE_NBT_KEY, unlockedUpgradeIndecies);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
        }
    }

    public void setSuitUpgradeEnabledBothSides(ItemStack stack, EquipmentSlot slot, int index, boolean enabled) {
        CompoundTag tag = stack.getOrCreateTag();
        byte[] unlockedUpgradeIndecies = this.getOrCreateUnlockedSuitUpgrades(stack);
        if (index >= unlockedUpgradeIndecies.length)
            return;
        if (index < 0)
            return;

        NanosuitItem item = (NanosuitItem) stack.getItem();

        if (enabled && unlockedUpgradeIndecies[index] == UPGRADE_DISABLED) {
            unlockedUpgradeIndecies[index] = UPGRADE_ENABLED;
            tag.putByteArray(UNLOCK_UPGRADE_NBT_KEY, unlockedUpgradeIndecies);
            item.upgrades[index].onEnable(stack);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
        } else if (!enabled && unlockedUpgradeIndecies[index] == UPGRADE_ENABLED) {
            unlockedUpgradeIndecies[index] = UPGRADE_DISABLED;
            tag.putByteArray(UNLOCK_UPGRADE_NBT_KEY, unlockedUpgradeIndecies);
            item.upgrades[index].onDisable(stack);
//            Messages.sendToServer(new UpgradeSyncC2SPAcket(slot, unlockedUpgradeIndecies));
        }
    }

    public boolean isSuitUpgradeEnabled(ItemStack stack, int index) {
        byte[] unlockedUpgrades = getOrCreateUnlockedSuitUpgrades(stack);
        if (index > -1 && index < unlockedUpgrades.length)
            return unlockedUpgrades[index] == UPGRADE_ENABLED;
        else
            return false;
    }

    public byte[] getOrCreateUnlockedSuitUpgrades(ItemStack stack) {
        NanosuitItem item = (NanosuitItem) stack.getItem();
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains(UNLOCK_UPGRADE_NBT_KEY)) {
            return tag.getByteArray(UNLOCK_UPGRADE_NBT_KEY);
        } else {
            byte[] unlockedUpgradeIndecies = new byte[item.getUpgrades().length];
            for (int i = 0; i < item.getUpgrades().length; i++) unlockedUpgradeIndecies[i] = 0;
            tag.putByteArray(UNLOCK_UPGRADE_NBT_KEY, unlockedUpgradeIndecies);
            return unlockedUpgradeIndecies;
        }
    }

    protected void setupSpeedServer() {
        if (this.isSpeed()) {
            this.applySpeedBuffs();
        } else {
            this.removeSpeedBuffs();
        }
    }

    public void switchSuitModeServer(@NotNull SuitMode mode) {
        if (!this.isAllowedMode(mode)) {
            if (this.getAllowedModes().length == 0) {
                CrysisMod.LOGGER.error("There are no suit modes allowed on this suit?! is this a bug or intentional, Because it's trying to activate {}", mode.getName());
                return;
            }
            mode = this.getDefaultSuitMode();
            CrysisMod.LOGGER.error("mode {} is not allowed for suit {}, yet that mode was attempting to be put on that suit in SuitModSwitchC2SPacket::handel(). please add that mode to your nanosuit in NanosuitProperties.allowedModes(SuitMode... modes); In the mean time we will reset that mode to your suit's default", mode.getName(), this.getSuitName());
        }

        this.switchSuitMode(mode);

        this.setupSpeedServer();
        this.player.setMaxUpStep(this.getMaxUpStep());
    }

    public void switchSuitModeClient(SuitMode mode) {
        if (mode == SuitMode.CLOAK_ENGAGED && mode != this.suitMode) {
            this.cloakAnimation = 0;
        }

        this.switchSuitMode(mode);

        this.setupSpeedServer();
        this.player.setMaxUpStep(this.getMaxUpStep());
    }

    public void switchSuitMode(SuitMode mode) {
        if (properties.getArmorDrain() != 0 && this.tryToggleMode(mode, SuitMode.MAXIMUM_ARMOR))
            return;
        if (this.tryToggleMode(mode, SuitMode.CLOAK_ENGAGED))
            return;
        this.setSuitMode(mode);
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
        if (this.suitMode == mode)
            mode = this.getDefaultSuitMode();

        this.setSuitMode(mode);

        return true;
    }

    public float onHurtServer(DamageSource pSource, float pAmount) {
        if (this.isArmor()) {
            // if the player has energy we want to take the blow for them here
            if (this.energy != 0) {
                // Energy Drain is customizable int each nanosuit's nanosuitProperties. it is always going to be equal to:
                // (the damage the player should take) * (the suits getDamageToEnergyMultiplier()).
                float EnergyDrain = pAmount * this.getDamageToEnergyMultiplier();
                this.player.getItemInHand(InteractionHand.MAIN_HAND).hurtAndBreak((int) (Math.abs(this.getStrengthAttackDrain() / this.getStrengthDamage())), this.player, Player::sweepAttack);

                if (EnergyDrain < this.energy) { // enough energy to block this attack
                    this.useEnergy(EnergyDrain);
                    this.syncEnergyAndRechargeTimerFromServer();

                    return 0;
                } else {  // not enough energy to block this attack
                    pAmount -= this.energy / this.getDamageToEnergyMultiplier();

                    this.useEnergy(EnergyDrain);
                    this.syncEnergyAndRechargeTimerFromServer();

                    return pAmount;
                }
            }
        }

        pAmount = this.upgradedProperties.onHurtServer(this, pSource, pAmount);
        {
            return pAmount;
        }
    }

    private void syncEnergyAndRechargeTimerFromServer() {
        Messages.sendToClients(new EnergyAndRechargeSyncS2CPacket(this.energy, (float) this.rechargeTimer, this.player));
    }

    public void syncSuitFromServer() {
        Messages.sendToClients(new EnergyAndSuitModeSyncS2CPacket(this.player, this.energy, this.suitMode));
    }

    public void gainEnergy(float amount) {
        this.energy += amount;
        if (this.energy > 100)
            this.energy = 100;
    }
    public void useEnergy(float energyDrain) {
        if (this.isSpeed()) {
            float energy = this.energy;
            if (this.energy > 0) {
                this.energy -= energyDrain;

                if (this.energy <= 0) {
                    this.energy = 0;
                    this.player.setSprinting(false);
                    this.setSprinting(false);
                    CrysisMod.GetProxy().stopMainClientPlayerFromSprintingIfEquals(this.player);
                    this.refreshSpeedAttribute();
                    this.switchToDefaultIfModeDependsOnEnergy();
                } else if (energy > 20 && this.energy <= 20) {
                    this.refreshSpeedAttribute();
                }


                this.setRechargeTimer();
            }
        } else {
            if (this.energy > 0) {
                this.energy -= energyDrain;
                if (this.energy < 0) {
                    this.energy = 0;
                    this.switchToDefaultIfModeDependsOnEnergy();
                }
                this.setRechargeTimer();
            }
        }
    }

    private void refreshSpeedAttribute() {
        AttributeInstance speed = this.player.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed == null)
            return;

        AttributeModifier modifier = this.getSpeedModifier();
        if (speed.hasModifier(modifier))
            speed.removeModifier(modifier);

        speed.addTransientModifier(modifier);
    }

    public void useEnergy() {
        if (this.energy > 0) {
            this.energy = 0;
            this.switchToDefaultIfModeDependsOnEnergy();

            if (this.isSpeed()) {
                this.refreshSpeedAttribute();
            }

            this.setRechargeTimer();
        }
    }

    public boolean canStrengthJump() {
        return this.suitMode == SuitMode.MAXIMUM_STRENGTH && this.energy >= this.upgradedProperties.getJumpEnergyDrain();
    }

    public void onJump() {
        if (isSpeed()) {
            Vec3 movement = this.player.getDeltaMovement();

            this.player.setDeltaMovement(
                movement.add(movement.subtract(0, movement.y, 0).scale(this.getMovementSpeed() * 0.25))
            );
        }
    }

    public float applyStrengthJumpPower(float power) {
        if (this.canStrengthJump()) {
            Vec3 playerMotion = player.getDeltaMovement();
            this.setFallDistance((int) (this.getJumpHeight() * 20 * 5));
            this.useEnergy(this.getJumpEnergyDrain());
            return power + (float) Math.max(0, playerMotion.y + 0.2d * this.getJumpHeight());
        } else {
            return power;
        }
    }

    public void onMeleeServer(LivingHurtEvent event) {
        if (this.isStrength()) {
            if (!(event.getSource().isIndirect())) {
                if (this.energy != 0) {
                    event.setAmount(event.getAmount() + this.getStrengthDamage());
                    this.useEnergy(this.getStrengthAttackDrain());
                    this.syncEnergyAndRechargeTimerFromServer();
                }
            }
        }
        if (this.isCloak()) {
            if (this.energy != 0) {
                this.useEnergy();
                this.syncEnergyAndRechargeTimerFromServer();
            }
        }
    }

    public void tickServer() {
        this.tick();
        this.upgradedProperties.onTickServer(this);
    }

    public void tickClient() {
        if (this.isSpeed()) {
            this.player.getAbilities().setWalkingSpeed(0);
        } else {
            if (this.player.getAbilities().getWalkingSpeed() == 0)
                this.player.getAbilities().setWalkingSpeed(AbilityConstants.WalkingSpeed);
        }
        if (this.isCloak()){
            if (this.cloakAnimation < MAX_CLOAK_ANIMATION) {
                this.cloakAnimation += (float) CrysisMod.GetDelta();
            }
        } else {
            if (this.cloakAnimation > 0) {
                this.cloakAnimation -= (float) CrysisMod.GetDelta();
            }
        }
        this.tick();
        this.upgradedProperties.onTickClient(this);
    }

    public void tick() {
        /* Ticks down the FallDamageTimer **/
        if (this.fallDistance > 0)
            this.fallDistance--;

        /* Nanosuit allows player to breath underwater **/
        if (this.player.isUnderWater())
            this.player.setAirSupply(this.player.getMaxAirSupply());

        /* Speed Energy Drain **/
        if (this.isSpeed()) {
            if (this.player.isSprinting() != this.isSprinting()) {
                this.setSprinting(this.player.isSprinting());
                this.refreshSpeedAttribute();
            }
            if (this.shouldEntityUseSpeed()) {
                if (this.energy < 20) {
                    this.useEnergy((float) (this.getSpeedDrain() * CrysisMod.GetDelta()) / 3f);
                } else {
                    this.useEnergy((float) (this.getSpeedDrain() * CrysisMod.GetDelta()));
                }
            }
        }
        /* Cloak Energy Drain **/
        if (this.isCloak()) {
            this.setRechargeTimer();
            if (this.energy != 0) {
                this.useEnergy((float) (this.getCloakDrain() * Math.max(this.player.getDeltaMovement().length(), 0.05)  * CrysisMod.GetDelta()));
            }
        } else if (this.isArmor() && this.getArmorDrain() > 0) {
            /* Armor Mode Drains Energy over time from some Nanosuits **/
            this.useEnergy((float) (this.getArmorDrain() * CrysisMod.GetDelta()));
        } else if (this.rechargeTimer <= 0 && this.energy < 100) {

            this.gainEnergy((float) CrysisMod.GetDelta() * upgradedProperties.getRechargePerSecond());

        } else {
            /* Tick Down the Recharge Timer.
             * the Recharge Timer counts down since the player last expended energy till the
             * energy may recharge again. **/
            if (this.rechargeTimer > 0)
                this.rechargeTimer -= CrysisMod.GetDelta() * 2;

        }
    }

    private void setSprinting(boolean sprinting) {
        if (sprinting)
            this.flags |= NANOSUIT_FLAGS_SPRINTING;
        else
            this.flags &= ~NANOSUIT_FLAGS_SPRINTING;
    }

    private boolean isSprinting() {
        return (this.flags & NANOSUIT_FLAGS_SPRINTING) != 0;
    }

    public boolean isEquipped() {
        return (this.flags & NANOSUIT_FLAGS_EQUIPPED) != 0;
    }

    public float getMaxUpStep() {
        return canUpStep() ? 1.0f : 0.6f;
    }

    public boolean canUpStep() {
        return isSpeed() || canStrengthJump();
    }

    public boolean isArmor() {
        return this.suitMode == SuitMode.MAXIMUM_ARMOR;
    }
    public boolean isCloak() {
        return this.suitMode == SuitMode.CLOAK_ENGAGED;
    }
    public boolean isInvisible() {
        return this.isCloak() && this.cloakAnimation >= MAX_CLOAK_ANIMATION;
    }
    public boolean isStrength() {
        return this.suitMode == SuitMode.MAXIMUM_STRENGTH;
    }
    public boolean isSpeed() {
        return this.suitMode == SuitMode.MAXIMUM_SPEED;
    }

    private boolean shouldEntityUseSpeed() {
        return this.player.isSprinting() && (this.player.onGround() || this.player.isSwimming());
    }

    public AttributeModifier getSpeedModifier() {
        float modifier = this.getMovementSpeed();
        if (!this.isSprinting())
            modifier *= 0.33F;
        else if (this.energy <= 20)
            modifier *= 0.33F;
        return new AttributeModifier(SPEED_MODIFIER_UUID, "Speed Modifier", modifier, AttributeModifier.Operation.MULTIPLY_BASE);
    }

    public AttributeModifier getSwimModifier() {
        return new AttributeModifier(SWIM_SPEED_MODIFIER_UUID, "Swim Speed Modifier", this.getSwimSpeed(), AttributeModifier.Operation.ADDITION);
    }

    public AttributeModifier getAttackModifier() {
        return new AttributeModifier(ATTACK_SPEED_MODIFIER_UUID, "Attack Speed Modifier", this.getAttackSpeed(), AttributeModifier.Operation.MULTIPLY_TOTAL);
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

    public void setRechargeTimer(float rechargeTimer) {
        this.rechargeTimer = rechargeTimer;
    }
    public void setRechargeTimer() {
        this.rechargeTimer = this.upgradedProperties.getMaxRechargeTimer();
    }

    public SuitMode getSuitMode() {
        return suitMode;
    }

    public void setSuitMode(SuitMode suitMode) {
        this.suitMode = suitMode;
    }

    public float getEnergy() {
        return this.energy;
    }

    public void setEnergy(float energy) {
        this.energy = energy;
        if (energy == 0) {
            this.switchToDefaultIfModeDependsOnEnergy();
        }
    }

    private void switchToDefaultIfModeDependsOnEnergy() {
        for (SuitMode mode : this.getProperties().getEnergyDependantModes()) {
            if (mode == this.suitMode) {
                this.setSuitMode(this.getDefaultSuitMode());
            }
        }
    }

    public void setFallDistance(int fallDistance) {
        this.fallDistance = fallDistance;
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

    public float getMovementSpeed() {
        return getProperties().getMovementSpeed();
    }
    public float getSwimSpeed() {
        return getProperties().getSwimSpeed();
    }
    public float getAttackSpeed() {
        return getProperties().getAttackSpeed();
    }
    public float getMineSpeed() {
        return getProperties().getMineSpeed();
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

    public SuitMode getDefaultSuitMode() {
        return getProperties().getDefaultSuitMode();
    }

    public String getSuitName() {
        return suitName;
    }

    public @NotNull Player getPlayer() {
        return player;
    }

    public @Nullable CloakDummy getServerCloakDummy() {
        return serverCloakDummy;
    }

    public void setServerCloakDummy(@Nullable CloakDummy dummy) {
        this.serverCloakDummy = dummy;
    }

    public @Nullable Parachute getParachute() {
        return this.parachute;
    }
    public void setParachute(@Nullable Parachute parachute) {
        if (!this.player.level().isClientSide) {
            Messages.sendToPlayer(new ParachuteSyncS2CPacket(parachute), (ServerPlayer) this.player);
        }
        this.parachute = parachute;
    }

    public boolean isParachuting() {
        return this.parachute != null && this.parachute.isAlive();
    }

    public void setAirStomping(boolean airStomping) {
        if (airStomping)
            this.flags |= NANOSUIT_FLAGS_AIR_STOMPING;
        else
            this.flags &= ~NANOSUIT_FLAGS_AIR_STOMPING;
    }

    public boolean isAirStomping() {
        return (this.flags & NANOSUIT_FLAGS_AIR_STOMPING) != 0;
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

    public Color getOverlayColor() {
        return getOverlayColor(this.suitMode);
    }
    public Color getOverlayColor(SuitMode mode) {
        if (this.cloakAnimation > 0) {
            mode = SuitMode.CLOAK_ENGAGED;
        }
        return new Color(
            mode.getThemeColor().getRed(),
            mode.getThemeColor().getGreen(),
            mode.getThemeColor().getBlue(),
            this.getOverlayAlpha(mode)
        );
    }

    public float getCloakAnimationPercent() {
        return this.cloakAnimation / MAX_CLOAK_ANIMATION;
    }

    public int getOverlayAlpha(SuitMode mode) {
        if (this.cloakAnimation > 0) {
            if (this.cloakAnimation >= MAX_CLOAK_ANIMATION) {
                return 0;
            }
            return (int) (this.getCloakAnimationPercent() * 255);
        } else if (mode == SuitMode.NULL || mode == SuitMode.CLOAK_ENGAGED) {
            return 0;
        } else if (mode == SuitMode.MAXIMUM_ARMOR) {
            if (this.player.hurtTime == 0)
                return 0;
            else if (this.player.hurtTime == this.player.hurtDuration) {
                this.player.hurtDuration *= 2;
                this.player.hurtDuration += 1;
                this.player.hurtTime *= 2;
            }
            if (this.player.hurtDuration == 0)
                return 0;
            return (int) (((float) this.player.hurtTime / (float) this.player.hurtDuration) * 255);
        } else {
            // (255*0.5) == (half opacity) +
            // (cos(tickCount*0.15) == -1 -> 1); { we multiply tickCount by 0.15 to slow down the oscillation }.
            // (-1 -> 1) + 1 == (0 -> 2)
            // (0 -> 2) * 0.25 == (0 -> 0.5)
            // (0 -> 0.5) * 255 == (0 -> halfOpacity)
            // finally (half opacity) + (0 -> halfOpacity) == (halfOpacity -> fullOpacity)
            return (int) ((255 * 0.5) + ((Math.cos(this.player.tickCount * 0.15) + 1) * 0.25 * 255));
        }
    }

    public ResourceLocation getOverlayTexture() {
        if (this.cloakAnimation > 0) {
            if (this.cloakAnimation < CLOAK_ANIMATION_STEP_1) {
                return CLOAK_OVERLAY_1;
            }
            if (this.cloakAnimation < CLOAK_ANIMATION_STEP_2) {
                return CLOAK_OVERLAY_2;
            }
            if (this.cloakAnimation < CLOAK_ANIMATION_STEP_3) {
                return CLOAK_OVERLAY_3;
            }
            if (this.cloakAnimation < CLOAK_ANIMATION_STEP_4) {
                return CLOAK_OVERLAY_4;
            }
            if (this.cloakAnimation < CLOAK_ANIMATION_STEP_5) {
                return CLOAK_OVERLAY_5;
            }
        }
        return DEFAULT_OVERLAY_TEXTURE;
    }

}
