package com.blaster.crysismod.item.custom;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.projectile.AbstractModProjectile;
import com.blaster.crysismod.entity.projectile.Bullet;
import com.blaster.crysismod.item.GunProperties;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.networking.interfaces.ShootPacket;
import com.blaster.crysismod.networking.packet.C2S.ShootC2SPacket;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;


public class GunItem extends Item {

	public static final String AMMO_NBT_FLAG = "Ammo";
	
    protected Random random = new Random();
    public GunProperties properties;
    public boolean critShot = false, isRapidFire = false, isBurstFire = false, renderOverlay = false;

    public GunItem(GunProperties properties) {
        super(properties);
        this.properties = properties;
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return false;
    }

    @Override
    public void inventoryTick(@NotNull ItemStack pStack, @NotNull Level pLevel, @NotNull Entity pEntity, int pSlotId, boolean pIsSelected) {
        super.inventoryTick(pStack, pLevel, pEntity, pSlotId, pIsSelected);
        if (pLevel.isClientSide()) {
            float cooldown = GunCooldowns.getCooldown(pSlotId);
            if (cooldown > 0) {
                GunCooldowns.setCooldowns(pSlotId, (float) (cooldown - CrysisMod.getDelta()));
            }
        }
    }

    public void shoot(LivingEntity entity, Level level){
        if (!level.isClientSide) {
            AbstractModProjectile bullet = createAmmo(level, entity);
            bullet = getProjectileType(bullet);
            bullet.shootFromRotation(entity, entity.getXRot(), entity.getYRot(), 0.0F, properties.getProjectileSpeed() * 3.0F, 1.0F);
            bullet.setBaseDamage(properties.getGunDamage());
            bullet.setFallTimer(properties.getFallTime());
            if (critShot) {
                bullet.setCritAmmo(true);
                setCritShot(false);
                bullet.setCritDamage(properties.getCritDamage());
            }
            level.addFreshEntity(bullet);
        }
    }

    public ParticleOptions fireParticle(){
        return null;
    }
    public Item getAmmoType() {
        return ModItems.BULLET.get();
    }
    public boolean isInfinite(){
        return false;
    }
    public AbstractModProjectile getProjectileType(AbstractModProjectile ammo) {
        return ammo;
    }
    public AbstractModProjectile createAmmo(Level level, LivingEntity livingEntity) {
        return new Bullet(ModEntityTypes.BULLET.get(), level, livingEntity);
    }
    public void setCritShot(boolean critShot) {
        this.critShot = critShot;
    }
    public float getArmPositionRightLeft() {
        return (float) properties.getScopingTranslation().x;
    }
    public float getArmPositionUpDown() {
        return (float) properties.getScopingTranslation().y;
    }
    public float getArmPositionFrontBack() {
        return (float) properties.getScopingTranslation().z;
    }

    public void setOnCooldown(int slotID) {
        float cooldown = GunCooldowns.getCooldown(slotID);
        GunCooldowns.setCooldowns(slotID, cooldown + this.getMaxCooldown());
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> components, @NotNull TooltipFlag flag) {
        CompoundTag nbt = stack.getOrCreateTag();
        components.add(Component.literal("Ammo: "+ (nbt.contains(AMMO_NBT_FLAG) ? nbt.getInt(AMMO_NBT_FLAG) : "???")).withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, level, components, flag);
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        return nbt.contains(AMMO_NBT_FLAG) && nbt.getInt(AMMO_NBT_FLAG) < properties.getClipSize();
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        CompoundTag nbt = stack.getOrCreateTag();
        return Math.round((nbt.contains(AMMO_NBT_FLAG) ? (float) nbt.getInt(AMMO_NBT_FLAG) * 13.0F / (float) properties.getClipSize() : (float) properties.getClipSize() * 13.0F / (float) properties.getClipSize()));
    }

    @Override
    public int getBarColor(@NotNull ItemStack pStack) {
        float stackMaxAmmo = properties.getClipSize();
        float f = Math.max(0.0F, ((float) getAmmoAmount(pStack)) / stackMaxAmmo);
        return Mth.hsvToRgb(f / 3.0F, 1.0F, 1.0F);
    }

    public boolean canShoot(Player player) {
        ItemStack stack = player.getMainHandItem();
        return (stack.hasTag() && stack.getTag().contains(AMMO_NBT_FLAG) && stack.getTag().getInt(AMMO_NBT_FLAG) > 0) || isInfinite() || player.isCreative();
    }

    public int getAmmoAmount(ItemStack pStack){
        CompoundTag tag = pStack.getTag();
        return tag.contains(AMMO_NBT_FLAG) ? tag.getInt(AMMO_NBT_FLAG) : 0;
    }
    public boolean hasAmmo(ItemStack pStack) {
        return getAmmoAmount(pStack) != 0;
    }

    public GunProperties getProperties(){
        return properties;
    }
    public boolean isReadyToShoot(Player player, ItemStack stack) {
        float cooldown = GunCooldowns.getCooldown(player.getInventory().selected);
        return cooldown <= 0;
    }
    public boolean isPistol(){
        return properties.getGunType() == GunProperties.GunType.PISTOL;
    }
    public boolean isRifle(){
        return properties.getGunType() == GunProperties.GunType.RIFLE;
    }
    public boolean isMachineGun(){
        return properties.getGunType() == GunProperties.GunType.MACHINE_GUN;
    }
    public boolean isMissileLauncher(){
        return properties.getGunType() == GunProperties.GunType.MISSILE_LAUNCHER;
    }
    public boolean isSniper(){
        return properties.getGunType() == GunProperties.GunType.SNIPER;
    }
    public ShootPacket getShootC2SPacket(){
        return new ShootC2SPacket();
    }
    public float getGunDamage() {
        return properties.getGunDamage();
    }
    public float getCritDamage() {
        return properties.getCritDamage();
    }
    public float getProjectileSpeed() {
        return properties.getProjectileSpeed();
    }
    public Vec3 getScopedUpPosition() {
        return properties.getScopingTranslation();
    }
    public float getMaxCooldown() {
        return properties.getCooldown();
    }
    public int getFallTime() {
        return properties.getFallTime();
    }
    public int getClipSize() {
        return properties.getClipSize();
    }
    public SoundEvent getFireSound() {
        return properties.getFireSound();
    }
    public GunProperties.GunType getGunType() {
        return properties.getGunType();
    }
    public float getRecoil() {
        return properties.getRecoil();
    }

    public static class GunCooldowns {

        private static final Map<Integer, Float> cooldowns = new HashMap<>();

        public static float getCooldown(int slotID) {
            Float cooldown = cooldowns.get(slotID);
            if (cooldown == null)
                return 0;
            return cooldown;
        }

        public static void setCooldowns(int slotID, float seconds) {
            cooldowns.put(slotID, seconds);
        }

    }

}

