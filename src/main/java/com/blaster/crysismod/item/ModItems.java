package com.blaster.crysismod.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.custom.NanosuitOneItem;
import com.blaster.crysismod.item.custom.NanosuitTwoItem;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.awt.*;


public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CrysisMod.MODID);

    // Items

    public static final RegistryObject<Item> NANO_CATALYST = ITEMS.register("nano_catalyst",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NANO_FIBERS = ITEMS.register("nano_fibers",
            () -> new Item(new Item.Properties()));

    private static final float Nanosuit2MovementSpeed = 1.5f;
    private static final float Nanosuit2SwimSpeed = 1.5f * 0.5f;
    private static final float Nanosuit2MineSpeed = 1.5f * 2.5f;
    private static final float Nanosuit2AttackSpeed = 1.5f * 0.5f;

    private static final float Nanosuit2BMovementSpeed = Nanosuit2MovementSpeed;
    private static final float Nanosuit2BSwimSpeed = Nanosuit2SwimSpeed;
    private static final float Nanosuit2BMineSpeed = Nanosuit2MineSpeed;
    private static final float Nanosuit2BAttackSpeed = Nanosuit2AttackSpeed;

    private static final float Nanosuit1MovementSpeed = 3f;
    private static final float Nanosuit1SwimSpeed = 1.9f * 0.5f;
    private static final float Nanosuit1MineSpeed = 1.9f * 2.5f;
    private static final float Nanosuit1AttackSpeed = 1.9f * 0.5f;

    private static final float NanosuitKpaMovementSpeed = 2f;
    private static final float NanosuitKpaSwimSpeed = 1.25f * 0.5f;
    private static final float NanosuitKpaMineSpeed = 1.25f * 2.5f;
    private static final float NanosuitKpaAttackSpeed = 1.25f * 0.5f;

    private static final float NanosuitRemasteredMovementSpeed = 2.0f;
    private static final float NanosuitRemasteredSwimSpeed = 1.5f * 0.5f;
    private static final float NanosuitRemasteredMineSpeed = 1.5f * 2.5f;
    private static final float NanosuitRemasteredAttackSpeed = 1.5f * 0.5f;

    // Nanosuit 2
    private static final NanosuitProperties nanosuit2Properties = new NanosuitProperties()
            .rechargePerSecond(30.f)
            .maxRechargeTimer(3.f)
            .defaultSuitMode(SuitMode.NULL)
    		.strengthAttackDrain(20)
    		.armorDrain(2)
            .damageToEnergyMultiplier(2.25f)
            .strengthDamage(15)
            .jumpEnergyDrain(15)
            .jumpHeight(2.5f)
            .movementSpeed(Nanosuit2MovementSpeed)
            .swimSpeed(Nanosuit2SwimSpeed)
            .mineSpeed(Nanosuit2MineSpeed)
            .attackSpeed(Nanosuit2AttackSpeed)
            .speedDrain(10)
            .cloakDrain(15.0f)
            .allowedModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED, SuitMode.MAXIMUM_STRENGTH, SuitMode.MAXIMUM_SPEED, SuitMode.NULL)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED)
            .themeColor(Color.WHITE)
            .selectionColor(new Color(183, 5, 5));

    private static final NanosuitProperties nanosuit2BProperties = new NanosuitProperties()
            .rechargePerSecond(30.f)
            .maxRechargeTimer(1.0f)
            .armorDrain(2)
            .defaultSuitMode(SuitMode.NULL)
            .strengthAttackDrain(20)
            .damageToEnergyMultiplier(2.25f)
            .jumpEnergyDrain(15)
            .strengthDamage(15)
            .jumpHeight(2.15f)
            .movementSpeed(Nanosuit2BMovementSpeed)
            .swimSpeed(Nanosuit2BSwimSpeed)
            .mineSpeed(Nanosuit2BMineSpeed)
            .attackSpeed(Nanosuit2BAttackSpeed)
            .speedDrain(10)
            .cloakDrain(15)
            .allowedModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED, SuitMode.MAXIMUM_STRENGTH, SuitMode.MAXIMUM_SPEED, SuitMode.NULL)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED)
            .themeColor(new Color(55, 131, 141))
            .selectionColor(new Color(183, 5, 5));

    private static final NanosuitProperties nanosuit1Properties = new NanosuitProperties()
            .rechargePerSecond(16.666666f)
            .maxRechargeTimer(1.f)
            .damageToEnergyMultiplier(5.0f)
            .jumpHeight(2.025f)
            .jumpEnergyDrain(35)
            .strengthAttackDrain(30)
            .strengthDamage(10f)
            .movementSpeed(Nanosuit1MovementSpeed)
            .swimSpeed(Nanosuit1SwimSpeed)
            .mineSpeed(Nanosuit1MineSpeed)
            .attackSpeed(Nanosuit1AttackSpeed)
            .jumpEnergyDrain(30)
            .speedDrain(100)
            .cloakDrain(30);

    private static final NanosuitProperties nanosuitKPAProperties = new NanosuitProperties()
            .rechargePerSecond(16.666666f)
            .maxRechargeTimer(0.75f)
            .damageToEnergyMultiplier(6.0f)
            .jumpEnergyDrain(40)
            .jumpHeight(1.75f)
            .strengthAttackDrain(35)
            .movementSpeed(NanosuitKpaMovementSpeed)
            .swimSpeed(NanosuitKpaSwimSpeed)
            .mineSpeed(NanosuitKpaMineSpeed)
            .attackSpeed(NanosuitKpaAttackSpeed)
            .speedDrain(100f)
            .strengthDamage(9)
            .cloakDrain(35)
            .themeColor(new Color(234, 250, 57))
            .selectionColor(new Color(255, 136, 0));

    private static final NanosuitProperties nanosuitRemasteredProperties = new NanosuitProperties()
            .rechargePerSecond(16.666666f)
            .maxRechargeTimer(1.f)
            .damageToEnergyMultiplier(3.5f)
            .armorDrain(5)
            .strengthAttackDrain(20)
            .jumpEnergyDrain(15)
            .strengthDamage(12.5f)
            .jumpHeight(2.15f)
            .movementSpeed(NanosuitRemasteredMovementSpeed)
            .swimSpeed(NanosuitRemasteredSwimSpeed)
            .mineSpeed(NanosuitRemasteredMineSpeed)
            .attackSpeed(NanosuitRemasteredAttackSpeed)
            .speedDrain(24)
            .cloakDrain(15)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED)
            .allowedModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED, SuitMode.MAXIMUM_STRENGTH, SuitMode.MAXIMUM_SPEED, SuitMode.NULL)
            .defaultSuitMode(SuitMode.NULL);

    private static final NanosuitUpgrade[] NANOSUIT_2_HELMET_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet1"), 1, 0.5f, 1, 7),
        new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.helmet2"), 1, 1.15f, 1, 1, 19),
        new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet3"), 0.5F, 1, 1, 24)
    };

    private static final NanosuitUpgrade[] NANOSUIT_2_CHESTPLATE_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.chestplate1"), 1.5f, 0.5f, 1.5f, 5),
        new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.chestplate2"), 1.25f,  1, 1, 1, 15),
        new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.chestplate3"),  1.f, 1.f, 1.5f, 1.5f, 1.f, 23)
    };

    private static final NanosuitUpgrade[] NANOSUIT_2_LEGGINGS_UPGRADES = {
        new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.leggings1"), 1, 1, 0.75f, 0.75f, 9),
        new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.leggings2"), 1.2074999f, 1.2074999f, 1.f, 1.f, 1, 17),
        new CloakUpgrade(Component.translatable("nanosuit2.upgrade.leggings3"),  0.75f, 28)
    };

    private static final NanosuitUpgrade[] NANOSUIT_2_BOOTS_UPGRADES = {
        new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.boots1"), 0.75f, 1.f, 1.f, 1.f, 0.5f, 5),
        new CloakUpgrade(Component.translatable("nanosuit2.upgrade.boots2"), 0.75f, 15),
        new AirStompUpgrade(Component.translatable("nanosuit2.upgrade.boots3"),  30)
    };

    private static final NanosuitUpgrade[] NANOSUIT_1_HELMET_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.helmet1"), 1, 0.85f, 1, 4),
        new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.helmet2"), 1.25f, 1.25f, 1.25f, 1.25f, 1.f, 14),
        new DamageReductionUpgrade(Component.translatable("nanosuit1.upgrade.helmet3"), 15, 27)
    };
    private static final NanosuitUpgrade[] NANOSUIT_1_CHESTPLATE_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.chestplate1"), 1, 0.85f, 1, 14),
        new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.chestplate2"), 1.25f, 1, 0.9f, 0.9f, 13),
        new DamageReductionUpgrade(Component.translatable("nanosuit1.upgrade.chestplate3"), 15, 26)
    };
    private static final NanosuitUpgrade[] NANOSUIT_1_LEGGINGS_UPGRADES = {
        new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.leggings1"), 1.f, 1.f, 1.f, 1.f, 0.5f, 15),
        new CloakUpgrade(Component.translatable("nanosuit1.upgrade.leggings2"), 0.6f, 18),
        new DamageReductionUpgrade(Component.translatable("nanosuit1.upgrade.leggings3"), 15, 27)
    };
    private static final NanosuitUpgrade[] NANOSUIT_1_BOOTS_UPGRADES = {
        new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.boots1"), 1, 1.15f, 1, 1, 7),
        new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.boots2"), 1.f, 1.f, 1.5f, 1.5f, 1.f, 12),
        new DamageReductionUpgrade(Component.translatable("nanosuit1.upgrade.boots3"), 15, 27)
    };

    public static final NanosuitUpgrade[] NANOSUIT_REMASTERED_HELMET_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet1"), 0.85f, 1, 1.15f, 4),
        new SpeedUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet2"), 1.25f, 1.25f, 1.25f, 1.25f, 1, 27),
        new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet3"), 1f, 1.25f, 1, 1, 32)
    };
    public static final NanosuitUpgrade[] NANOSUIT_REMASTERED_CHESTPLATE_UPGRADES = {
        new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate1"), 1, 0.85f, 1, 14),
        new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate2"), 1.25f, 1, 0.9f, 0.9f, 26),
        new DamageReductionUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate3"), 50, 26)
    };
    public static final NanosuitUpgrade[] NANOSUIT_REMASTERED_LEGGINGS_UPGRADES = {
        new CloakUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings1"), 0.6f, 18),
        new SpeedUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings2"), 1.f, 1.f, 1.f, 1.f, 0.9f, 15),
        new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings3"), 1, 1, 0.85f, 1, 15)
    };
    public static final NanosuitUpgrade[] NANOSUIT_REMASTERED_BOOTS_UPGRADES = {
        new SpeedUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots1"), 1.f, 1.f, 1.5f, 1.5f, 1.f, 6),
        new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots2"), 1, 1, 0.9f, 0.875f, 7),
        new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots3"), 1, 1, 1.25f, 7)
    };

    public static final RegistryObject<Item> NANOSUIT_2_HELMET = ITEMS.register("nanosuit_2_helmet",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.HELMET, "nanosuit_2",
                nanosuit2Properties,
                NANOSUIT_2_HELMET_UPGRADES
            ));
    public static final RegistryObject<Item> NANOSUIT_2_CHESTPLATE = ITEMS.register("nanosuit_2_chestplate",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.CHESTPLATE, "nanosuit_2",
                nanosuit2Properties,
                NANOSUIT_2_CHESTPLATE_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_2_LEGGINGS = ITEMS.register("nanosuit_2_leggings",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.LEGGINGS, "nanosuit_2",
                nanosuit2Properties,
                NANOSUIT_2_LEGGINGS_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_2_BOOTS = ITEMS.register("nanosuit_2_boots",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.BOOTS, "nanosuit_2",
                nanosuit2Properties,
                NANOSUIT_2_BOOTS_UPGRADES
            ));


    // Nanosuit 2B

    public static final RegistryObject<Item> NANOSUIT_2B_HELMET = ITEMS.register("nanosuit_2b_helmet",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.HELMET, "nanosuit_2b",
                nanosuit2BProperties,
                NANOSUIT_2_HELMET_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_CHESTPLATE = ITEMS.register("nanosuit_2b_chestplate",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.CHESTPLATE, "nanosuit_2b",
                nanosuit2BProperties,
                NANOSUIT_2_CHESTPLATE_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_LEGGINGS = ITEMS.register("nanosuit_2b_leggings",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.LEGGINGS, "nanosuit_2b",
                nanosuit2BProperties,
                NANOSUIT_2_LEGGINGS_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_BOOTS = ITEMS.register("nanosuit_2b_boots",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.BOOTS, "nanosuit_2b",
                nanosuit2BProperties,
                NANOSUIT_2_BOOTS_UPGRADES
            ));

    // Nanosuit 1

    public static final RegistryObject<Item> NANOSUIT_1_HELMET = ITEMS.register("nanosuit_1_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.HELMET, "nanosuit_1",
                nanosuit1Properties,
                NANOSUIT_1_HELMET_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_1_CHESTPLATE = ITEMS.register("nanosuit_1_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.CHESTPLATE, "nanosuit_1",
                nanosuit1Properties,
                NANOSUIT_1_CHESTPLATE_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_1_LEGGINGS = ITEMS.register("nanosuit_1_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.LEGGINGS, "nanosuit_1",
                nanosuit1Properties,
                NANOSUIT_1_LEGGINGS_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_1_BOOTS = ITEMS.register("nanosuit_1_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.BOOTS, "nanosuit_1",
                nanosuit1Properties,
                NANOSUIT_1_BOOTS_UPGRADES
            ));

    // Nanosuit KPA

    public static final RegistryObject<Item> NANOSUIT_KPA_HELMET = ITEMS.register("nanosuit_kpa_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.HELMET, "nanosuit_kpa",
                nanosuitKPAProperties,
                NANOSUIT_1_HELMET_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_CHESTPLATE = ITEMS.register("nanosuit_kpa_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.CHESTPLATE, "nanosuit_kpa",
                nanosuitKPAProperties,
                NANOSUIT_1_CHESTPLATE_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_LEGGINGS = ITEMS.register("nanosuit_kpa_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.LEGGINGS, "nanosuit_kpa",
                nanosuitKPAProperties,
                NANOSUIT_1_LEGGINGS_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_BOOTS = ITEMS.register("nanosuit_kpa_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.BOOTS, "nanosuit_kpa",
                nanosuitKPAProperties,
                NANOSUIT_1_BOOTS_UPGRADES
            ));

    //Nanosuit Remastered

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_HELMET = ITEMS.register("nanosuit_remastered_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.HELMET, "nanosuit_remastered",
                nanosuitRemasteredProperties,
                NANOSUIT_REMASTERED_HELMET_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_CHESTPLATE = ITEMS.register("nanosuit_remastered_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.CHESTPLATE, "nanosuit_remastered",
                nanosuitRemasteredProperties,
                NANOSUIT_REMASTERED_CHESTPLATE_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_LEGGINGS = ITEMS.register("nanosuit_remastered_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.LEGGINGS, "nanosuit_remastered",
                nanosuitRemasteredProperties,
                NANOSUIT_REMASTERED_LEGGINGS_UPGRADES
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_BOOTS = ITEMS.register("nanosuit_remastered_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.BOOTS, "nanosuit_remastered",
                nanosuitRemasteredProperties,
                NANOSUIT_REMASTERED_BOOTS_UPGRADES
            ));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}