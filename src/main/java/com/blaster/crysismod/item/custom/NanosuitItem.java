package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.item.interfaces.ItemModelHiddenFromServer;
import com.blaster.crysismod.item.ModArmorMaterials;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.item.interfaces.OptifineRenderableArmorPiece;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.NanosuitEquipS2CPacket;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class NanosuitItem extends ArmorItem implements OptifineRenderableArmorPiece {

    public final NanoSuitUpgrade[] upgrades;

    protected final NanosuitProperties properties;
    protected final String suitName;

    public NanosuitItem(ModArmorMaterials material, Type type, String suitName, NanosuitProperties properties, NanoSuitUpgrade... upgrades) {
        super(material, type, properties);
        this.upgrades = upgrades;
        this.properties = new NanosuitProperties(properties);
        this.suitName = suitName;
    }

    public void tickArmor(ItemStack stack, Level level, LivingEntity entity) {

    }

    public void unlockSuitUpgrade(Player player, ItemStack stack, EquipmentSlot slot, int index) {
        Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
        if (nanosuit != null) {
            nanosuit.unlockSuitUpgrade(stack, slot, index);
            this.upgrades[index].onEnable(stack);
        }
    }
    public void setUpgradeEnabled(Player player, ItemStack stack, EquipmentSlot slot, int index, boolean enabled) {
        Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
        if (nanosuit != null)
            nanosuit.setSuitUpgradeEnabled(stack, slot, index, enabled);
    }

    public boolean isUpgradeEnabled(ItemStack stack, int index) {
        byte[] unlockedUpgrades = getOrCreateUnlockedUpgrades(stack);
        if (index > -1 && index < unlockedUpgrades.length)
            return unlockedUpgrades[index] == Nanosuit.UPGRADE_ENABLED;
        else
            return false;
    }

    public boolean isSuitUpgradeUnlocked(ItemStack stack, int index) {
        byte[] unlockedUpgrades = getOrCreateUnlockedUpgrades(stack);
        if (index > -1 && index < unlockedUpgrades.length)
            return unlockedUpgrades[index] != Nanosuit.UPGRADE_LOCKED;
        else
            return false;
    }

    private int getUnlockedUpgradeAmount(ItemStack stack) {
        int amount = 0;
        byte[] unlockedUpgradeIndecies = getOrCreateUnlockedUpgrades(stack);
        for (byte unlockedUpgrade : unlockedUpgradeIndecies) {
            amount += Math.min(unlockedUpgrade, 1);
        }
        return amount;
    }

    public byte[] getOrCreateUnlockedUpgrades(ItemStack stack) {
        CompoundTag tag = stack.getOrCreateTag();
        if (tag.contains("unlockedUpgrades")) {
            return tag.getByteArray("unlockedUpgrades");
        } else {
            byte[] unlockedUpgradeIndecies = new byte[upgrades.length];
            for (int i = 0; i < upgrades.length; i++) unlockedUpgradeIndecies[i] = 0;
            tag.putByteArray("unlockedUpgrades", unlockedUpgradeIndecies);
            return unlockedUpgradeIndecies;
        }
    }
    /** Parameters:
     *   - entity: the entity it is being equipped on.
     *   - to: the item stack being equipped. (Note: to.getItem() == this)
     *   - from: the item stack being replaced.
     *   - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     *   **/
    public void onEquipServer(LivingEntity entity, ItemStack from, ItemStack to, EquipmentSlot slot) {
        if (entity instanceof Player player) {
            if (NanosuitUtilities.getNanosuit(player) == null && NanosuitUtilities.hasANanosuitArmorSet(player)) {
                Nanosuit nanosuit = this.createNanosuit(player);
                nanosuit.onEquipServer(from, to);
                NanosuitUtilities.setNanosuit(player, nanosuit);
            }
            Messages.sendToPlayer(new NanosuitEquipS2CPacket(player, from, to, slot, NanosuitEquipS2CPacket.Action.Equip), (ServerPlayer) player);
        }
    }
    /** Parameters:
     *   - entity: the entity it is being equipped on.
     *   - to: the item stack being equipped.
     *   - from: the item stack being replaced. (Note: from.getItem() == this)
     *   - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     *   **/
    public void onUnEquipServer(LivingEntity entity, ItemStack from, ItemStack to, EquipmentSlot slot) {
        if (entity instanceof Player player) {
            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
            if (nanosuit != null)
                nanosuit.onUnEquipServer(from, to);
            NanosuitUtilities.setNanosuit(player, null);
            Messages.sendToPlayer(new NanosuitEquipS2CPacket(player, from, to, slot, NanosuitEquipS2CPacket.Action.UnEquip), (ServerPlayer) player);
        }
    }
    /** Parameters:
     *   - entity: the entity it is being equipped on.
     *   - to: the item stack being equipped. (Note: to.getItem() == this)
     *   - from: the item stack being replaced.
     *   - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     *   **/
    public void onEquipClient(LivingEntity entity, ItemStack from, ItemStack to, EquipmentSlot slot) {
        if (entity instanceof Player player) {
            if (NanosuitUtilities.getNanosuit(player) == null && NanosuitUtilities.hasANanosuitArmorSet(player)) {
                Nanosuit nanosuit = this.createNanosuit(player);
                nanosuit.onEquipClient(from, to);
                NanosuitUtilities.setNanosuit(player, nanosuit);
            }
        }
    }
    /** Parameters:
     *   - entity: the entity it is being equipped on.
     *   - to: the item stack being equipped.
     *   - from: the item stack being replaced. (Note: from.getItem() == this)
     *   - slot: the equipment slot, (i.e. EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.BOOTS) that 'to' is being placed into
     *   **/
    public void onUnEquipClient(LivingEntity entity, ItemStack from, ItemStack to, EquipmentSlot slot) {
        if (entity instanceof Player player) {
            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
            if (nanosuit != null) {
                nanosuit.onUnEquipClient(from, to);
                NanosuitUtilities.setNanosuit(player, null);
            }
        }
    }

    public Nanosuit createNanosuit(Player entity) {
        return new Nanosuit(this.suitName, entity, this.properties);
    }

    public void registerOverlays(NanosuitHudElement... elements) {
        this.properties.hudElements(elements);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @Nullable Level level, List<Component> components, @NotNull TooltipFlag tooltipFlag) {
        components.add(Component.literal("Upgrades: " + getUnlockedUpgradeAmount(stack)));
        components.add(Component.literal("Allowed Suit Modes: "));
        for (SuitMode mode : properties.getAllowedModes())
        	components.add(Component.literal("Suit Mode: " + mode.getName()));
        super.appendHoverText(stack, level, components, tooltipFlag);
    }
    
	public String getHoverTextForSuitMode(Player player, SuitMode suitMode, ItemStack self) {
		return suitMode.getName();
	}

    public NanoSuitUpgrade[] getUpgrades() {
        return upgrades;
    }

    public String getSuitName() {
        return suitName;
    }

    @Override
    public boolean isFoil(ItemStack pStack) {
        return false;
    }

    @Override
    @NotNull
    public String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return getTexture(stack, entity, slot, type);
    }
    public static String getTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type){
        Level level = entity.level();
		if (entity instanceof Player player && level.isClientSide && NanosuitUtilities.hasNanosuit1(player) && PlayerData.getMode(player) == SuitMode.CLOAK_ENGAGED) {
            return CrysisMod.MODID + ":textures/models/armor/cloak_layer_1.png";
        } else {
            return CrysisMod.MODID + ":textures/models/armor/" + (stack.getItem() instanceof NanosuitItem item ? item.suitName : "") + "_layer_1.png";
        }
    }

    @Override
    public void getModel(Consumer<ItemModelHiddenFromServer<HumanoidModel<? extends Entity>>> consumer) {
        consumer.accept(new ItemModelHiddenFromServer<>() {
            NanosuitModel<? extends LivingEntity> armorModel;

            public HumanoidModel<? extends LivingEntity> getModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<LivingEntity> defaultModel) {
                if (armorModel == null) {
                    armorModel = createModel(living, stack, slot, defaultModel);
                }
                armorModel.crouching = living.isShiftKeyDown();
                armorModel.riding = defaultModel.riding;
                armorModel.young = living.isBaby();
                if (living instanceof Player player) {
                    Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
                    if (nanosuit != null) {
                        SuitMode mode = PlayerData.getMode(player);
                        armorModel.color = nanosuit.getOverlayColor(mode);
                    }
                }
                return armorModel;
            }
        });
    }

    private NanosuitModel<? extends LivingEntity> createModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> defaultModel) {
        NanosuitModel<? extends LivingEntity> template = ClientProxy.getFirstPersonNanosuitModel();

        final ModelPart empty = new ModelPart(Collections.emptyList(), Collections.emptyMap());

        return switch (slot){
            default -> /* HEAD */new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", template.Head,
                    "hat", empty,
                    "body", empty,
                    "right_arm", empty,
                    "left_arm", empty,
                    "right_leg", empty,
                    "left_leg", empty,
                    "right_boot", empty,
                    "left_boot", empty)));
            case CHEST -> new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", empty,
                    "hat", empty,
                    "body", template.Body,
                    "right_arm", template.RightArm,
                    "left_arm", template.LeftArm,
                    "right_leg", empty,
                    "left_leg", empty,
                    "right_boot", empty,
                    "left_boot", empty)));
            case LEGS -> new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", empty,
                    "hat", empty,
                    "body", empty,
                    "right_arm", empty,
                    "left_arm", empty,
                    "right_leg", template.RightLeg,
                    "left_leg", template.LeftLeg,
                    "right_boot", empty,
                    "left_boot", empty)));
            case FEET -> new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", empty,
                    "hat", empty,
                    "body", empty,
                    "right_arm", empty,
                    "left_arm", empty,
                    "right_leg", template.RightBoot,
                    "left_leg", template.LeftBoot,
                    "right_boot", empty,
                    "left_boot", empty)));
        };
    }
}
