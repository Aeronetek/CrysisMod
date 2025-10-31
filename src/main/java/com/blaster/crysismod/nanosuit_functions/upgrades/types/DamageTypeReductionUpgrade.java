package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.damagesource.ModDamageTypes;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

public class DamageTypeReductionUpgrade extends NanoSuitUpgrade {

    private final ResourceKey<DamageType> damageType;
    private final int percentReduction;

    public DamageTypeReductionUpgrade(Component name, ResourceKey<DamageType> damageType, int percentReduction, int price) {
        super(name, price);
        this.damageType = damageType;
        this.percentReduction = percentReduction;
    }

    @Override
    public void onHurt(Player player, LivingHurtEvent event) {
        if (event.getSource().is(damageType)) {
            float percent = percentReduction / 100f;
            event.setAmount(event.getAmount() * percent);
        }
        super.onHurt(player, event);
    }

    public DamageType getDamageType(Level level){
        return ModDamageTypes.getDamageType(damageType, level);
    }

    @Override
    public Component getDescription() {
        return Component.translatable("upgrades.description.damage_source_reduction", damageType.location().getPath().replace(":"+damageType.location().getNamespace(), ""), percentReduction);
    }
}
