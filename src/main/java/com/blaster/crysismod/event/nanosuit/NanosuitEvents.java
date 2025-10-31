package com.blaster.crysismod.event.nanosuit;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasANanosuitArmorSet;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID)
public class NanosuitEvents {

    @SubscribeEvent
    public static void DamageHandler(LivingHurtEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            // Armor Mode
            if (event.getEntity() instanceof Player player && hasANanosuitArmorSet(player)) {
                Nanosuit suit = NanosuitUtilities.getNanosuit(player);
                if (suit == null)
                    return;
                if (suit.canHurt())
                    suit.onHurt(event);
                return;
            }
            // strength melee
            if (event.getSource().getDirectEntity() instanceof Player player && !event.getSource().is(DamageTypes.THORNS) && hasANanosuitArmorSet(player)) {
                Nanosuit suit = NanosuitUtilities.getNanosuit(player);
                if (suit == null)
                    return;
                if (suit.canMelee())
                    suit.onMelee(event);
            } else if (event.getSource().getEntity() instanceof Player player && !event.getSource().is(DamageTypes.THORNS) && hasANanosuitArmorSet(player)) {
                Nanosuit suit = NanosuitUtilities.getNanosuit(player);
                if (suit == null)
                    return;
                if (suit.canMelee())
                    suit.onMelee(event);
            }
        }
    }

    @SubscribeEvent
    public static void StrengthJumpEvent(LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof Player player) {
            if (!hasANanosuitArmorSet(player))
                return;
            Nanosuit suit = NanosuitUtilities.getNanosuit(player);
            if (suit == null)
                return;
            if (suit.canJump())
                suit.onJump();
        }

    }

    @SubscribeEvent
    public static void FallNullifier(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player && !player.level().isClientSide() && hasANanosuitArmorSet(player)) {
            Nanosuit suit = NanosuitUtilities.getNanosuit(player);
            if (suit == null)
                return;
            event.setDistance(event.getDistance() / suit.getJumpHeight());
        }
    }

    @SubscribeEvent
    public static void Cloak(LivingChangeTargetEvent event) {
        /** if a nanosuit wearing player comes into the target event then I have some questions for it
         * the "event.getEntity() instanceof Mob mob" requirement will always be met. in this event I ask it to convert the "Entity" type into a "Mob" **/
        if (event.getNewTarget() instanceof Player player && event.getEntity() instanceof Mob mob && hasANanosuitArmorSet(player)) {
            /** enter the suitmode capability lambda so that we can check our suit mode. (only on the server though) **/
            player.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> {
                /** if we are in cloak mode then the mob shouldn't be able to find us. let's pawn it off on our cloak dummy **/
                if (suitModeCapability.getMode() == SuitMode.CLOAK_ENGAGED) {
                    Entity originalTarget = mob.getTarget();
//                    CrysisMod.LOGGER.debug("Player is being targeted in cloak mode.\n  - targeter: "+ event.getEntity() +"\n  - old target: " + originalTarget + "\n  - newTarget: " + event.getNewTarget() + "\n  - targetType: " + event.getTargetType());
                    if (originalTarget == null || mob instanceof Creeper) {
                        event.setCanceled(true);
                    } if (originalTarget == player) {
                        CloakDummy playersDummy = PlayerData.getCloakDummy(player);
                        if (playersDummy != null && playersDummy.isAlive()) {
                            /** if he exists just tell him to distract our mob **/
                            playersDummy.becomeTargetOf(mob);
                        } else {
                            /** otherwise we create him. (only on the server though) **/
                            Level level = player.level();
                            if (!level.isClientSide) {
                                CloakDummy dummy = new CloakDummy(ModEntityTypes.CLOAK_DUMMY.get(), player, level);
                                dummy.setOwner(player);
                                level.addFreshEntity(dummy);
                                PlayerData.setCloakDummy(player, dummy);
                            }
                        }
                    }
                }
            });
        }
    }

    @SubscribeEvent
    public static void PlayerTick(TickEvent.PlayerTickEvent event) {
        /** Some things Should Only be done on the Server **/
        Player player = event.player;
        if (player == null)
            return;

        if (event.side == LogicalSide.SERVER && event.phase == TickEvent.Phase.END) {
            Entity carriedEntity = ICrysisModPlayer.get(player).getCarriedEntity();

            if (carriedEntity != null)
                carriedEntity.setPos(player.getPosition(1));

            Nanosuit suit = NanosuitUtilities.getNanosuit(player);
            if (suit != null)
                suit.tickServer();
            /** Some Things can only be done on the client and those will be done in ClientNanosuitEvents.tickPlayer() **/
        }
    }

    @SubscribeEvent
    public static void onEquip(LivingEquipmentChangeEvent event) {
        if (!event.getSlot().isArmor())
            return;

        /** weirdly enough this can happen **/
        if (event.getTo().getItem() == event.getFrom().getItem())
            return;

        if (event.getFrom().getItem() instanceof NanosuitItem item) {
            item.onUnEquipServer(event.getEntity(), event.getFrom(), event.getTo(), event.getSlot());
        }
        if (event.getTo().getItem() instanceof NanosuitItem item) {
            item.onEquipServer(event.getEntity(), event.getFrom(), event.getTo(), event.getSlot());
        }
    }


}
