package com.blaster.crysismod.event;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.block.entity.ModBlockEntities;
import com.blaster.crysismod.client.Data.PlayerData;
import com.blaster.crysismod.client.hud.*;
import com.blaster.crysismod.client.model.*;
import com.blaster.crysismod.client.model.item.*;
import com.blaster.crysismod.client.render.block.RenderObjectsOnOneRowContainer;
import com.blaster.crysismod.client.render.entity.dummy.AirStompEntityRenderer;
import com.blaster.crysismod.client.render.entity.dummy.AwesomeExplosionDummyRenderer;
import com.blaster.crysismod.client.render.entity.dummy.CloakDummyRenderer;
import com.blaster.crysismod.client.render.entity.explosive.ExplosiveBarrelRenderer;
import com.blaster.crysismod.client.render.entity.living.JungleFrogRenderer;
import com.blaster.crysismod.client.render.entity.living.NanoSoldierRenderer;
import com.blaster.crysismod.client.render.entity.living.SoldierRenderer;
import com.blaster.crysismod.client.render.entity.projectile.*;
import com.blaster.crysismod.client.render.entity.vehicle.ParachuteRenderer;
import com.blaster.crysismod.entity.ModEntityTypes;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.event.nanosuit.ClientNanoSuitEvents;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.custom.NanosuitItem;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.ClientNanosuitScanner;
import com.blaster.crysismod.nanosuit_functions.ClientWallClimbController;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.*;
import com.blaster.crysismod.particle.ModParticles;
import com.blaster.crysismod.particle.types.*;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.awt.*;
import java.util.List;

