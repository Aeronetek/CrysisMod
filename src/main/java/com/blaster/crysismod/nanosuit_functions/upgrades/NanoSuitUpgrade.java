package com.blaster.crysismod.nanosuit_functions.upgrades;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.item.custom.NanosuitItem;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

public abstract class NanoSuitUpgrade {

    protected final Component name;
    private final int price;
    protected Texture texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 128, 64, 64, 64);

    public NanoSuitUpgrade(Component name, int price) {
        this.name = name;
        this.price = price;
    }

    public Component getName() {
        return name;
    }

    public Component getDescription() {
        return Component.literal("");
    }

    public int getPrice() {
        return price;
    }

    public void onEnable(ItemStack stack) {

    }

    public void onDisable(ItemStack stack) {

    }

    public void onHurt(Player player, LivingHurtEvent event) {

    }

    public float getDamageReduction() {
    	return 0.0f;
    }

    public float getStrengthDamage() {
        return 1.0f;
    }

    public float getJumpHeight() {
        return 1.0f;
    }

    public float getSpeed() {
        return 1.0f;
    }

    public float getDamageToEnergyMultiplier() {
        return 1.0f;
    }

    public float getJumpEnergyDrain() {
        return 1.0f;
    }

    public float getStrengthAttackDrain() {
        return 1.0f;
    }

    public float getSpeedDrain() {
        return 1.0f;
    }

    public float getCloakDrain() {
        return 1.0f;
    }

    public float getArmorDrain() {
        return 1.0f;
    }

    public void tickServer(Player player) {
    }

    public void tickClient(Player player) {
    }
    // returns how much percent this multiplier will increase an amount by
    // for instance: health * 2 increases health by 100% so this method will return 100.
    protected int getPercentFromMultiplier(float multiplier){
        int percent;
        if (multiplier >= 1) {
        	percent = (int)((multiplier - 1) * 100);
        } else {
        	percent = (int)((multiplier) * 100);
        }
        return percent;
    }

    public Texture getTexture() {
        return texture;
    }
}
