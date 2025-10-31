package com.blaster.crysismod.client.hud;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.ModColors;
import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.client.render.screen.Graphics2D;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.event.GunEvents;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitHudElement;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import static com.blaster.crysismod.client.Data.PlayerData.getMode;


public class NanosuitOneHud {

    private static final Texture NANOSUIT_ONE_HUD_TEXTURE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_1/nanosuit_1_hud.png"), 256, 288);
    private static final Texture VISOR_RESOURCE = new Texture(new ResourceLocation(CrysisMod.MODID,
            "textures/hud/nanosuit_1/nanosuit_1_visor.png"), 208, 208);

    private static final Texture ENERGY_HOLDER_TEXTURE = NANOSUIT_ONE_HUD_TEXTURE.createSubImage(0, 0, 256, 128);
    private static final Texture ENERGY_ICON = NANOSUIT_ONE_HUD_TEXTURE.createSubImage(48, 224, 16, 16);

    private static boolean HasHelmet(Player player) {
        return NanosuitUtilities.hasANanosuitHelmet(player);
    }

    public static final NanosuitHudElement NIGHT_VISION_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.NIGHT_VISION && HasHelmet(player) && Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON) {
            Graphics2D.fillRect(graphics, 0, 0, width, height, ModColors.NightVision);
        }
    });

    public static final NanosuitHudElement VISOR_HUD = ((gui, graphics, partialTick, width, height, player) -> {
        if (ClientNanoSuitEvents.VISOR && HasHelmet(player) && Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON) {
            Graphics2D.draw(graphics.pose(), VISOR_RESOURCE, 0, 0, width, height);
        }
    });
    public static final NanosuitHudElement ENERGY_HOLDER = ((gui, graphics, partialTick, width, height, player) -> {
        if (HasHelmet(player)) {
            int holderX = (int) (width - (width * 0.3));
            int holderY = (int) (height - (height * 0.2));
            int holderWidth = width / 5;
            int holderHeight = height / 6;

            int barX = (int) (holderX + holderWidth * (8.0f / 256.0f));

            EnergyBar: {
                int x = barX;
                int y = (int) (holderY + holderHeight * (42.0f / 128.0f));
                float energyPercent = ClientEnergyData.getEnergy() / 100;
                int textureWidth = (int) (123 * energyPercent);
                int textureHeight = 17;
                int u = 123 - textureWidth;
                int v = 128;
                int barWidth = (int) ((holderWidth / 2) * energyPercent);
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
                int barWidth = (int) ((holderWidth / 2) * healthPercent);
                int barHeight = holderHeight / 8;
                x += (holderWidth / 2) - barWidth;

                Graphics2D.draw(graphics.pose(), NANOSUIT_ONE_HUD_TEXTURE.createSubImage(u, v, textureWidth, textureHeight), x, y, barWidth, barHeight);
            }
            Holder: {
                Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
                if (nanosuit == null)
                    return;

                Graphics2D.draw(graphics.pose(), ENERGY_HOLDER_TEXTURE, holderX, holderY, holderWidth, holderHeight, nanosuit.getThemeColor());
                Icon: {
                    int energyIconX = (int) (holderX + holderWidth * (0.4375f));
                    int energyIconY = (int) (holderY + holderHeight * (0.3359375f));
                    int energyIconWidth = holderWidth / 16;
                    int energyIconHeight = holderHeight / 8;

                    Graphics2D.draw(graphics.pose(), ENERGY_ICON, energyIconX, energyIconY, energyIconWidth, energyIconHeight);
                }
            }
            Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
            if (nanosuit == null)
                return;

            SuitModeIcon: {
                int x = (int) (holderX + holderWidth * (207.0f/256.0f));
                int y = (int) (holderY + holderHeight * (77.0f/128.0f));
                int iconWidth = holderWidth/8;
                int iconHeight = holderHeight/4;

                Graphics2D.draw(graphics.pose(), getMode(player).getTexture(), x, y, iconWidth, iconHeight, nanosuit.getThemeColor());
            }

            GunSymbols: {
                int x = (int) (holderX + holderWidth * (176.0f/256.0f));
                int y = (int) (holderY + holderHeight * (2.0f/128.0f));
                int textureWidth = 32;
                int textureHeight = 16;
                int u = 192;
                int v = 128;
                int iconWidth = holderWidth/8;
                int iconHeight = holderHeight/8;


                if (GunEvents.HasRapidFireItem(player))
                    v+=textureHeight*2;
                else if (GunEvents.HasBurstFireItem(player))
                    v+=textureHeight;
                else if (GunEvents.HasLowSpreadShotgunItem(player))
                    v+=textureHeight*4;
                else if (GunEvents.HasHighSpreadShotgunItem(player))
                    v+=textureHeight*3;

                Graphics2D.draw(graphics.pose(), NANOSUIT_ONE_HUD_TEXTURE.createSubImage( u, v, textureWidth, textureHeight), x, y, iconWidth, iconHeight, nanosuit.getThemeColor());
            }
        }
    });

}
