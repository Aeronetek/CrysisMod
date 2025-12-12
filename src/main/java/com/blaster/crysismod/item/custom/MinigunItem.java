package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.item.GunProperties;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class MinigunItem extends RapidFireGunItem {
	
	public static final String SPINNING_NBT_FLAG = "Spinning";
	public static final String SPIN_TICKS_NBT_FLAG = "SpinTicks";
	
    public int animationTick;

    public MinigunItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, @NotNull Entity entity, int integer, boolean aBoolean) {
            CompoundTag nbt = stack.getOrCreateTag();
            boolean spinning = nbt.getBoolean(SPINNING_NBT_FLAG);
            
            if (!spinning) {
                spinTicksMinusMinus(stack);
            } else {
                spinTicksPlusPlus(stack);
            }
            if (!spinning || animationTick >= 9) {
                animationTick = 0;
            } else {
                animationTick++;
            }
            
        super.inventoryTick(stack, level, entity, integer, aBoolean);
    }

    @Override
    public boolean isReadyToShoot(Player player, ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        boolean isReadyToShoot = nbt.contains(SPIN_TICKS_NBT_FLAG) && nbt.getInt(SPIN_TICKS_NBT_FLAG) >= 20;
        return super.isReadyToShoot(player, stack) && isReadyToShoot;
    }

    public void setSpinning(boolean spinning, ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        nbt.putBoolean(SPINNING_NBT_FLAG, spinning);
    }

    public void spinTicksPlusPlus(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        nbt.putInt(SPIN_TICKS_NBT_FLAG, Math.min(nbt.getInt(SPIN_TICKS_NBT_FLAG) + 1, 20));

    }
    public void spinTicksMinusMinus(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        nbt.putInt(SPIN_TICKS_NBT_FLAG, Math.max(nbt.getInt(SPIN_TICKS_NBT_FLAG) - 1, 0));

    }



}
