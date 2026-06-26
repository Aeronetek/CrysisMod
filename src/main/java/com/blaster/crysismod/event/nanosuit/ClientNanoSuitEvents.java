package com.blaster.crysismod.event.nanosuit;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.mixin_interfaces.ICrysisModPlayer;
import com.blaster.crysismod.nanosuit_functions.*;
import com.blaster.crysismod.nanosuit_functions.mode_switcher.SuitModeSwitcher;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.*;
import com.blaster.crysismod.utilities.ModMath;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;

import static com.blaster.crysismod.nanosuit_functions.NanosuitUtilities.GetNanosuit;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT)
public class ClientNanoSuitEvents {
    public static boolean VISOR;
    public static boolean NIGHT_VISION;

    public static final float MAX_CARRIED_ENTITY_WIDTH = 1.5f;
    public static final float MAX_CARRIED_ENTITY_HEIGHT = 2.5f;
    // should be null on server
    public static SuitModeSwitcher SuitModeSwitcher = DistExecutor.safeCallWhenOn(
            Dist.CLIENT,
            () -> {
                return ClientNanoSuitEvents.CreateModeSwitcher();
            }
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
            (model, entity, arm) -> model.rightArm.xRot = (float) Math.toRadians(-90 + (ModMath.sin(entity.tickCount) * 5)));

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// //////////////////////////////////////////////TICK///////////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @SubscribeEvent
    public static void gameTick(TickEvent.ClientTickEvent event) {
        if (event.side == LogicalSide.CLIENT && event.phase == TickEvent.Phase.END) {
            Minecraft instance = Minecraft.getInstance();
            Player player = instance.player;

            if (player == null)
                return;

            if (ClientNanoSuitEvents.VISOR) {
                if (!NanosuitUtilities.HasANanosuitHelmet(player))
                    ClientNanoSuitEvents.VISOR = false;

                ClientNanosuitScanner.ScanningEntities.clear();
                EntityHitResult target = ClientNanoSuitEvents.getEntityPlayerIsLookingAt();
                if (target != null)
                    ClientNanosuitScanner.ScanningEntities.add(target.getEntity());
            }

            Nanosuit nanosuit = ICrysisModPlayer.Cast(player).getNanosuit();

            if (nanosuit == null)
                return;

            ClientWallClimbController.tick(player);

            nanosuit.tickClient();

            SuitModeSwitcher.tickSwitcher(nanosuit.getAllowedModes());
        }
    }

