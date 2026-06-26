package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.item.ModArmorMaterials;
import com.blaster.crysismod.item.NanosuitProperties;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitTwo;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class NanosuitTwoItem extends NanosuitItem {

    public NanosuitTwoItem(ModArmorMaterials material, Type type, String suitName, NanosuitProperties properties, NanosuitUpgrade... upgrades) {
        super(material, type, suitName, properties, upgrades);
    }

    @Override
    public Nanosuit createNanosuit(Player entity) {
        return new NanosuitTwo(this.suitName, entity, this.properties);
    }

    @Override
    public String getHoverTextForSuitMode(Player player, SuitMode suitMode, ItemStack self) {

        Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);
        if (nanosuit instanceof NanosuitTwo suit) {
            if (suitMode == SuitMode.MAXIMUM_SPEED)
                return suitMode.getName() + ": " + (suit.isSpeed() ? "Enabled" : "Disabled");
            if (suitMode == SuitMode.MAXIMUM_STRENGTH)
                return suitMode.getName() + ": " + (suit.isStrength() ? "Enabled" : "Disabled");
        }
    	return super.getHoverTextForSuitMode(player, suitMode, self);
    }
    


}
