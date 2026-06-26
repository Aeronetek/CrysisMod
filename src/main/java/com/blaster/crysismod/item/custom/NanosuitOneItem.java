package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.item.ModArmorMaterials;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitOne;
import com.blaster.crysismod.nanosuit_functions.NanosuitTwo;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.world.entity.player.Player;

public class NanosuitOneItem extends NanosuitItem {
    public NanosuitOneItem(ModArmorMaterials material, Type type, String suitName, NanosuitProperties properties, NanosuitUpgrade... upgrades) {
        super(material, type, suitName, properties, upgrades);
    }

    @Override
    public Nanosuit createNanosuit(Player entity) {
        return new NanosuitOne(this.suitName, entity, this.properties);
    }
}
