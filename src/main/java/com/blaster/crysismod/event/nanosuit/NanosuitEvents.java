package com.blaster.crysismod.event.nanosuit;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.Nanosuit;
import com.blaster.crysismod.nanosuit_functions.NanosuitUtilities;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.HasANanosuitArmorSet;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID)
public class NanosuitEvents {

    @SubscribeEvent
    public static void MiningHandler(PlayerEvent.BreakSpeed event) {
        ICrysisModPlayer player = ICrysisModPlayer.Cast(event.getEntity());
        if (player.hasNanosuit()) {
            Nanosuit nanosuit = player.getNanosuit();
            if (nanosuit.isSpeed()) {
                event.setNewSpeed(event.getNewSpeed() * nanosuit.getMineSpeed());
            }
        }
    }

    @SubscribeEvent
    public static void DamageHandler(LivingHurtEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            // strength melee
            if (event.getSource().getDirectEntity() instanceof Player player && !event.getSource().is(DamageTypes.THORNS)) {
                Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
                if (suit == null)
                    return;
                suit.onMeleeServer(event);
            } else if (event.getSource().getEntity() instanceof Player player && !event.getSource().is(DamageTypes.THORNS)) {
                Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
                if (suit == null)
                    return;
                suit.onMeleeServer(event);
            }
        }
    }

    @SubscribeEvent
    public static void StrengthJumpEvent(LivingEvent.LivingJumpEvent event) {
        if (event.getEntity() instanceof Player player) {
            Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
            if (suit == null)
                return;
            suit.onJump();
        }
    }

    @SubscribeEvent
    public static void FallNullifier(LivingFallEvent event) {
        if (event.getEntity() instanceof Player player && !player.level().isClientSide() && HasANanosuitArmorSet(player)) {
            Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
            if (suit == null)
                return;
            event.setDistance(event.getDistance() / suit.getJumpHeight());
        }
    }

    @SubscribeEvent
    public static void Cloak(LivingChangeTargetEvent event) {
        /** if a nanosuit wearing player comes into the target event then I have some questions for it
         * the "event.getEntity() instanceof Mob mob" requirement will always be met. in this event I ask it to convert the "Entity" type into a "Mob" **/
        if (event.getNewTarget() instanceof Player player && event.getEntity() instanceof Mob mob) {
            ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
            if (!modPlayer.hasNanosuit())
                return;

            Nanosuit nanosuit = modPlayer.getNanosuit();

            /** enter the suitmode capability lambda so that we can check our suit mode. (only on the server though) **/
            /** if we are in cloak mode then the mob shouldn't be able to find us. let's pawn it off on our cloak dummy **/
            if (nanosuit.getSuitMode() != SuitMode.CLOAK_ENGAGED)
                return;

            LivingEntity originalTarget = event.getOriginalTarget();
            if (originalTarget == null || mob instanceof Creeper) {
                event.setCanceled(true);
                return;
            }

            if (originalTarget == player) {
                CloakDummy dummy = nanosuit.getServerCloakDummy();

                if (dummy == null || !dummy.isAlive()) {
                    Level level = player.level();
                    /*if (!level.isClientSide)*/ {
                        dummy = new CloakDummy(ModEntityTypes.CLOAK_DUMMY.get(), player, level);
                        dummy.setOwner(player);
                        level.addFreshEntity(dummy);
                        nanosuit.setServerCloakDummy(dummy);
                    }
                }

                dummy.becomeTargetOf(mob);
            } else {
                /*
                    We have verified the following:
                        - Player is cloaked
                        - The Mob's old target is not the player
                        - The Mob's old target is not null
                 */
                event.setNewTarget(originalTarget);
            }
        }
    }

    @SubscribeEvent
    public static void PlayerTick(TickEvent.PlayerTickEvent event) {
        /** Some things Should Only be done on the Server **/
        Player player = event.player;
        if (player == null)
            return;

        if (event.side == LogicalSide.SERVER && event.phase == TickEvent.Phase.END) {
            Entity carriedEntity = ICrysisModPlayer.Cast(player).getCarriedEntity();

            if (carriedEntity != null)
                carriedEntity.setPos(player.getPosition(1));

            Nanosuit suit = NanosuitUtilities.GetNanosuit(player);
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
