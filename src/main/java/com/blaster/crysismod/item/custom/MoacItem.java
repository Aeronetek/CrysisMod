package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.networking.interfaces.ShootPacket;
import com.blaster.crysismod.networking.packet.C2S.MoacShootC2SPacket;
import com.blaster.crysismod.particle.ModParticles;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MoacItem extends RapidFireGunItem {
	
	public static final String HEAT_NBT_FLAG = "Heat";
	
    public int heat, coolDownTicker;
    public boolean overHeated;
    public MoacItem(GunProperties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull Level level, @NotNull Entity entity, int integer, boolean aBoolean) {
        int heat = 0;
        CompoundTag nbt = stack.getOrCreateTag();
        if (!nbt.contains(HEAT_NBT_FLAG))
            nbt.putInt(HEAT_NBT_FLAG, heat);
        heat = nbt.getInt(HEAT_NBT_FLAG);
        if (coolDownTicker > 0)
            coolDownTicker--;
        if (heat >= getClipSize())
            overHeated = true;
        if (coolDownTicker == 0 && heat > 0){
            heat--;
            coolDownTicker = 5;
            nbt.putInt(HEAT_NBT_FLAG, heat);
        }
        if (overHeated && heat <= 0){
            overHeated = false;
        }
        super.inventoryTick(stack, level, entity, integer, aBoolean);
    }
    @Override
    public boolean isBarVisible(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        return nbt.contains(HEAT_NBT_FLAG) && nbt.getInt(HEAT_NBT_FLAG) < getClipSize();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        return Math.round((nbt.contains(HEAT_NBT_FLAG) ? (float) nbt.getInt(HEAT_NBT_FLAG) * 13.0F / (float) this.getClipSize() : (float) getClipSize() * 13.0F / (float) this.getClipSize()));
    }
    @Override
    public int getBarColor(@NotNull ItemStack pStack) {
        CompoundTag nbt = pStack.getOrCreateTag();
        float f = Math.max(0.0F, getClipSize() - (nbt.contains(HEAT_NBT_FLAG) ? (float) nbt.getInt(HEAT_NBT_FLAG) : 1) / getClipSize());
        if (overHeated)
            return Mth.hsvToRgb(3.0F, 1.0F, 1.0F);
        return Mth.hsvToRgb(f / 3.0F, 1.0F, 1.0F);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> components, @NotNull TooltipFlag flag) {
        CompoundTag nbt = stack.getOrCreateTag();
        components.add(Component.literal("Heat: "+ (nbt.contains(HEAT_NBT_FLAG) ? nbt.getInt(HEAT_NBT_FLAG) : "???")).withStyle(ChatFormatting.GRAY));
    }
    @Override
    public ParticleOptions fireParticle() {
        return ModParticles.GAUSS_GUN_FIRE.get();
    }

    @Override
    public ShootPacket getShootC2SPacket() {
    	return new MoacShootC2SPacket();
    }
    
    @Override
    public Item getAmmoType() {
        return null;
    }

    @Override
    public boolean canShoot(Player player) {
        return !overHeated || player.isCreative();
    }

    @Override
    public boolean isInfinite() {
        return true;
    }
}
