package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.Flashbang;
import com.blaster.crysismod.sound.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FlashbangItem extends FragGrenadeItem{

    public FlashbangItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> throwGrenade(Level level, Player player, ItemStack stack) {
        if (!player.getCooldowns().isOnCooldown(this)) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.FRAG_OUT.get(), SoundSource.NEUTRAL, 4.0F, (1.0F + (level.random.nextFloat() - level.random.nextFloat()) * 0.2F) * 0.7F);
            if (!level.isClientSide) {
                Flashbang flashbang = new Flashbang(ModEntityTypes.FLASHBANG.get(), player, level, 3.5f);
                flashbang.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1F, 1.0F);
                level.addFreshEntity(flashbang);
            }
            player.awardStat(Stats.ITEM_USED.get(this));
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            player.getCooldowns().addCooldown(this, 5);
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        return InteractionResultHolder.pass(stack);
    }


}
