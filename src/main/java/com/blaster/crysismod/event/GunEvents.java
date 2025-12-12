package com.blaster.crysismod.event;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.client.render.item.GunAnimationTriggers;
import com.blaster.crysismod.item.ModItems;
import com.blaster.crysismod.item.custom.*;
import com.blaster.crysismod.item.interfaces.ICustomRenderer;
import com.blaster.crysismod.item.interfaces.IModeSwitchable;
import com.blaster.crysismod.item.interfaces.IRenderable;
import com.blaster.crysismod.keybinding.KeyBinding;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.ReloadC2SPacket;
import com.blaster.crysismod.networking.packet.C2S.SetMainHandMinigunSpinningC2SPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID, value = Dist.CLIENT)
public class GunEvents {

    private static final RecoilHandler s_RecoilHandler = new RecoilHandler();
    private static boolean s_AttackKeyPressed = false;

    public static boolean HasSingleFireItem(Player player) {
        return player.getMainHandItem().getItem() instanceof GunItem item && !item.isRapidFire && !item.isBurstFire;
    }

    public static boolean HasBurstFireItem(Player player) {
        return player.getMainHandItem().getItem() instanceof GunItem item && item.isBurstFire;
    }

    public static boolean HasRapidFireItem(Player player) {
        return player.getMainHandItem().getItem() instanceof GunItem item && item.isRapidFire;

    }

    public static boolean HasLowSpreadShotgunItem(Player player) {
        return player.getMainHandItem().getItem() instanceof ShotgunItem item && item.lowSpread;

    }

    public static boolean HasHighSpreadShotgunItem(Player player) {
        return player.getMainHandItem().getItem() instanceof ShotgunItem item && item.highSpread;
    }

    public static boolean UsingPrecisionRifleItem(Player player) {
		Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
		return player.getMainHandItem().getItem() == ModItems.PRECISION_RIFLE.get() && options.keyUse.isDown();
    }

    public static boolean UsingMissileLauncherItem(Player player) {
		Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
        return player.getMainHandItem().getItem() == ModItems.MISSILE_LAUNCHER.get() && options.keyUse.isDown();

    }

    public static GunItem deleteMegunItem;

    public static float zoomLevel;

    @SubscribeEvent
    public static void OnGunEquip(LivingEquipmentChangeEvent event) {
        if (event.getTo().getItem() instanceof IRenderable renderable) {
            if (event.getTo().getItem() == event.getFrom().getItem() && event.getTo().getOrCreateTag().contains("ICustomRenderer"))
                return;
            ICustomRenderer.Init(event.getTo(), renderable);
        }
    }

    /**
     * shots are always fired from client so this method can be called to do that.
     * it handles everything from asking the server to spawn a bullet to starting the recoil cycle
     * and anything firing a shot might need in the future
     **/
    public static void shootFromClient(Player player, GunItem item, ItemStack stack, int slotId) {
        boolean isReadyToShoot = item.isReadyToShoot(player, stack);
        if (isReadyToShoot) {
            item.setOnCooldown(slotId);
            Messages.sendToServer(item.getShootC2SPacket());
            if (item instanceof IRenderable) {
                ICustomRenderer renderer = ICustomRenderer.Get(stack);
                renderer.getCustomRenderer().sendAnimationTrigger(GunAnimationTriggers.SHOOT);
            }
            s_RecoilHandler.recoil(item.getProperties().getRecoil(), item.getProperties().getRecoil()*0.5f);
        }
    }

