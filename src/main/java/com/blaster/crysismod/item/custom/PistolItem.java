package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.client.render.item.CustomItemRenderer;
import com.blaster.crysismod.client.render.item.PistolRenderer;
import com.blaster.crysismod.client.render.item.PredatorBowRenderer;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import com.blaster.crysismod.item.interfaces.IRenderable;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class PistolItem extends GunItem implements IModeSwitchable, IRenderable {


    public PistolItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public void shoot(LivingEntity entity,  Level level) {
        if (!isBurstFire) {
            super.shoot(entity, level);
        }
        else {
            super.shoot(entity, level);
            super.shoot(entity, level);
        }
    }

    @Override
    public void switchMode(ItemStack stack, Player player) {
        isBurstFire = !isBurstFire;
        player.displayClientMessage(Component.literal("Pistol is now in " + (isBurstFire ? "Burst Mode" : "Single Fire Mode")).withStyle(ChatFormatting.AQUA), true);
    }

    @Override
    public void initializeRenderer(Consumer<ICustomRenderer> consumer) {
        consumer.accept(new ICustomRenderer() {
            private final CustomItemRenderer itemRenderer = new PistolRenderer();

            @Override
            @NotNull
            public CustomItemRenderer getCustomRenderer() {
                return itemRenderer;
            }
        });
    }

}
