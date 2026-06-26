package com.blaster.crysismod.nanosuit_functions.upgrades;


import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.nanosuit_functions.NanosuitCallbacks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public abstract class NanosuitUpgrade {

    public static final Texture ICON_SPRITES = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256);

    private final int price;
    protected final Component name;
    protected final Texture texture;

    public NanosuitUpgrade(Component name, int price, Texture texture) {
        this.name = name;
        this.price = price;
        this.texture = texture;
    }
    public NanosuitUpgrade(Component name, int price) {
        this(name, price, ICON_SPRITES.createSubImage(128, 64, 64, 64));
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

    public NanosuitCallbacks.HurtCallback onHurtServer() {
        return null;
    }

    public NanosuitCallbacks.TickCallback tickServer() {
        return null;
    }

    public NanosuitCallbacks.TickCallback tickClient() {
        return null;
    }

    public float getStrengthDamage() {
        return 1.0f;
    }

    public float getJumpHeight() {
        return 1.0f;
    }

    public float getMovementSpeed() {
        return 1.0f;
    }
    public float getSwimSpeed() {
        return 1.0f;
    }
    public float getAttackSpeed() {
        return 1.0f;
    }
    public float getMineSpeed() {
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

    // returns how much percent this multiplier will increase an amount by
    // for instance: health * 2 increases health by 100% so this method will return 100.
    protected int getPercentFromMultiplier(float multiplier){
        int percent;
        if (multiplier >= 1) {
        	percent = (int)((multiplier - 1) * 100);
        } else {
        	percent = (int)((1.f - multiplier) * 100);
        }
        return percent;
    }

    public Texture getTexture() {
        return texture;
    }
}
