package com.blaster.crysismod.mixin.client;

import com.blaster.crysismod.event.ClientEvents;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasANanosuitHelmet;

@Mixin(LightTexture.class)
public class LightTextureMixin {
    @ModifyVariable(method = "updateLightTexture", name = "f5", at = @At("STORE"))
    public float updateLightTexture(float f5) {
        Player player = Minecraft.getInstance().player;
        if (player != null)
            if (ClientNanoSuitEvents.NIGHT_VISION && hasANanosuitHelmet(player))
                return 1.0f;
        return f5;
    }
}
