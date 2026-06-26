package com.blaster.crysismod.event;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.hud.Hud;
import com.blaster.crysismod.client.hud.NanosuitOneHud;
import com.blaster.crysismod.client.hud.NanosuitTwoHud;
import com.blaster.crysismod.client.model.AirStompEntityModel;
import com.blaster.crysismod.client.model.JungleFrogModel;
import com.blaster.crysismod.client.model.NanosuitModel;
import com.blaster.crysismod.client.model.ParachuteModel;
import com.blaster.crysismod.client.render.entity.dummy.AirStompEntityRenderer;
import com.blaster.crysismod.client.render.entity.dummy.CloakDummyRenderer;
import com.blaster.crysismod.client.render.entity.living.JungleFrogRenderer;
import com.blaster.crysismod.client.render.entity.vehicle.ParachuteRenderer;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.keybinding.KeyBinding;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class ClientEvents {
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT)
    public static class ClientForgeEvents {

        @SubscribeEvent
        public static void zoom(ViewportEvent.ComputeFov event) {
            ClientNanoSuitEvents.VisorEvent(event);
        }

        @SubscribeEvent
        public static void onMouseScrolled(InputEvent.MouseScrollingEvent event) {
            event.setCanceled(ClientNanoSuitEvents.MouseScrolledVisor((float) event.getScrollDelta()));
        }

        @SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
        	Minecraft instance = Minecraft.getInstance();
            Player player = instance.player;

            if (player == null)
                return;

            ClientNanoSuitEvents.HandleKeyPresses(instance, player);
        }

        @SubscribeEvent
        public static void onRenderPlayer(RenderPlayerEvent.Pre event) {
            event.setCanceled(ClientNanoSuitEvents.CancelPlayerRenderOnCloak(event.getEntity(), event.getRenderer()));
        }

        @SubscribeEvent
        public static void onRenderHand(RenderHandEvent event) {
            event.setCanceled(ClientNanoSuitEvents.CancelHandRenderOnVisorOrCloakOrCarrying());
        }

        @SubscribeEvent
        public static void onMouseClick(InputEvent.InteractionKeyMappingTriggered event) {
            event.setCanceled(ClientNanoSuitEvents.OnInteractionKey(event.isAttack(), event.isUseItem(), event.isPickBlock()));
        }
    }

    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModBusEvents {

        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            event.register(KeyBinding.VISOR);
            event.register(KeyBinding.UPGRADE);
            event.register(KeyBinding.NIGHT_VISION);
            event.register(KeyBinding.SUIT_MODE_SWITCHER);
            event.register(KeyBinding.PARACHUTE);
            event.register(KeyBinding.PULL_UP);
            event.register(KeyBinding.AIR_STOMP);
        }

        @SubscribeEvent
        public static void registerOverlays(RegisterGuiOverlaysEvent event) {
            // Nanosuit Hud
            event.registerBelowAll("nanosuit_hud", Hud.NANOSUIT_HUD);

            ((NanosuitItem) ModItems.NANOSUIT_2_HELMET.get()).registerOverlays(
                    NanosuitTwoHud.ARMOR_OVERLAY,
                    NanosuitTwoHud.VISOR_HUD,
                    NanosuitTwoHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher
            );
            ((NanosuitItem)ModItems.NANOSUIT_2B_HELMET.get()).registerOverlays(
                    NanosuitTwoHud.ARMOR_OVERLAY,
                    NanosuitTwoHud.VISOR_HUD,
                    NanosuitTwoHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher
            );
            ((NanosuitItem)ModItems.NANOSUIT_1_HELMET.get()).registerOverlays(
                    NanosuitOneHud.NIGHT_VISION_HUD,
                    NanosuitOneHud.VISOR_HUD,
                    NanosuitOneHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher
            );
            ((NanosuitItem)ModItems.NANOSUIT_KPA_HELMET.get()).registerOverlays(
                    NanosuitOneHud.NIGHT_VISION_HUD,
                    NanosuitOneHud.VISOR_HUD,
                    NanosuitOneHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher
            );
            ((NanosuitItem)ModItems.NANOSUIT_REMASTERED_HELMET.get()).registerOverlays(
                    NanosuitTwoHud.ARMOR_OVERLAY,
                    NanosuitOneHud.NIGHT_VISION_HUD,
                    NanosuitOneHud.VISOR_HUD,
                    NanosuitOneHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher
            );
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModEntityTypes.CLOAK_DUMMY.get(), CloakDummyRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.AIR_STOMP_ENTITY.get(), AirStompEntityRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.PARACHUTE.get(), ParachuteRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.JUNGLE_FROG.get(), JungleFrogRenderer::new);
        }

        @SubscribeEvent
        public static void registerModels(EntityRenderersEvent.RegisterLayerDefinitions event) {

            event.registerLayerDefinition(NanosuitModel.LAYER_LOCATION, NanosuitModel::createBodyLayer);

            event.registerLayerDefinition(AirStompEntityModel.LAYER_LOCATION, AirStompEntityModel::createBodyLayer);

            event.registerLayerDefinition(JungleFrogModel.LAYER_LOCATION, JungleFrogModel::createBodyLayer);

            event.registerLayerDefinition(ParachuteModel.LAYER_LOCATION, ParachuteModel::createBodyLayer);
        }
    }
}
