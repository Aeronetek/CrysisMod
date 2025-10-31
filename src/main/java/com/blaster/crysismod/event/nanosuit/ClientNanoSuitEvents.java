package com.blaster.crysismod.event.nanosuit;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.event.custom.EntityLoadEvent;
import com.blaster.crysismod.event.custom.EntitySaveEvent;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.*;
import com.blaster.crysismod.nanosuit_functions.mode_switcher.SuitModeSwitcher;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.OpenNanosuitUpgradeMenuC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.PickUpEntityC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.ThrowEntityC2SPacket;
import com.blaster.crysismod.utilities.ModMath;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

import static com.blaster.crysismod.client.Data.PlayerData.getMode;
import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.getNanosuit;
import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.hasANanosuitArmorSet;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT)
public class ClientNanoSuitEvents {
    public static boolean VISOR;
    public static boolean NIGHT_VISION;

    public static final float MAX_CARRIED_ENTITY_WIDTH = 1.5f;
    public static final float MAX_CARRIED_ENTITY_HEIGHT = 2.5f;
    // should be null on server
    public static SuitModeSwitcher SuitModeSwitcher = DistExecutor.safeCallWhenOn(
    		Dist.CLIENT,
    		() -> { return ClientNanoSuitEvents.CreateModeSwitcher(); }
    );

    private static DistExecutor.SafeCallable<SuitModeSwitcher> CreateModeSwitcher() {
    	return new DistExecutor.SafeCallable<>() {
            private static final long serialVersionUID = 18720670983476L;
            @Override
            public SuitModeSwitcher call() {
                try {
                    return new SuitModeSwitcher();
                } catch (NullPointerException exception) {
                    CrysisMod.LOGGER.warn("Suppressing NullPointerException trying to instantiate the SuitMode Switcher :)");
                    return null;
                }
            }
        };
    }

    private static final HumanoidModel.ArmPose CARRY_POSE = HumanoidModel.ArmPose.create("CARRY_ENTITY", false,
            (model, entity, arm) -> model.rightArm.xRot = (float) Math.toRadians(-90+ (ModMath.sin(entity.tickCount)*5)));

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////TICK///////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SubscribeEvent
    public static void gameTick(TickEvent.ClientTickEvent event) {
        if (event.side == LogicalSide.CLIENT && event.phase == TickEvent.Phase.END) {
            Minecraft instance = Minecraft.getInstance();
            Player player = instance.player;

            if (player == null)
                return;

            Nanosuit nanosuit = ICrysisModPlayer.get(player).getNanosuit();

            if (nanosuit == null)
                return;

            ClientWallClimbController.tick(player);

            nanosuit.tickClient();

            SuitModeSwitcher.tickSwitcher(nanosuit.getAllowedModes());

            if (ClientNanoSuitEvents.VISOR) {
                ClientNanosuitScanner.ScanningEntities.clear();
                EntityHitResult target = ClientNanoSuitEvents.getEntityPlayerIsLookingAt();
                if (target != null)
                    ClientNanosuitScanner.ScanningEntities.add(target.getEntity());
            }
        }
    }

    private static EntityHitResult getEntityPlayerIsLookingAt(){
        Minecraft minecraft = Minecraft.getInstance();
        float pPartialTicks = minecraft.getPartialTick();
        Entity entity = minecraft.getCameraEntity();
        if (entity != null) {
            if (minecraft.level != null) {
                minecraft.crosshairPickEntity = null;
                double pickRange = Minecraft.getInstance().options.renderDistance().get() * 16;
                Vec3 eyePos = entity.getEyePosition(pPartialTicks);
                double pickRangeSquared;

                pickRange = pickRangeSquared = pickRange;

                pickRangeSquared *= pickRangeSquared;

                Vec3 viewVector = entity.getViewVector(1.0F);
                Vec3 rayToCast = eyePos.add(viewVector.x * pickRange, viewVector.y * pickRange, viewVector.z * pickRange);
                AABB aabb = entity.getBoundingBox().expandTowards(viewVector.scale(pickRange)).inflate(1.0D, 1.0D, 1.0D);

                return ProjectileUtil.getEntityHitResult(entity, eyePos, rayToCast, aabb, (mob) -> {
                    return !mob.isSpectator() && mob.isPickable();
                }, pickRangeSquared);

            }
        }
        return null;

    }