    @SubscribeEvent
    public static void PlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.side == LogicalSide.CLIENT) {
            Minecraft instance = Minecraft.getInstance();
			Player player = instance.player;
            Options options = instance.options;
            // if player is null, that means the level hasn't even finished loading yet.
            if (player == null)
                return;
            
            ItemStack mainHandItem = player.getMainHandItem();
            
            // Remind me to remove this. that's just dumb \/
            if (mainHandItem.getItem() instanceof GunItem item) {
                deleteMegunItem = item;
            }
            //RapidFireGuns shoot
            if (mainHandItem.getItem() instanceof GunItem item) {
                if (item.isRapidFire)
                    if (options.keyAttack.isDown()) {
                        shootFromClient(player, item, mainHandItem, player.getInventory().selected);
                    }
                if (item instanceof MinigunItem) {
                    if (options.keyAttack.isDown() != GunEvents.s_AttackKeyPressed) {
                        int ammo = mainHandItem.getOrCreateTag().getInt(GunItem.AMMO_NBT_FLAG);
                        if (ammo > 0) {
                            Messages.sendToServer(new SetMainHandMinigunSpinningC2SPacket(options.keyAttack.isDown()));
                            s_AttackKeyPressed = options.keyAttack.isDown();
                        }
                    }
                }
                if (KeyBinding.RELOAD.consumeClick()) {
                    ItemStack stack = player.getMainHandItem();
                    if (stack.getItem() instanceof IRenderable) {
                        CompoundTag nbt = stack.getOrCreateTag();
                        if (nbt.contains(GunItem.AMMO_NBT_FLAG)) {
                            int currentAmmo = nbt.getInt(GunItem.AMMO_NBT_FLAG);
                            if (currentAmmo < item.getClipSize()) {
                                ICustomRenderer renderer;
                                if ((renderer = ICustomRenderer.Get(mainHandItem)) != null)
                                    renderer.getCustomRenderer().sendAnimationTrigger(GunAnimationTriggers.RELOAD);
                            }
                        }
                    }

                    Messages.sendToServer(new ReloadC2SPacket());
                }
            }

            //Switch Item Modes on key press
            if (KeyBinding.SWITCH_ITEM_MODE.consumeClick()) {
                if (mainHandItem.getItem() instanceof IModeSwitchable item) {
                    item.switchModeFromClient(mainHandItem, player);
                }
            }
            // Don't show scope overlay till done scoping
            if (mainHandItem.getItem() instanceof GunItem item) {
                item.renderOverlay = HandPercent == 1;
            }
        }
    }

    /**
     * Here is where recoil is handeled for each player.
     * GunEvents is a client class so tickRecoil(); is called on each individual's computer.
     * Here we keep track of four variables, two for yRotation and two for xRotation
     * -the first one, clientRecoil, is the real amount of recoil that has left to be processed
     * -the second one, clientRecoilOld, is a variable that we subtract the player's rotation from to get
     * the rotation they started with before the shots were fired by subtracting the players current rotation
     * by this variable before we add the clientRecoil variable to it.
     **/
    @SubscribeEvent
    public static void tickRecoil(TickEvent.ClientTickEvent event) {

        s_RecoilHandler.tick();

    }


    @SubscribeEvent
    public static void PlayerGunPose(RenderPlayerEvent.Pre event) {
        Minecraft instance = Minecraft.getInstance();
		if (event.getEntity().getMainHandItem().getItem() instanceof GunItem && (instance.options.keyUse.isDown() || instance.options.keyAttack.isDown())) {
            event.getRenderer().getModel().rightArmPose = HumanoidModel.ArmPose.CROSSBOW_HOLD;
            event.getRenderer().getModel().rightArmPose = HumanoidModel.ArmPose.CROSSBOW_HOLD;
        }
    }

    public static void AttackInterceptor(InputEvent.InteractionKeyMappingTriggered event) {
        Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
		Player player = instance.player;
        if (player == null)
            return;
        ItemStack mainHandItem = player.getMainHandItem();
        if (event.isAttack()) {
            if (mainHandItem.getItem() instanceof GunItem item) {
                event.setCanceled(true);
                event.setSwingHand(false);
                if (!item.isRapidFire) {
                    shootFromClient(player, item, mainHandItem, player.getInventory().selected);
                    options.keyAttack.setDown(false);
                }
            }
        }
    }

    private static double HandPercent = 0;
    private static final double animationSpeed = 1;

    @Deprecated(since = "I want to make guns render differently")
    public static void onRenderHand(RenderHandEvent event) {
        // todo: deleteme when all guns are IRenderable instances
		Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
		if (instance.player != null && instance.player.getItemInHand(InteractionHand.MAIN_HAND).getItem() instanceof GunItem item) {
            // Scoping
            Aim: {
                if (options.keyUse.isDown()) {
                    HandPercent = Mth.clamp(HandPercent += CrysisMod.getDelta() * animationSpeed, 0, 1);
                } else {
                    HandPercent = Mth.clamp(HandPercent -= CrysisMod.getDelta() * animationSpeed, 0, 1);
                }
                event.getPoseStack().translate(
                        Mth.lerp(HandPercent, 0, item.getArmPositionRightLeft()),
                        Mth.lerp(HandPercent, 0, item.getArmPositionUpDown()),
                        Mth.lerp(HandPercent, 0, item.getArmPositionFrontBack())
                );
            }

//            if ((instance.player.getMainHandItem().is(ModItems.PRECISION_RIFLE.get()) || instance.player.getMainHandItem().is(ModItems.MISSILE_LAUNCHER.get())) && options.keyUse.isDown())
//                if (HandPercent == 1)
//                    event.setCanceled(true);

        }
    }

    @SubscribeEvent
    public static void setPlayerPose(RenderPlayerEvent event) {
        if (event.getEntity().getMainHandItem().getItem() instanceof GunItem && event.getEntity().isUsingItem()) {
            event.getRenderer().getModel().rightArmPose = HumanoidModel.ArmPose.CROSSBOW_HOLD;
        }
    }

    // called from ClientEvents.java
    public static void zoom(ViewportEvent.ComputeFov event) {
		Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
		Player player = instance.player;
        if (player == null)
            return;
        if (player.getMainHandItem().getItem() instanceof GunItem item) {
            if (item == ModItems.PRECISION_RIFLE.get()) {
                if (!options.keyUse.isDown() && zoomLevel != 40f)
                    zoomLevel = 40f;
            } else {
                if (!options.keyUse.isDown() && zoomLevel != 25f)
                    zoomLevel = 25f;
            }

            if (zoomLevel != 0) {
                event.setFOV(Math.max(options.fov().get() - (zoomLevel * HandPercent), 10));
            }
        } else zoomLevel = 0f;
    }

    // called from ClientEvents.java
    public static boolean onMouseScrolled(float scrollDelta) {
		Minecraft instance = Minecraft.getInstance();
		Options options = instance.options;
		Player player = instance.player;
        if (player == null)
            return false;
        if (player.getMainHandItem().getItem() == ModItems.PRECISION_RIFLE.get()) {
            if (options.keyUse.isDown()) {
                float maxZoomIn = 80f;
                float maxZoomOut = 40f;
                if (scrollDelta > 0) {
                    //Scroll Up
                    if (zoomLevel < maxZoomIn) {
                        zoomLevel += 20f;
                        if (zoomLevel > maxZoomIn)
                            zoomLevel = maxZoomIn;
                    }
                } else {
                    //Scroll Down
                    if (zoomLevel > maxZoomOut) {
                        zoomLevel -= 20f;
                        if (zoomLevel < maxZoomOut)
                            zoomLevel = maxZoomOut;
                    }
                }
                return true;
            }
        }
        return false;
    }

}
