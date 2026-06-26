package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.config.CrysisModClientConfigs;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

public class NanosuitOneHud {

    private static final Texture NANOSUIT_ONE_HUD_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_1/nanosuit_1_hud.png"), 256, 288);
    private static final Texture VISOR_RESOURCE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_1/nanosuit_1_visor.png"), 208, 208);

    private static final Texture ENERGY_HOLDER_TEXTURE = NANOSUIT_ONE_HUD_TEXTURE.createSubImage(0, 0, 256, 128);
    private static final Texture ENERGY_ICON = NANOSUIT_ONE_HUD_TEXTURE.createSubImage(48, 224, 16, 16);

    private static boolean HasHelmet(Player player) {
        return NanosuitUtilities.HasANanosuitHelmet(player);
    }

    public static final NanosuitHudElement NIGHT_VISION_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.NIGHT_VISION && HasHelmet(player) && Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON) {
            Graphics2D.fillRect(graphics, 0, 0, width, height, ModColors.NIGHT_VISION);
        }
    });

    public static final NanosuitHudElement VISOR_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.VISOR && HasHelmet(player) && Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON) {
            Graphics2D.draw(graphics.pose(), VISOR_RESOURCE, 0, 0, width, height);
        }
    });
    public static final NanosuitHudElement ENERGY_HOLDER = ((gui, graphics, partialTick, width, height, player) -> {
        if (HasHelmet(player)) {
            int holderWidth = (int) (width * (CrysisModClientConfigs.GetNanosuitEnergyWidthPercentCache()));
            int holderHeight = holderWidth / 2;

            int holderX = (int) (width - holderWidth - (width * CrysisModClientConfigs.GetNanosuitEnergyXPercentCache()));
            int holderY = (int) (height - holderHeight - (height * CrysisModClientConfigs.GetNanosuitEnergyYPercentCache()));

            int barX = (int) (holderX + holderWidth * (8.0f / 256.0f));

            if (!NanosuitUtilities.HasANanosuitHelmet(player))
                return;

            NanosuitItem item = NanosuitUtilities.ForceGetNanosuitHelmet(player);

            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);

            EnergyBar: if (modPlayer.hasNanosuit()) {
                Nanosuit nanosuit = modPlayer.getNanosuit();
                int x = barX;
                int y = (int) (holderY + holderHeight * (42.0f / 128.0f));
                float energyPercent = nanosuit.getEnergy() / 100;
                int textureWidth = (int) (123 * energyPercent);
                int textureHeight = 17;
                int u = 123 - textureWidth;
                int v = 128;
                int barWidth = (int) ((holderWidth / 2.f) * energyPercent);
                int barHeight = holderHeight / 8;
                x += (holderWidth / 2) - barWidth;

                Graphics2D.draw(graphics.pose(), NANOSUIT_ONE_HUD_TEXTURE.createSubImage(u, v, textureWidth, textureHeight), x, y, barWidth, barHeight);

                if (energyPercent > 0.2f) {
                    v += 32;
                } else {
                    v += 64;
                }

                Graphics2D.draw(graphics.pose(), NANOSUIT_ONE_HUD_TEXTURE.createSubImage(u, v, textureWidth, textureHeight), x, y, barWidth, barHeight);
            }
            HealthBar: {
                int x = barX;
                int y = (int) (holderY + holderHeight * (70.0f / 128.0f));
                float healthPercent = player.getHealth() / player.getMaxHealth();
                int textureWidth = (int) (123 * healthPercent);
                int textureHeight = 17;
                int u = 255 - textureWidth;
                int v = healthPercent < 0.2f ? 256 : 224;
                int barWidth = (int) ((holderWidth / 2.f) * healthPercent);
                int barHeight = holderHeight / 8;
                x += (holderWidth / 2) - barWidth;

                Graphics2D.draw(graphics.pose(), NANOSUIT_ONE_HUD_TEXTURE.createSubImage(u, v, textureWidth, textureHeight), x, y, barWidth, barHeight);
            }
            Holder: {
                Graphics2D.draw(graphics.pose(), ENERGY_HOLDER_TEXTURE, holderX, holderY, holderWidth, holderHeight, item.getProperties().getThemeColor());
                Icon: {
                    int energyIconX = (int) (holderX + holderWidth * (0.4375f));
                    int energyIconY = (int) (holderY + holderHeight * (0.3359375f));
                    int energyIconWidth = holderWidth / 16;
                    int energyIconHeight = holderHeight / 8;

                    Graphics2D.draw(graphics.pose(), ENERGY_ICON, energyIconX, energyIconY, energyIconWidth, energyIconHeight);
                }
            }

            SuitModeIcon: {
                int x = (int) (holderX + holderWidth * (207.0f/256.0f));
                int y = (int) (holderY + holderHeight * (77.0f/128.0f));
                int iconWidth = holderWidth/8;
                int iconHeight = holderHeight/4;

                Nanosuit nanosuit = NanosuitUtilities.GetNanosuit(player);

                Texture icon = nanosuit == null ? SuitMode.MAXIMUM_ARMOR.getTexture() : nanosuit.getSuitMode().getTexture();

                Graphics2D.draw(graphics.pose(), icon, x, y, iconWidth, iconHeight, item.getProperties().getThemeColor());
            }
        }
    });

}
