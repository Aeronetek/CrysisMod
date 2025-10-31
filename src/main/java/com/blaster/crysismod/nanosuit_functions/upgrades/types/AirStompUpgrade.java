package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.Data.ClientEnergyData;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.client.render.screen.Texture;
import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanoSuitUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.AirStompC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.EnergySubtractC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.TriggerPlayerAnimationC2SPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class AirStompUpgrade extends NanoSuitUpgrade {
    public AirStompUpgrade(Component name, int price) {
        super(name, price);
        this.texture = new Texture(new ResourceLocation(CrysisMod.MODID, "textures/gui/upgrade_menu/upgrade_icons.png"), 256, 256, 0, 0, 64, 64);
    }

    @Override
    public void tickClient(Player player) {
        Nanosuit nanosuit = NanosuitUtilities.getNanosuit(player);
        if (nanosuit == null)
            return;

        /** Air Stomp Logic **/
        if (KeyBinding.AIR_STOMP.isDown() && !player.onGround() && !player.getAbilities().flying && ClientEnergyData.getEnergy() > nanosuit.getStrengthAttackDrain()) {
            int blocksTillGround = 0;
            for (int i = player.getBlockY(); i >= -64; i--) {
                BlockState state = player.level().getBlockState(new BlockPos(player.getBlockX(), i, player.getBlockZ()));
                if (!state.isAir() || i == -64) {
                    blocksTillGround = player.getBlockY() - i;
                    break;
                }
            }
            if (blocksTillGround < 4)
                return;
            /** if the player is high enough in the sky, pressing AIR_STOMP key, and has enough energy... initiate air stomp **/
            KeyBinding.AIR_STOMP.setDown(false);
            PlayerData.setAirStomping(player, true);
            player.setDeltaMovement(player.getDeltaMovement().x, 2 * -1, player.getDeltaMovement().z);
            Messages.sendToServer(new TriggerPlayerAnimationC2SPacket(PlayerAnimationStates.AIR_STOMP_BEGIN_ANIMATION_ID));
        } else if (player.onGround() && PlayerData.isAirStomping(player)) {
            /** if we reach the ground we hand off all damage logic to a new air stomp entity created on the server **/
            Messages.sendToServer(new AirStompC2SPacket());
            /** who needs energy anymore :) all your foes were just crushed! **/
            Messages.sendToServer(new EnergySubtractC2SPacket(nanosuit.getStrengthAttackDrain()));
            /** tell the player he's done stomping **/
            PlayerData.setAirStomping(player, false);
        }
    }

    @Override
    public Component getDescription() {
        return Component.translatable("upgrades.description.airStomp");
    }
}