    @SubscribeEvent
    public static void playerRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() != Minecraft.getInstance().player)
            return;
        ClientNanoSuitEvents.VISOR = false;
        ClientNanoSuitEvents.NIGHT_VISION = false;
        ClientNanosuitScanner.ScannedEntities.clear();
        ClientNanosuitScanner.ScanningEntities.clear();
    }

    @SubscribeEvent // my custom event. Posted in mixins/EntityMixin.java
    public static void playerSaveEvent(EntitySaveEvent event) {
        if (event.getEntity() == Minecraft.getInstance().player) {
            event.getNbt().putBoolean("ClientNanoSuitEvents::VISOR", ClientNanoSuitEvents.VISOR);
            event.getNbt().putBoolean("ClientNanoSuitEvents::NIGHT_VISION", ClientNanoSuitEvents.NIGHT_VISION);
        }
    }
    @SubscribeEvent // my custom event. Posted in mixins/EntityMixin.java
    public static void playerLoadEvent(EntityLoadEvent event) {
        if (event.getEntity() == Minecraft.getInstance().player) {
            ClientNanoSuitEvents.VISOR = event.getNbt().getBoolean("ClientNanoSuitEvents::VISOR");
            ClientNanoSuitEvents.NIGHT_VISION = event.getNbt().getBoolean("ClientNanoSuitEvents::NIGHT_VISION");
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////FIELD OF VIEW///////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // uses the zoomLevel computed in zoom(); down below to actually zoom in the camera
    @SubscribeEvent
    public static void visorEvent(ViewportEvent.ComputeFov event) {
        Minecraft instance = Minecraft.getInstance();
		if (hasANanosuitArmorSet(instance.player)) {
            Options options = instance.options;

            if (ClientNanoSuitEvents.VISOR) {
                event.setFOV(Math.max(options.fov().get() - ZoomController.getZoomLevel(), 10));
                ZoomController.setZooming(true);
            } else {
                event.setFOV(event.getFOV());
                ZoomController.setZooming(false);
                ZoomController.setZoomLevel(40f);
            }
        } //else ZoomController.setZoomLevel(0f);
    }

    // uses mouse scrolling to set the zoomLevel
    @SubscribeEvent
    public static void zoom(InputEvent.MouseScrollingEvent event) {
        Minecraft instance = Minecraft.getInstance();
		if (hasANanosuitArmorSet(instance.player) && ClientNanoSuitEvents.VISOR) {
			ZoomController.Zoom((float) event.getScrollDelta() * 20f);
            event.setCanceled(true);
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////Interaction//////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @SubscribeEvent
    public static void pickUpEntity(InputEvent.Key event) {
        if (KeyBinding.PICK_UP.consumeClick()) {
            Minecraft instance = Minecraft.getInstance();
			Player player = instance.player;
            if (player == null)
                return;
            if (player.getMainHandItem().isEmpty()) {
                Entity entity;
                if ((entity = ICrysisModPlayer.get(player).getCarriedEntity()) != null) {
                    Messages.sendToServer(new ThrowEntityC2SPacket(player.getLookAngle().scale(0.25)));
                } else {
                    entity = instance.hitResult instanceof EntityHitResult result ? result.getEntity() : null;
                    if (entity == null)
                        return;
                    if (entity.getBbWidth() < MAX_CARRIED_ENTITY_WIDTH && entity.getBbHeight() < MAX_CARRIED_ENTITY_HEIGHT)
                        Messages.sendToServer(new PickUpEntityC2SPacket(entity));
                }
            }
        }
    }

    @SubscribeEvent
    public static void onMouseClick(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft instance = Minecraft.getInstance();
		Player player = instance.player;
        if (hasANanosuitArmorSet(player)) {
            if (ClientNanoSuitEvents.VISOR) {
                if (!event.isPickBlock()) {
                    EntityHitResult target = ClientNanoSuitEvents.getEntityPlayerIsLookingAt();
                    if (target != null) {
                        if (event.isAttack()) {
                            ClientNanosuitScanner.ScannedEntities.add(target.getEntity());
                        } else if (event.isUseItem()) {
                            ClientNanosuitScanner.ScannedEntities.remove(target.getEntity());
                        }
                    }
                }
            } else {
                if (event.isAttack() || event.isUseItem()) {
                    Entity entity = ICrysisModPlayer.get(player).getCarriedEntity();
                    if (entity != null) {
                        // the entity was riding the player in order to keep it at the players position
                        // what you actually see is rendered separately in ClientNanosuitEvents::onRenderLevel()
                        Vec3 velocity = player.getLookAngle();
                        if (event.isAttack()) {
                            Nanosuit nanosuit = getNanosuit(player);
                            if (nanosuit != null)
                                if (nanosuit.canMelee()) {
                                    velocity = velocity.scale(nanosuit.getStrengthDamage() * 0.15);
                                }
                        } else {
                            velocity = velocity.scale(0.25f);
                            event.setCanceled(true);
                        }
                        Messages.sendToServer(new ThrowEntityC2SPacket(velocity));
                    }
                }
            }
        }
        if (ZoomController.isZooming())
            event.setCanceled(true);
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////RENDERING//////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // copied from vanilla Entity because it was protected
    public static Vec3 calculateViewVector(float xRot, float yRot) {
        float xRadians = xRot * ((float)Math.PI / 180F);
        float yRadians = -yRot * ((float)Math.PI / 180F);
        float cosY = Mth.cos(yRadians);
        float sinY = Mth.sin(yRadians);
        float cosX = Mth.cos(xRadians);
        float sinX = Mth.sin(xRadians);
        return new Vec3(sinY * cosX, -sinX, cosY * cosX);
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////HAND////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SubscribeEvent
    public static void dontRenderHand(RenderHandEvent event) {
        Minecraft instance = Minecraft.getInstance();
		if (instance.player != null && (ZoomController.isZooming() || (hasANanosuitArmorSet(instance.player) && getMode(instance.player) == SuitMode.CLOAK_ENGAGED)))
            event.setCanceled(true);
        if (ICrysisModPlayer.get(instance.player).isCarrying())
            event.setCanceled(true);
    }
    @SubscribeEvent
    public static void RenderPlayer(RenderPlayerEvent.Pre event) {
        Player player = event.getEntity();
        if (player == null)
            return;
        if((hasANanosuitArmorSet(event.getEntity()) && getMode(event.getEntity()) == SuitMode.CLOAK_ENGAGED)) {
            event.setCanceled(true);
            return;
        }
        if (ICrysisModPlayer.get(player).isCarrying())
            event.getRenderer().getModel().rightArmPose = ClientNanoSuitEvents.CARRY_POSE;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    //////////////////////////////////////////////////MENU//////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static void openUpgradeMenu() {
        Minecraft instance = Minecraft.getInstance();
		if (hasANanosuitArmorSet(instance.player))
            Messages.sendToServer(new OpenNanosuitUpgradeMenuC2SPacket(true));
    }
}