public class ClientEvents {
    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT)
    public static class ClientForgeEvents {

        @SuppressWarnings("deprecation")
		@SubscribeEvent
        public static void onKeyInput(InputEvent.Key event) {
        	Minecraft instance = Minecraft.getInstance();
            Player player = instance.player;

            if (player == null)
                return;

        	if (KeyBinding.PRONE.consumeClick() && instance.player != null)
                Messages.sendToServer(new ProneC2SPacket(!PlayerData.isProne(instance.player)));

			if (KeyBinding.VISOR.consumeClick()) {
                if (ClientNanoSuitEvents.VISOR)
                    ClientNanosuitScanner.ScanningEntities.clear();
                ClientNanoSuitEvents.VISOR = !ClientNanoSuitEvents.VISOR;
            }

			if (KeyBinding.NIGHT_VISION.consumeClick())
                ClientNanoSuitEvents.NIGHT_VISION = !ClientNanoSuitEvents.NIGHT_VISION;

			if (KeyBinding.GRENADE.consumeClick()) {
                Messages.sendToServer(new ThrowGrenadeC2SPacket());
                player.swing(InteractionHand.MAIN_HAND);
            }
            if (KeyBinding.UPGRADE.consumeClick())
                ClientNanoSuitEvents.openUpgradeMenu();

            if (!ICrysisModPlayer.get(player).isCarrying() && !player.onGround() && !player.getAbilities().flying) {
                if (KeyBinding.PULL_UP.isDown())
                    ClientWallClimbController.tryClimb();

                if (KeyBinding.PARACHUTE.isDown() && !ClientWallClimbController.isClimbing()) {
                    Parachute parachute = PlayerData.getParachute(player);
                    if (parachute != null && !parachute.isRemoved()) {
                        Messages.sendToServer(new CloseParachuteC2SPacket());
                    } else {
                        if (player.fallDistance >= player.getMaxFallDistance() && !player.isSpectator() && !player.isCreative()) {
                            int distanceToTheGround = 0;
                            BlockPos pos = player.getOnPos();
                            Level level = player.level();
                            for (int i = player.getBlockY(); i > -64; i--) {
                                if (level.getBlockState(pos).isSolid())
                                    break;
                                distanceToTheGround++;
                                pos = pos.below();
                            }
                            if (distanceToTheGround >= 5) {
                                Messages.sendToServer(new OpenParachuteC2SPacket());
                                KeyBinding.PARACHUTE.setDown(false);
                            }
                        }
                    }
                }
            }
        }
    }

    @Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModBusEvents {

        @SubscribeEvent
        public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
            List<Integer> colors = List.of(
                Color.DARK_GRAY.getRGB(),
                new Color(54, 67, 27).getRGB(), // Dark Green
                new Color(176, 0, 0).getRGB(), // Red
                new Color(1, 1, 208).getRGB(), // Blue
                new Color(8, 176, 196).getRGB(), // Cyan
                new Color(0, 210, 0).getRGB(), // Lime
                new Color(0, 172, 225).getRGB(), // Light Blue
                new Color(110, 18, 192).getRGB(), // Purple
                Color.MAGENTA.getRGB(),
                Color.PINK.getRGB(),
                new Color(255, 122, 0).getRGB(), // Orange
                Color.BLACK.getRGB(),
                new Color(56, 30, 7).getRGB(), // Brown
                Color.WHITE.getRGB(),
                new Color(199, 199, 0).getRGB(), // Yellow
                Color.GRAY.getRGB()
            );
            List<Block> panels = ModBlocks.METAL_PANEL_BLOCKS(); 
            List<Block> reinforcedPanels = ModBlocks.REINFORCED_METAL_PANEL_BLOCKS(); 
            List<Block> doors = ModBlocks.METAL_DOOR_BLOCKS(); 
            List<Block> shelves = ModBlocks.METAL_SHELF_BLOCKS(); 

            for (int i = 0; i < colors.size(); i++) {
                int color = colors.get(i);
                event.register((state, tintGetter, pos, tintIndex) -> color, panels.get(i));
                event.register((state, tintGetter, pos, tintIndex) -> color, reinforcedPanels.get(i));
                event.register((state, tintGetter, pos, tintIndex) -> color, doors.get(i));
                event.register((state, tintGetter, pos, tintIndex) -> color, shelves.get(i));
            }            
        }

        @SubscribeEvent
        public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
            
            List<Block> panels = ModBlocks.METAL_PANEL_BLOCKS(); 
            List<Block> reinforcedPanels = ModBlocks.REINFORCED_METAL_PANEL_BLOCKS(); 
            List<Block> doors = ModBlocks.METAL_DOOR_BLOCKS(); 
            List<Block> shelves = ModBlocks.METAL_SHELF_BLOCKS(); 

            for (int i = 0; i < panels.size(); i++) {

	            event.register((stack, tintIndex) -> {
	                BlockState blockstate = ((BlockItem) stack.getItem()).getBlock().defaultBlockState();
	                return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
	            }, panels.get(i));
	            event.register((stack, tintIndex) -> {
	                BlockState blockstate = ((BlockItem) stack.getItem()).getBlock().defaultBlockState();
	                return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
	            }, reinforcedPanels.get(i));
	            event.register((stack, tintIndex) -> {
	                BlockState blockstate = ((BlockItem) stack.getItem()).getBlock().defaultBlockState();
	                return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
	            }, doors.get(i));
	            event.register((stack, tintIndex) -> {
	            	BlockState blockstate = ((BlockItem) stack.getItem()).getBlock().defaultBlockState();
	            	return event.getBlockColors().getColor(blockstate, null, null, tintIndex);
	            }, shelves.get(i));

            }
         }

        @SubscribeEvent
        public static void onKeyRegister(RegisterKeyMappingsEvent event) {
            event.register(KeyBinding.SWITCH_ITEM_MODE);
            event.register(KeyBinding.VISOR);
            event.register(KeyBinding.UPGRADE);
            event.register(KeyBinding.PRONE);
            event.register(KeyBinding.RELOAD);
            event.register(KeyBinding.GRENADE);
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
                    NanosuitTwoHud.VISOR_HUD,
                    NanosuitTwoHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher,
                    NanosuitTwoHud.ARMOR_OVERLAY
            );
            ((NanosuitItem)ModItems.NANOSUIT_2B_HELMET.get()).registerOverlays(
                    NanosuitTwoHud.VISOR_HUD,
                    NanosuitTwoHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher,
                    NanosuitTwoHud.ARMOR_OVERLAY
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
                    NanosuitOneHud.NIGHT_VISION_HUD,
                    NanosuitOneHud.VISOR_HUD,
                    NanosuitOneHud.ENERGY_HOLDER,
                    ClientNanoSuitEvents.SuitModeSwitcher,
                    NanosuitTwoHud.ARMOR_OVERLAY
            );

            //Scopes
            event.registerBelowAll("sniper_scope_overlay", ScopeOverlay.SNIPER_SCOPE_OVERLAY);
            //Flash
            event.registerBelowAll("flash_bang_screen", FlashBangScreen.FLASH_OVERLAY);
            //Downloading
            event.registerAboveAll("download_screen", DownloadScreen.DOWNLOAD_OVERLAY);
            event.registerAboveAll("download_progress_overlay", DownloadScreen.DOWNLOAD_PROGRESS_OVERLAY);
            event.registerAboveAll("stop_download_progress_overlay", DownloadScreen.DOWNLOAD_STOP_OVERLAY);
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModEntityTypes.CARBON_IMPACT_ARROW.get(), CarbonImpactArrowRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.AIR_BURST_FRAGMENT_ARROW.get(), AirBurstFragmentArrowRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.SUPER_THERMITE_ARROW.get(), SuperThermiteArrowRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.ELECTRO_ARROW.get(), ElectroArrowRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.RECON_ARROW.get(), ReconArrowRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.BULLET.get(), BulletRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.GAUSS_BULLET.get(), GaussBulletRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.MISSILE.get(), MissileRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.FRAG_GRENADE.get(), GrenadeRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.SMOKE_GRENADE.get(), SmokeGrenadeRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.FLASHBANG.get(), FlashBangRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.TACTICAL_NUCLEAR_GRENADE.get(), TacticalNuclearGrenadeRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.C4.get(), C4Renderer::new);
            event.registerEntityRenderer(ModEntityTypes.LAND_MINE.get(), LandMineRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.EXPLOSIVE_BARREL.get(), ExplosiveBarrelRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.CLOAK_DUMMY.get(), CloakDummyRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.AIR_STOMP_ENTITY.get(), AirStompEntityRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.AWESOME_EXPLOSION_DUMMY.get(), AwesomeExplosionDummyRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.EXPLOSION_DEBRIS.get(), ExplosionDebrisRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.SOLDIER.get(), SoldierRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.NANO_SOLDIER.get(), NanoSoldierRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.PARACHUTE.get(), ParachuteRenderer::new);
            event.registerEntityRenderer(ModEntityTypes.JUNGLE_FROG.get(), JungleFrogRenderer::new);
        }

        @SubscribeEvent
        public static void registerBlockRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(ModBlockEntities.ONE_ROW_CONTAINER.get(), RenderObjectsOnOneRowContainer::new);
        }
        @SubscribeEvent
        public static void registerModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
            event.registerLayerDefinition(PredatorBowModel.LAYER_LOCATION, PredatorBowModel::createBodyLayer);
            event.registerLayerDefinition(PistolModel.LAYER_LOCATION, PistolModel::createBodyLayer);
            event.registerLayerDefinition(ScarModel.LAYER_LOCATION, ScarModel::createBodyLayer);
            event.registerLayerDefinition(Fy71Model.LAYER_LOCATION, Fy71Model::createBodyLayer);
            event.registerLayerDefinition(ShotgunModel.LAYER_LOCATION, ShotgunModel::createBodyLayer);
            event.registerLayerDefinition(NanosuitModel.LAYER_LOCATION, NanosuitModel::createBodyLayer);

            event.registerLayerDefinition(MissileModel.LAYER_LOCATION, MissileModel::createBodyLayer);
            event.registerLayerDefinition(TacticalNuclearGrenadeModel.LAYER_LOCATION, TacticalNuclearGrenadeModel::createBodyLayer);

            event.registerLayerDefinition(FragGrenadeModel.LAYER_LOCATION, FragGrenadeModel::createBodyLayer);
            event.registerLayerDefinition(SmokeGrenadeModel.LAYER_LOCATION, SmokeGrenadeModel::createBodyLayer);
            event.registerLayerDefinition(FlashBangModel.LAYER_LOCATION, FlashBangModel::createBodyLayer);

            event.registerLayerDefinition(CarbonImpactArrowModel.LAYER_LOCATION, CarbonImpactArrowModel::createBodyLayer);
            event.registerLayerDefinition(AirBurstFragmentArrowModel.LAYER_LOCATION, AirBurstFragmentArrowModel::createBodyLayer);
            event.registerLayerDefinition(GenericEffectArrowModel.LAYER_LOCATION, GenericEffectArrowModel::createBodyLayer);

            event.registerLayerDefinition(C4Model.LAYER_LOCATION, C4Model::createBodyLayer);
            event.registerLayerDefinition(LandMineModel.LAYER_LOCATION, LandMineModel::createBodyLayer);
            event.registerLayerDefinition(ExplosiveBarrelModel.LAYER_LOCATION, ExplosiveBarrelModel::createBodyLayer);
            event.registerLayerDefinition(ExplosionDebrisModel.LAYER_LOCATION, ExplosionDebrisModel::createBodyLayer);

            event.registerLayerDefinition(AirStompEntityModel.LAYER_LOCATION, AirStompEntityModel::createBodyLayer);

            event.registerLayerDefinition(SoldierModel.LAYER_LOCATION, SoldierModel::createBodyLayer);
            event.registerLayerDefinition(JungleFrogModel.LAYER_LOCATION, JungleFrogModel::createBodyLayer);

            event.registerLayerDefinition(ParachuteModel.LAYER_LOCATION, ParachuteModel::createBodyLayer);
        }

        @SubscribeEvent
        public static void registerParticleTypes(RegisterParticleProvidersEvent event) {
            event.registerSpriteSet(ModParticles.ZAP_PARTICLE.get(), ZapParticle.Provider::new);
            event.registerSpriteSet(ModParticles.GAUSS_BLAST.get(), GaussBlastParticle.Provider::new);
            event.registerSpriteSet(ModParticles.GAUSS_GUN_FIRE.get(), GaussGunFireParticle.Provider::new);
            event.registerSpriteSet(ModParticles.BLAST.get(), BlastParticle.Provider::new);
            event.registerSpriteSet(ModParticles.BLAST_EMITTER.get(), BlastParticleEmitter.Provider::new);
            event.registerSpriteSet(ModParticles.FRAGMENT.get(), FragmentParticle.Provider::new);
            event.registerSpriteSet(ModParticles.FRAGMENT_EMITTER.get(), FragmentParticleEmitter.Provider::new);
        }
    }
}
