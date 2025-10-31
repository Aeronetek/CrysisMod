package com.blaster.crysismod.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.damagesource.ModDamageTypes;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.item.custom.*;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.types.*;
import com.blaster.crysismod.sound.ModSounds;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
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
    public static final RegistryObject<Item> RAW_URANIUM = ITEMS.register("raw_uranium",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DEPLETED_URANIUM = ITEMS.register("depleted_uranium",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENRICHED_URANIUM = ITEMS.register("enriched_uranium",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_TIN = ITEMS.register("raw_tin",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TIN_INGOT = ITEMS.register("tin_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TIN_NUGGET = ITEMS.register("tin_nugget",
            () -> new Item(new Item.Properties()));

    // Ranged Weapons
    public static final RegistryObject<Item> PREDATOR_BOW = ITEMS.register("predator_bow",
            () -> new PredatorBowItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DETONATOR = ITEMS.register("detonator",
            () -> new DetonatorItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> PISTOL = ITEMS.register("pistol",
            () -> new PistolItem((GunProperties) new GunProperties()
                    .fallTime(60)
                    .cooldown(0)
                    .scopingX(-0.56f)
                    .scopingY(0.25f)
                    .scopingZ(0.25f)
                    .clipSize(20)
                    .fireSound(ModSounds.PISTOL_SHOOT.get())
                    .recoil(4.5f)
                    .projectileSpeed(0.5f)
                    .stacksTo(1)));
    public static final RegistryObject<Item> PRECISION_RIFLE = ITEMS.register("precision_rifle",
            () -> new GunItem((GunProperties) new GunProperties()
                    .gunDamage(20f)
                    .critDamage(5f)
                    .fallTime(80)
                    .cooldown(1.0f)
                    .scopingX(-0.53f)
                    .scopingY(0.45f)
                    .scopingZ(0.30f)
                    .clipSize(10)
                    .fireSound(ModSounds.PRECISION_RIFLE_SHOOT.get())
                    .recoil(15.0f)
                    .type(GunProperties.GunType.SNIPER)
                    .stacksTo(1)));
    public static final RegistryObject<Item> SCAR = ITEMS.register("scar",
            () -> new RapidFireGunItem((GunProperties) new GunProperties()
                    .gunDamage(1.85f)
                    .critDamage(2f)
                    .fallTime(40)
                    .cooldown(0.1f)
                    .scopingX(-0.53f)
                    .scopingY(0.45f)
                    .scopingZ(0.30f)
                    .clipSize(40)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .recoil(5.5f)
                    .projectileSpeed(0.75f)
                    .type(GunProperties.GunType.RIFLE)
                    .stacksTo(1)));
    public static final RegistryObject<Item> FY71 = ITEMS.register("fy71",
            () -> new RapidFireGunItem((GunProperties) new GunProperties()
                    .gunDamage(1.75f)
                    .critDamage(2f)
                    .fallTime(40)
                    .cooldown(0.1f)
                    .scopingX(-0.53f)
                    .scopingY(0.45f)
                    .scopingZ(0.5f)
                    .projectileSpeed(0.75f)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .type(GunProperties.GunType.RIFLE)
                    .stacksTo(1)));
    public static final RegistryObject<Item> SMG = ITEMS.register("smg",
            () -> new RapidFireGunItem((GunProperties) new GunProperties()
                    .gunDamage(1.5f)
                    .critDamage(2f)
                    .fallTime(40)
                    .cooldown(0.1f)
                    .scopingX(-0.53f)
                    .scopingY(0.48f)
                    .scopingZ(0.5f)
                    .clipSize(50)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .projectileSpeed(0.85f)
                    .recoil(10f)
                    .type(GunProperties.GunType.MACHINE_GUN)
                    .stacksTo(1)));
    public static final RegistryObject<Item> SHOTGUN = ITEMS.register("shotgun",
            () -> new ShotgunItem((GunProperties) new GunProperties()
                    .gunDamage(1f)
                    .critDamage(2f)
                    .fallTime(40)
                    .cooldown(1.0f)
                    .scopingX(-0.53f)
                    .scopingY(0.45f)
                    .scopingZ(0.5f)
                    .clipSize(8)
                    .fireSound(ModSounds.SHOTGUN_SHOOT.get())
                    .projectileSpeed(0.5f)
                    .recoil(9f)
                    .type(GunProperties.GunType.RIFLE)
                    .stacksTo(1)));
    public static final RegistryObject<Item> GAUSS_RIFLE = ITEMS.register("gauss_rifle",
            () -> new GaussRifleItem((GunProperties) new GunProperties()
                    .gunDamage(30f)
                    .critDamage(5f)
                    .fallTime(100)
                    .cooldown(2.5f)
                    .scopingX(-0.535f)
                    .scopingY(0.415f)
                    .scopingZ(0.5f)
                    .clipSize(5)
                    .fireSound(ModSounds.GAUSS_RIFLE_SHOOT.get())
                    .recoil(7.5f)
                    .type(GunProperties.GunType.SNIPER)
                    .stacksTo(1)));
    public static final RegistryObject<Item> MINIGUN = ITEMS.register("minigun",
            () -> new MinigunItem((GunProperties) new GunProperties()
                    .gunDamage(1.25f)
                    .critDamage(0f)
                    .fallTime(60)
                    .cooldown(0.05f)
                    .scopingX(-0.0f)
                    .scopingY(0.0f)
                    .scopingZ(0.0f)
                    .clipSize(100)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .projectileSpeed(0.45f)
                    .type(GunProperties.GunType.MACHINE_GUN)
                    .recoil(3.5f)
                    .stacksTo(1)));
    public static final RegistryObject<Item> MOAC = ITEMS.register("moac",
            () -> new MoacItem((GunProperties) new GunProperties()
                    .gunDamage(1.75f)
                    .critDamage(0f)
                    .fallTime(60)
                    .cooldown(0.1f)
                    .scopingX(-0.0f)
                    .scopingY(0.0f)
                    .scopingZ(0.0f)
                    .clipSize(50)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .projectileSpeed(0.75f)
                    .recoil(4.5f)
                    .type(GunProperties.GunType.MACHINE_GUN)
                    .stacksTo(1)));
    public static final RegistryObject<Item> MISSILE_LAUNCHER = ITEMS.register("missile_launcher",
            () -> new MissileLauncherItem((GunProperties) new GunProperties()
                    .gunDamage(5f)
                    .critDamage(2f)
                    .cooldown(2.5f)
                    .scopingX(-0.3425f)
                    .scopingY(0.066f)
                    .scopingZ(0.5f)
                    .clipSize(1)
                    .type(GunProperties.GunType.MISSILE_LAUNCHER)
                    .recoil(9.5f)
                    .fireSound(ModSounds.PRECISION_RIFLE_SHOOT.get())
                    .stacksTo(1)));
    public static final RegistryObject<Item> TAC_CANNON = ITEMS.register("tac_cannon",
            () -> new TacCannonItem((GunProperties) new GunProperties()
                    .gunDamage(40f)
                    .critDamage(10f)
                    .cooldown(5.0f)
                    .scopingX(-0.3425f)
                    .scopingY(0.066f)
                    .scopingZ(0.5f)
                    .clipSize(1)
                    .fireSound(ModSounds.MACHINE_GUN_SHOOT.get())
                    .recoil(20f)
                    .type(GunProperties.GunType.MISSILE_LAUNCHER)
                    .stacksTo(1)));

    //Ammunition
    public static final RegistryObject<Item> CARBON_IMPACT_ARROW = ITEMS.register("carbon_impact_arrow",
            () -> new CarbonImpactArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> AIR_BURST_FRAGMENT_ARROW = ITEMS.register("air_burst_fragment_arrow",
            () -> new AirBurstFragmentArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> SUPER_THERMITE_ARROW = ITEMS.register("super_thermite_arrow",
            () -> new SuperThermiteArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> ELECTRO_ARROW = ITEMS.register("electro_arrow",
            () -> new ElectroArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> RECON_ARROW = ITEMS.register("recon_arrow",
            () -> new ReconArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> BULLET = ITEMS.register("bullet",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MISSILE = ITEMS.register("missile",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GAUSS_BULLET = ITEMS.register("gauss_bullet",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TACTICAL_NUCLEAR_GRENADE = ITEMS.register("tactical_nuclear_grenade",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> C4 = ITEMS.register("c4",
            () -> new C4Item(new Item.Properties()));
    public static final RegistryObject<Item> LAND_MINE = ITEMS.register("land_mine",
            () -> new LandMineItem(new Item.Properties()));
    public static final RegistryObject<Item> FRAG_GRENADE = ITEMS.register("frag_grenade",
            () -> new FragGrenadeItem(new Item.Properties()));
    public static final RegistryObject<Item> FLASHBANG_GRENADE = ITEMS.register("flashbang",
            () -> new FlashbangItem(new Item.Properties()));
    public static final RegistryObject<Item> SMOKE_GRENADE = ITEMS.register("smoke_grenade",
            () -> new SmokeGrenadeItem(new Item.Properties()));

    private static final float Nanosuit2Speed = 1.5f;
    private static final float Nanosuit2BSpeed = Nanosuit2Speed;
    private static final float Nanosuit1Speed = 1.325f;
    private static final float NanosuitKPASpeed = 1.25f;
    private static final float NanosuitRemasteredSpeed = 1.4f;
    // Nanosuit 2
    private static final NanosuitProperties nanosuit2Properties = new NanosuitProperties()
    		.defaultSuitMode(SuitMode.NULL)
    		.strengthAttackDrain(20)
    		.armorDrain(0.075f)
            .damageToEnergyMultiplier(3.0f)
            .strengthDamage(25)
            .jumpEnergyDrain(15)
            .jumpHeight(2.5f)
            .speed(Nanosuit2Speed)
            .speedDrain(0.165f)
            .cloakDrain(1.0f)
            .allowedModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED, SuitMode.MAXIMUM_STRENGTH, SuitMode.MAXIMUM_SPEED, SuitMode.NULL)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED)
            .themeColor(Color.WHITE)
            .selectionColor(new Color(183, 5, 5));

    public static final RegistryObject<Item> NANOSUIT_2_HELMET = ITEMS.register("nanosuit_2_helmet",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.HELMET, "nanosuit_2", nanosuit2Properties,
                        new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet1"), 1, 0.5f, 1, 7),
                        new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.helmet2"), 1, 1.15f, 1, 1, 19),
                        new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet3"), 0.5F, 1, 1, 24)
                    ));
    public static final RegistryObject<Item> NANOSUIT_2_CHESTPLATE = ITEMS.register("nanosuit_2_chestplate",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.CHESTPLATE, "nanosuit_2", nanosuit2Properties,
                    new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.chestplate1"), 1.5f, 0.5f, 1.5f, 5),
                    new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.chestplate2"), 1.25f,  1, 1, 1, 23),
                    new CloakUpgrade(Component.translatable("nanosuit2.upgrade.chestplate3"),  0.75f, 28)
                    ));

    public static final RegistryObject<Item> NANOSUIT_2_LEGGINGS = ITEMS.register("nanosuit_2_leggings",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.LEGGINGS, "nanosuit_2", nanosuit2Properties,
                    new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.leggings1"), 1, 1, 0.75f, 0.75f, 9),
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.leggings2"), 1.05f, 1, 17),
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.leggings3"), 1.15f, 1, 25)
            ));

    public static final RegistryObject<Item> NANOSUIT_2_BOOTS = ITEMS.register("nanosuit_2_boots",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2, ArmorItem.Type.BOOTS, "nanosuit_2", nanosuit2Properties,
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.boots1"), 0.75f, 0.5f, 5),
                    new CloakUpgrade(Component.translatable("nanosuit2.upgrade.boots2"), 0.75f, 15),
                    new AirStompUpgrade(Component.translatable("nanosuit2.upgrade.boots3"),  30)
            ));


    // Nanosuit 2B

    private static final NanosuitProperties nanosuit2BProperties = new NanosuitProperties()
    		.armorDrain(0.1f)
    		.defaultSuitMode(SuitMode.NULL)
    		.strengthAttackDrain(20)
    		.damageToEnergyMultiplier(3)
    		.jumpEnergyDrain(15)
    		.strengthDamage(25)
    		.jumpHeight(2.15f)
    		.speed(Nanosuit2BSpeed)
    		.speedDrain(0.165f)
    		.cloakDrain(1)
			.allowedModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED, SuitMode.MAXIMUM_STRENGTH, SuitMode.MAXIMUM_SPEED, SuitMode.NULL)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED)
            .themeColor(new Color(55, 131, 141))
            .selectionColor(new Color(183, 5, 5));

    public static final RegistryObject<Item> NANOSUIT_2B_HELMET = ITEMS.register("nanosuit_2b_helmet",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.HELMET, "nanosuit_2b",
                    nanosuit2BProperties,
                    new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet1"), 1, 0.5f, 1, 7),
                    new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.helmet2"), 1, 1.15f, 1, 1, 19),
                    new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.helmet3"), 0.5F, 1, 1, 24)
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_CHESTPLATE = ITEMS.register("nanosuit_2b_chestplate",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.CHESTPLATE, "nanosuit_2b",
                    nanosuit2BProperties,
                    new ArmorUpgrade(Component.translatable("nanosuit2.upgrade.chestplate1"), 1.5f, 0.5f, 1.5f, 5),
                    new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.chestplate2"), 1.25f,  1, 1, 1, 23),
                    new CloakUpgrade(Component.translatable("nanosuit2.upgrade.chestplate3"),  0.75f, 28)
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_LEGGINGS = ITEMS.register("nanosuit_2b_leggings",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.LEGGINGS, "nanosuit_2b",
                    nanosuit2BProperties,
                    new StrengthUpgrade(Component.translatable("nanosuit2.upgrade.leggings1"), 1, 1, 0.75f, 0.75f, 9),
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.leggings2"), 1.15f, 1, 17),
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.leggings3"), 1.15f, 1, 25)
            ));

    public static final RegistryObject<Item> NANOSUIT_2B_BOOTS = ITEMS.register("nanosuit_2b_boots",
            () -> new NanosuitTwoItem(ModArmorMaterials.NANOSUIT_2B, ArmorItem.Type.BOOTS, "nanosuit_2b",
                    nanosuit2BProperties,
                    new SpeedUpgrade(Component.translatable("nanosuit2.upgrade.boots1"), 0.75f, 0.5f, 5),
                    new CloakUpgrade(Component.translatable("nanosuit2.upgrade.boots2"), 0.75f, 15),
                    new AirStompUpgrade(Component.translatable("nanosuit2.upgrade.boots3"),  30)
            ));

    // Nanosuit 1

    private static final NanosuitProperties nanosuit1Properties = new NanosuitProperties()
    		.damageToEnergyMultiplier(6.0f)
    		.jumpHeight(2.025f)
    		.jumpEnergyDrain(35)
    		.strengthAttackDrain(30)
    		.speed(Nanosuit1Speed)
    		.jumpEnergyDrain(30)
    		.speedDrain(0.7575f)
    		.cloakDrain(2.5f);


    public static final RegistryObject<Item> NANOSUIT_1_HELMET = ITEMS.register("nanosuit_1_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.HELMET, "nanosuit_1",
                    nanosuit1Properties,
                    new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.helmet1"), 1, 0.85f, 1, 4),
                    new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.helmet2"), 1.25f, 1, 27)
                    ));

    public static final RegistryObject<Item> NANOSUIT_1_CHESTPLATE = ITEMS.register("nanosuit_1_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.CHESTPLATE, "nanosuit_1",
                    nanosuit1Properties,
                    new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.chestplate1"), 1, 0.85f, 1, 14),
                    new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.chestplate2"), 1.25f, 1, 0.9f, 0.9f, 26)
            ));

    public static final RegistryObject<Item> NANOSUIT_1_LEGGINGS = ITEMS.register("nanosuit_1_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.LEGGINGS, "nanosuit_1",
                    nanosuit1Properties,
                    new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.leggings1"), 1, 0.85f, 15),
                    new CloakUpgrade(Component.translatable("nanosuit1.upgrade.leggings2"), 0.8f, 18)
            ));

    public static final RegistryObject<Item> NANOSUIT_1_BOOTS = ITEMS.register("nanosuit_1_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_1, ArmorItem.Type.BOOTS, "nanosuit_1",
                    nanosuit1Properties,
                    new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.boots1"), 1, 1.15f, 1, 1, 7),
                    new CloakUpgrade(Component.translatable("nanosuit1.upgrade.boots2"), 0.75f, 6)
            ));

    // Nanosuit KPA

    private static final NanosuitProperties nanosuitKPAProperties = new NanosuitProperties()
    		.jumpEnergyDrain(40)
    		.jumpHeight(1.75f)
    		.strengthAttackDrain(35)
    		.speed(NanosuitKPASpeed)
    		.speedDrain(1f)
    		.strengthDamage(15)
    		.cloakDrain(3.5f)
            .themeColor(new Color(234, 250, 57))
            .selectionColor(new Color(255, 136, 0));

    public static final RegistryObject<Item> NANOSUIT_KPA_HELMET = ITEMS.register("nanosuit_kpa_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.HELMET, "nanosuit_kpa",
                    nanosuitKPAProperties,
                    new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.helmet1"), 1, 0.85f, 1, 4),
                    new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.helmet2"), 1.25f, 1, 27)
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_CHESTPLATE = ITEMS.register("nanosuit_kpa_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.CHESTPLATE, "nanosuit_kpa",
                    nanosuitKPAProperties,
                    new ArmorUpgrade(Component.translatable("nanosuit1.upgrade.chestplate1"), 1, 0.85f, 1, 14),
                    new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.chestplate2"), 1.25f, 1, 0.9f, 0.9f, 26)
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_LEGGINGS = ITEMS.register("nanosuit_kpa_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.LEGGINGS, "nanosuit_kpa",
                    nanosuitKPAProperties,
                    new SpeedUpgrade(Component.translatable("nanosuit1.upgrade.leggings1"), 1, 0.85f, 15),
                    new CloakUpgrade(Component.translatable("nanosuit1.upgrade.leggings2"), 0.8f, 18)
            ));

    public static final RegistryObject<Item> NANOSUIT_KPA_BOOTS = ITEMS.register("nanosuit_kpa_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_KPA, ArmorItem.Type.BOOTS, "nanosuit_kpa",
                    nanosuitKPAProperties,
                    new StrengthUpgrade(Component.translatable("nanosuit1.upgrade.boots1"), 1, 1.15f, 1, 1, 7),
                    new CloakUpgrade(Component.translatable("nanosuit1.upgrade.boots2"), 0.75f, 6)
            ));

    //Nanosuit Remastered

    private static final NanosuitProperties nanosuitRemasteredProperties = new NanosuitProperties()
    		.armorDrain(0.157f)
    		.defaultSuitMode(SuitMode.MAXIMUM_STRENGTH)
    		.strengthAttackDrain(20)
    		.damageToEnergyMultiplier(3)
    		.jumpEnergyDrain(15)
    		.strengthDamage(25)
    		.jumpHeight(2.15f)
    		.speed(NanosuitRemasteredSpeed)
    		.speedDrain(0.165f)
    		.cloakDrain(1)
            .energyDependantModes(SuitMode.MAXIMUM_ARMOR, SuitMode.CLOAK_ENGAGED);

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_HELMET = ITEMS.register("nanosuit_remastered_helmet",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.HELMET, "nanosuit_remastered",
                    nanosuitRemasteredProperties,
                    new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet1"), 0.85f, 1, 1.15f, 4),
                    new SpeedUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet2"), 1.25f, 1, 27),
                    new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.helmet3"), 1f, 1.25f, 1, 1, 32)
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_CHESTPLATE = ITEMS.register("nanosuit_remastered_chestplate",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.CHESTPLATE, "nanosuit_remastered",
                    nanosuitRemasteredProperties,
                    new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate1"), 1, 0.85f, 1, 14),
                    new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate2"), 1.25f, 1, 0.9f, 0.9f, 26),
                    new DamageTypeReductionUpgrade(Component.translatable("nanosuitRemastered.upgrade.chestplate3"), ModDamageTypes.BULLETs, 50, 26)
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_LEGGINGS = ITEMS.register("nanosuit_remastered_leggings",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.LEGGINGS, "nanosuit_remastered",
                    nanosuitRemasteredProperties,
                    new CloakUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings1"), 0.8f, 18),
                    new SpeedUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings2"), 1, 0.9f, 15),
                    new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.leggings3"), 1, 1, 0.85f, 1, 15)
            ));

    public static final RegistryObject<Item> NANOSUIT_REMASTERED_BOOTS = ITEMS.register("nanosuit_remastered_boots",
            () -> new NanosuitOneItem(ModArmorMaterials.NANOSUIT_REMASTERED, ArmorItem.Type.BOOTS, "nanosuit_remastered",
                    nanosuitRemasteredProperties,
                    new CloakUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots1"), 0.75f, 6),
                    new StrengthUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots2"), 1, 1, 0.9f, 0.875f, 7),
                    new ArmorUpgrade(Component.translatable("nanosuitRemastered.upgrade.boots3"), 1, 1, 1.25f, 7)
            ));

    //Spawn Eggs:

    public static final RegistryObject<Item> EXPLOSIVE_BARREL = ITEMS.register("explosive_barrel",
            () -> new ExplosiveBarrelItem(new Item.Properties()));

    public static final RegistryObject<Item> SOLDIER_SPAWN_EGG = ITEMS.register("soldier_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.SOLDIER, new Color(55, 84, 32, 255).getRGB(), new Color(38, 52, 27, 255).getRGB(), new Item.Properties()));

    public static final RegistryObject<Item> NANO_SOLDIER_SPAWN_EGG = ITEMS.register("nano_soldier_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntityTypes.NANO_SOLDIER, new Color(102, 102, 51, 255).getRGB(), new Color(51, 51, 0, 255).getRGB(), new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}