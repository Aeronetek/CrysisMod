package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.event.ClientEvents;
import com.blaster.crysismod.item.ModArmorMaterials;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasANanosuitHelmet;
import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasNanosuit1;

public class NanosuitOneItem extends NanosuitItem {
    public NanosuitOneItem(ModArmorMaterials material, Type type, String suitName, NanosuitProperties properties, NanoSuitUpgrade... upgrades) {
        super(material, type, suitName, properties, upgrades);
    }

    @Override
    public void tickArmor(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof Player player)
            if (hasNanosuit1(player) && player.level().isClientSide()) {
                if (PlayerData.getMode(player) == SuitMode.MAXIMUM_ARMOR) {
                    //Armor Mode
                    player.setMaxUpStep(0.6f);
                } else if (PlayerData.getMode(player) == SuitMode.MAXIMUM_STRENGTH) {
                    //Strength Mode
                    player.setMaxUpStep(1.5f);
                } else if (PlayerData.getMode(player) == SuitMode.MAXIMUM_SPEED) {
                    //Speed Mode
                    player.setMaxUpStep(1.0f);
                } else if (PlayerData.getMode(player) == SuitMode.CLOAK_ENGAGED) {
                    //Cloak Mode
                    player.setMaxUpStep(0.6f);
                }
            }
        super.tickArmor(stack, level, entity);

    }
}