    private static EntityHitResult getEntityPlayerIsLookingAt() {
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

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////FIELD OF VIEW///////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Called from ClientEvents.java
    public static void VisorEvent(ViewportEvent.ComputeFov event) {
        Minecraft instance = Minecraft.getInstance();
        if (instance.player != null && NanosuitUtilities.HasANanosuitHelmet(instance.player)) {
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

    // Called from ClientEvents.java
    public static boolean MouseScrolledVisor(float scrollDelta) {
        Minecraft instance = Minecraft.getInstance();
        if (instance.player != null && NanosuitUtilities.HasANanosuitHelmet(instance.player) && ClientNanoSuitEvents.VISOR) {
            ZoomController.Zoom(scrollDelta * 20f);
            return true;
        }
        return false;
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// ////////////////////////////////////////////Interaction//////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    // Called from ClientEvents.java
    @SuppressWarnings("deprecation")
    public static void HandleKeyPresses(@NotNull Minecraft instance, @NotNull Player player) {
        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);

        if (KeyBinding.PICK_UP.consumeClick()) {
            if (player.getMainHandItem().isEmpty()) {
                if (ICrysisModPlayer.Cast(player).getCarriedEntity() != null) {
                    ThrowEntityC2SPacket.Send(player.getLookAngle().scale(0.25));
                } else {
                    Entity entity = instance.hitResult instanceof EntityHitResult result ? result.getEntity() : null;
                    if (entity == null)
                        return;
                    if (entity.getBbWidth() < MAX_CARRIED_ENTITY_WIDTH && entity.getBbHeight() < MAX_CARRIED_ENTITY_HEIGHT)
                        PickUpEntityC2SPacket.Send(entity);
                }
            }
        }

        if (KeyBinding.NIGHT_VISION.consumeClick())
            ClientNanoSuitEvents.NIGHT_VISION = !ClientNanoSuitEvents.NIGHT_VISION;

        if (KeyBinding.UPGRADE.consumeClick())
            ClientNanoSuitEvents.openUpgradeMenu();

        if (KeyBinding.VISOR.consumeClick()) {
            if (ClientNanoSuitEvents.VISOR)
                ClientNanosuitScanner.ScanningEntities.clear();
            ClientNanoSuitEvents.VISOR = !ClientNanoSuitEvents.VISOR;
        }

        if (!modPlayer.isCarrying() && !player.onGround() && !player.getAbilities().flying) {
            if (KeyBinding.PULL_UP.isDown())
                ClientWallClimbController.tryClimb();

            Nanosuit nanosuit = modPlayer.getNanosuit();

            if (KeyBinding.PARACHUTE.isDown() && !ClientWallClimbController.isClimbing() && nanosuit != null) {
                if (nanosuit.isParachuting()) {
                    Messages.sendToServer(new CloseParachuteC2SPacket());
                    nanosuit.setParachute(null);
                    KeyBinding.PARACHUTE.setDown(false);
                } else if (!nanosuit.isAirStomping()) {
                    if (player.fallDistance >= player.getMaxFallDistance() && !player.isSpectator() && !player.isCreative()) {
                        int distanceToTheGround = 0;
                        BlockPos pos = player.getOnPos();
                        Level level = player.level();
                        for (int i = player.getBlockY(); i > -64; i--) {
                            if (level.getBlockState(pos).isSolid())
                                break;
                            distanceToTheGround++;
                            if (distanceToTheGround >= 5) {
                                Messages.sendToServer(new OpenParachuteC2SPacket());
                                KeyBinding.PARACHUTE.setDown(false);
                                return;
                            }
                            pos = pos.below();
                        }
                    }
                }
            }
        }
    }

    // Called from ClientEvents.java
    public static boolean OnInteractionKey(boolean isAttack, boolean isUse, boolean isPickBlock) {
        Minecraft instance = Minecraft.getInstance();
        Player player = instance.player;
        if (NanosuitUtilities.HasANanosuitHelmet(player)) {
            if (ClientNanoSuitEvents.VISOR) {
                if (!isPickBlock) {
                    EntityHitResult target = ClientNanoSuitEvents.getEntityPlayerIsLookingAt();
                    if (target != null) {
                        if (isAttack) {
                            ClientNanosuitScanner.ScannedEntities.add(target.getEntity());
                        } else if (isUse) {
                            ClientNanosuitScanner.ScannedEntities.remove(target.getEntity());
                        }
                    }
                }
            } else {
                if (isAttack || isUse) {
                    if (ICrysisModPlayer.Cast(player).hasCarriedEntity()) {
                        // the entity was riding the player in order to keep it at the players position
                        // what you actually see is rendered separately in ClientNanosuitEvents::onRenderLevel()
                        Vec3 velocity = player.getLookAngle().scale(0.5);
                        if (isAttack) {
                            Nanosuit nanosuit = GetNanosuit(player);
                            if (nanosuit != null)
                                if (nanosuit.isStrength()) {
                                    velocity = velocity.scale(nanosuit.getStrengthDamage() * 0.15);
                                }
                        } else {
                            ThrowEntityC2SPacket.Send(velocity.scale(0.25f));
                            return true;
                        }
                        ThrowEntityC2SPacket.Send(velocity);
                    }
                }
            }
        }
        return ZoomController.isZooming();
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////HAND////////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Called from ClientEvents.java
    public static boolean CancelHandRenderOnVisorOrCloakOrCarrying() {
        Minecraft instance = Minecraft.getInstance();
        if (instance.player == null)
            return false;

        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(instance.player);
        if (modPlayer.hasNanosuit() && modPlayer.getNanosuit().isInvisible())
            return true;
        if (ZoomController.isZooming())
            return true;
        if (modPlayer.isCarrying())
            return true;
        return false;
    }

    // Called from ClientEvents.java
    public static boolean CancelPlayerRenderOnCloak(@NotNull Player player, @NotNull PlayerRenderer renderer) {
        ICrysisModPlayer modPlayer = ICrysisModPlayer.Cast(player);
        if (modPlayer.hasNanosuit() && modPlayer.getNanosuit().isInvisible()) {
            return true;
        }
        if (modPlayer.isCarrying())
            renderer.getModel().rightArmPose = ClientNanoSuitEvents.CARRY_POSE;
        return false;
    }

    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /// ///////////////////////////////////////////////MENU//////////////////////////////////////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public static void openUpgradeMenu() {
        Minecraft instance = Minecraft.getInstance();
        if (NanosuitUtilities.HasANanosuitArmorSet(instance.player))
            Messages.sendToServer(new OpenNanosuitUpgradeMenuC2SPacket(true));
    }
}
