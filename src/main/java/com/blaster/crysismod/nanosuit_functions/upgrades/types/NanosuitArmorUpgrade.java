package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public class NanosuitArmorUpgrade extends NanosuitUpgrade {

    public final Enchantment upgrade;

    private static int CalculatePrice(Enchantment value) {
        int price = (int) Math.pow(Math.max(value.getMaxLevel(), 2), 2);
        switch (value.getRarity()) {
            case COMMON -> {}
            case UNCOMMON -> price *= 1.5;
            case RARE -> price *= 2;
            case VERY_RARE -> price *= 3;
        }
        return price;
    }

    public NanosuitArmorUpgrade(Enchantment value) {
        super(value.getFullname(value.getMaxLevel()), NanosuitArmorUpgrade.CalculatePrice(value));
        this.upgrade = value;
    }

    @Override
    public void onEnable(ItemStack stack) {
        AddTheUpgrade: {
            var tag = stack.getOrCreateTag();
            if (!tag.contains("Enchantments", 9))
                tag.put("Enchantments", new ListTag());

            ListTag listtag = tag.getList("Enchantments", 10);
            listtag.add(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
        }
        MarkNotDisabled: {
            var tag = stack.getOrCreateTag();
            if (!tag.contains("DisabledEnchantments", 9))
                return;

            ListTag listtag = tag.getList("DisabledEnchantments", 10);
            listtag.remove(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
        }
        super.onEnable(stack);
    }

    @Override
    public void onDisable(ItemStack stack) {
        RemoveTheUpgrade: {
            var tag = stack.getOrCreateTag();
            if (!tag.contains("Enchantments", 9))
                return;

            ListTag listtag = tag.getList("Enchantments", 10);
            listtag.remove(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
        }
        MarkAsDisabled: {
            var tag = stack.getOrCreateTag();
            if (!tag.contains("DisabledEnchantments", 9)) {
                tag.put("DisabledEnchantments", new ListTag());
            }

            ListTag listtag = tag.getList("DisabledEnchantments", 10);
            listtag.add(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
        }
        super.onDisable(stack);
    }

    public void unlockArmorUpgradeClient(Player player, ItemStack stack, EquipmentSlot equipmentSlot, boolean disabled) {
        if (!disabled) {
            this.onEnable(stack);
        } else {
            MarkAsDisabled: {
                var tag = stack.getOrCreateTag();
                if (!tag.contains("DisabledEnchantments", 9)) {
                    tag.put("DisabledEnchantments", new ListTag());
                }

                ListTag listtag = tag.getList("DisabledEnchantments", 10);
                listtag.add(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
            }
        }
    }

    public boolean isEnabled(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        if (!tag.contains("DisabledEnchantments", 9)) {
            tag.put("DisabledEnchantments", new ListTag());
        }

        ListTag listtag = tag.getList("DisabledEnchantments", 10);
        return !listtag.contains(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
    }

    public boolean isUnlocked(ItemStack stack) {
        var tag = stack.getOrCreateTag();
        if (tag.contains("Enchantments", 9)) {

            ListTag upgrades = tag.getList("Enchantments", 10); {
                if (upgrades.contains(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel())))
                    return true;
            }
        }

        if (tag.contains("DisabledEnchantments", 9)) {
            ListTag disabled = tag.getList("DisabledEnchantments", 10);
            return disabled.contains(EnchantmentHelper.storeEnchantment(EnchantmentHelper.getEnchantmentId(this.upgrade), this.upgrade.getMaxLevel()));
        }

        return  false;
    }
}
