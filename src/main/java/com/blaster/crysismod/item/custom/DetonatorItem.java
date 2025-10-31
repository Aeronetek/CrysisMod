package com.blaster.crysismod.item.custom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DetonatorItem extends Item {
    private boolean transmitting = false;
    int transmittingTime = 0;
    public DetonatorItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        level.playSound((Player)null, player.getX(), player.getY(), player.getZ(), SoundEvents.SNOWBALL_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        transmittingTime = 5;
        setTransmitting(true);
        player.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int integer, boolean aBoolean) {
        transmittingTime--;
        if (transmittingTime <= 0){
            setTransmitting(false);
        }
        super.inventoryTick(itemStack, level, entity, integer, aBoolean);
    }

    public void setTransmitting(boolean transmitting) {
        this.transmitting = transmitting;
    }
    public boolean isTransmitting() {
        return transmitting;
    }
}
