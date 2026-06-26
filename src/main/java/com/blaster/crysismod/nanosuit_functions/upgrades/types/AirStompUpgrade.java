package com.blaster.crysismod.nanosuit_functions.upgrades.types;

import com.blaster.crysismod.client.animations.PlayerAnimationStates;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitCallbacks;
import com.blaster.crysismod.nanosuit_functions.upgrades.NanosuitUpgrade;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.AirStompC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.TriggerPlayerAnimationC2SPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class AirStompUpgrade extends NanosuitUpgrade {
    public AirStompUpgrade(Component name, int price) {
        super(name, price, NanosuitUpgrade.ICON_SPRITES.createSubImage(0, 0, 64, 64));
    }

    @Override
    public NanosuitCallbacks.TickCallback tickClient() {
        return (@NotNull Nanosuit nanosuit) -> {
            @NotNull Player player = nanosuit.getPlayer();
            /** Air Stomp Logic **/
            if (!player.onGround()) {
                if (KeyBinding.AIR_STOMP.isDown() && nanosuit.getParachute() == null && !player.getAbilities().flying && nanosuit.getEnergy() > nanosuit.getStrengthAttackDrain()) {
                    if (!AirStompUpgrade.IsHighEnough(player))
                        return;
                    KeyBinding.AIR_STOMP.setDown(false);
                    nanosuit.setAirStomping(true);
                    player.setDeltaMovement(player.getDeltaMovement().x, 2 * -1, player.getDeltaMovement().z);
                    Messages.sendToServer(new TriggerPlayerAnimationC2SPacket(PlayerAnimationStates.AIR_STOMP_BEGIN_ANIMATION_ID));
                }
            } else /*player.onGround()*/ if (nanosuit.isAirStomping()) {
                /** if we reach the ground we hand off all damage logic to a new air stomp entity created on the server **/
                Messages.sendToServer(new AirStompC2SPacket());
                /** who needs energy anymore :) all your foes were just crushed! **/
                AirStompUpgrade.ConsumeEnergy(nanosuit);
                /** tell the nanosuit he's done stomping **/
                nanosuit.setAirStomping(false);
            }
        };
    }

    public static boolean IsHighEnough(Player player) {
        int blocksTillGround = 0;
        Level level = player.level();
        for (int i = player.getBlockY(); i >= -64; i--) {
            BlockState state = level.getBlockState(new BlockPos(player.getBlockX(), i, player.getBlockZ()));
            if (!state.isAir() || i == -64) {
                blocksTillGround = player.getBlockY() - i;
                break;
            }
        }
        return blocksTillGround >= 4;
    }

    public static void ConsumeEnergy(@NotNull Nanosuit nanosuit) {
        nanosuit.setEnergy(nanosuit.getEnergy() - nanosuit.getStrengthAttackDrain() * 3);
    }

    @Override
    public Component getDescription() {
        return Component.translatable("upgrades.description.airStomp");
    }
}
