package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.ClientProxy;
import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.item.ModArmorMaterials;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.item.interfaces.ItemModelHiddenFromServer;
import com.blaster.crysismod.item.interfaces.OptifineRenderableArmorPiece;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.S2C.NanosuitEquipS2CPacket;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class NanosuitItem extends ArmorItem {

    public final NanosuitUpgrade[] upgrades;

    protected final NanosuitProperties properties;
    protected final String suitName;

    public NanosuitItem(ModArmorMaterials material, Type type, String suitName, NanosuitProperties properties, NanosuitUpgrade... upgrades) {
        super(material, type, properties);
        this.upgrades = upgrades;
        this.properties = new NanosuitProperties(properties);
        this.suitName = suitName;
    }

    public void unlockSuitUpgradeBothSides(Player player, ItemStack stack, EquipmentSlot slot, int index) {
        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
        if (nanosuit != null) {
            nanosuit.unlockSuitUpgradeBothSides(stack, slot, index);
            this.upgrades[index].onEnable(stack);
        }
    }
    public void setUpgradeEnabledBothSides(Player player, ItemStack stack, EquipmentSlot slot, int index, boolean enabled) {
        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
        if (nanosuit != null)
            nanosuit.setSuitUpgradeEnabledBothSides(stack, slot, index, enabled);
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
            Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
            if (nanosuit == null) {
                if (NanosuitUtilities.HasANanosuitArmorSet(player)) {
                    nanosuit = this.createNanosuit(player);
                    {
                        Messages.sendToClients(new NanosuitEquipS2CPacket(player, to, NanosuitEquipS2CPacket.Action.Equip));
                        nanosuit.onEquipServer();
                        NanosuitUtilities.SetNanosuit(player, nanosuit);
                    }
                }
            } else if (!nanosuit.isEquipped()) {
                Messages.sendToClients(new NanosuitEquipS2CPacket(player, to, NanosuitEquipS2CPacket.Action.Equip));
                nanosuit.onEquipServer();
            }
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
            Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
            if (nanosuit != null)
                nanosuit.onUnEquipServer();
            NanosuitUtilities.SetNanosuit(player, null);
            Messages.sendToClients(new NanosuitEquipS2CPacket(player, to, NanosuitEquipS2CPacket.Action.UnEquip));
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

    public NanosuitUpgrade[] getUpgrades() {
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
        if (entity instanceof Player player)
            return GetTexture(stack, ICrysisModPlayer.Cast(player).getNanosuit());
        return GetTexture(stack, null);
    }

    public static String GetTexture(ItemStack stack, @Nullable Nanosuit suit){
		if (suit != null && suit.isInvisible()) {
            return CrysisMod.MODID + ":textures/models/armor/cloak.png";
        } else {
            return CrysisMod.MODID + ":textures/models/armor/" + ((NanosuitItem) stack.getItem()).suitName + ".png";
        }
    }

    public NanosuitProperties getProperties() {
        return properties;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            NanosuitModel<? extends LivingEntity> armorModel;

            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity pLiving, ItemStack pStack, EquipmentSlot pSlot, HumanoidModel<?> pDefaultModel) {
                if (armorModel == null) {
                    armorModel = NanosuitItem.this.createModel(pLiving, pStack, pSlot, pDefaultModel);
                }
                armorModel.crouching = pLiving.isShiftKeyDown();
                armorModel.riding = pDefaultModel.riding;
                armorModel.young = pLiving.isBaby();
                if (pLiving instanceof Player player) {
                    Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
                    if (nanosuit != null) {
                        armorModel.color = nanosuit.getOverlayColor();
                        armorModel.overlayTexture = nanosuit.getOverlayTexture();
                    }
                }
                return armorModel;
            }

            @Override
            public @NotNull Model getGenericArmorModel(LivingEntity pLiving, ItemStack pStack, EquipmentSlot pSlot, HumanoidModel<?> pDefaultModel) {
                return getHumanoidArmorModel(pLiving, pStack, pSlot, pDefaultModel);
            }
        });
        super.initializeClient(consumer);
    }

    private NanosuitModel<? extends LivingEntity> createModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> defaultModel) {
        NanosuitModel<? extends LivingEntity> template = ClientProxy.GetFirstPersonNanosuitModel();

        final ModelPart empty = new ModelPart(Collections.emptyList(), Collections.emptyMap());

        return switch (slot) {
            default -> /* HEAD */new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", template.head,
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
                    "body", template.body,
                    "right_arm", template.rightArm,
                    "left_arm", template.leftArm,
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
                    "right_leg", template.rightLeg,
                    "left_leg", template.leftLeg,
                    "right_boot", empty,
                    "left_boot", empty)));
            case FEET -> new NanosuitModel<>(new ModelPart(Collections.emptyList(), Map.of(
                    "head", empty,
                    "hat", empty,
                    "body", empty,
                    "right_arm", empty,
                    "left_arm", empty,
                    "right_leg", template.rightBoot,
                    "left_leg", template.leftBoot,
                    "right_boot", empty,
                    "left_boot", empty)));
        };
    }
}
