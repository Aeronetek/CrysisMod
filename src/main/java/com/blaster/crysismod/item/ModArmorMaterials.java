package com.blaster.crysismod.item;

import com.blaster.crysismod.CrysisMod;
import net.minecraft.Util;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.function.Supplier;

@SuppressWarnings("deprecation")
public enum ModArmorMaterials implements ArmorMaterial {
    NANOSUIT_1("nanosuit_1", 132, Util.make(new EnumMap<>(ArmorItem.Type.class), (defenseMap) -> {
        defenseMap.put(ArmorItem.Type.BOOTS, 2);
        defenseMap.put(ArmorItem.Type.LEGGINGS, 3);
        defenseMap.put(ArmorItem.Type.CHESTPLATE, 5);
        defenseMap.put(ArmorItem.Type.HELMET, 2);
    }),100, SoundEvents.ARMOR_EQUIP_IRON,
            0.0F, 0.0F, () -> Ingredient.of(ModItems.NANO_CATALYST.get())),
    NANOSUIT_REMASTERED("nanosuit_remastered", 148, Util.make(new EnumMap<>(ArmorItem.Type.class), (defenseMap) -> {
        defenseMap.put(ArmorItem.Type.BOOTS, 2);
        defenseMap.put(ArmorItem.Type.LEGGINGS, 4);
        defenseMap.put(ArmorItem.Type.CHESTPLATE, 6);
        defenseMap.put(ArmorItem.Type.HELMET, 2);
    }), 100, SoundEvents.ARMOR_EQUIP_IRON,
            0.0F, 0.0F, () -> Ingredient.of(ModItems.NANO_CATALYST.get())),
    NANOSUIT_KPA("nanosuit_kpa", 100, Util.make(new EnumMap<>(ArmorItem.Type.class), (defenseMap) -> {
        defenseMap.put(ArmorItem.Type.BOOTS, 1);
        defenseMap.put(ArmorItem.Type.LEGGINGS, 2);
        defenseMap.put(ArmorItem.Type.CHESTPLATE, 4);
        defenseMap.put(ArmorItem.Type.HELMET, 1);
    }), 100, SoundEvents.ARMOR_EQUIP_GOLD,
            0.0F, 0.0F, () -> Ingredient.of(ModItems.NANO_CATALYST.get())),
    NANOSUIT_2("nanosuit_2", 160, Util.make(new EnumMap<>(ArmorItem.Type.class), (defenseMap) -> {
        defenseMap.put(ArmorItem.Type.BOOTS, 5);
        defenseMap.put(ArmorItem.Type.LEGGINGS, 8);
        defenseMap.put(ArmorItem.Type.CHESTPLATE, 10);
        defenseMap.put(ArmorItem.Type.HELMET, 5);
    }), 100, SoundEvents.ARMOR_EQUIP_IRON,
            2.0F, 0.0F, () -> Ingredient.of(ModItems.NANO_CATALYST.get())),
    NANOSUIT_2B("nanosuit_2b", 40, Util.make(new EnumMap<>(ArmorItem.Type.class), (defenseMap) -> {
        defenseMap.put(ArmorItem.Type.BOOTS, 1);
        defenseMap.put(ArmorItem.Type.LEGGINGS, 2);
        defenseMap.put(ArmorItem.Type.CHESTPLATE, 2);
        defenseMap.put(ArmorItem.Type.HELMET, 1);
    }), 100, SoundEvents.ARMOR_EQUIP_LEATHER,
            0.0F, 0.0F, () -> Ingredient.of(ModItems.NANO_CATALYST.get()));


    private static final EnumMap<ArmorItem.Type, Integer> HEALTH_FUNCTION_FOR_TYPE = Util.make(new EnumMap<>(ArmorItem.Type.class), (durabilityMap) -> {
        durabilityMap.put(ArmorItem.Type.BOOTS, 13);
        durabilityMap.put(ArmorItem.Type.LEGGINGS, 15);
        durabilityMap.put(ArmorItem.Type.CHESTPLATE, 16);
        durabilityMap.put(ArmorItem.Type.HELMET, 11);
    });
    private final String name;
    private final int durabilityMultiplier;
    private final int upgradeValue;
    private final EnumMap<ArmorItem.Type, Integer> defenseMap;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
	private final LazyLoadedValue<Ingredient> repairIngredient;

	ModArmorMaterials(String name, int durabilityMultiplier, EnumMap<ArmorItem.Type, Integer> defenseMap, int upgradeValue, SoundEvent equipSound, float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.defenseMap = defenseMap;
        this.upgradeValue = upgradeValue;
        this.sound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredient = new LazyLoadedValue<>(repairIngredient);
    }

    @Override
    public int getDurabilityForType(ArmorItem.Type type) {
        return HEALTH_FUNCTION_FOR_TYPE.get(type) * this.durabilityMultiplier;
    }

    @Override
    public int getDefenseForType(ArmorItem.Type type) {
        return defenseMap.get(type);
    }

    public int getEnchantmentValue() {
        return this.upgradeValue;
    }

    public SoundEvent getEquipSound() {
        return this.sound;
    }

	public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    public String getName() {
        return CrysisMod.MODID + ":" + this.name;
    }

    public float getToughness() {
        return this.toughness;
    }

    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }

}
