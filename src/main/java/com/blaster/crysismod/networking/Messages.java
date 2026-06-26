package com.blaster.crysismod.networking;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.networking.packet.C2S.*;
import com.blaster.crysismod.networking.packet.S2C.*;
import com.blaster.crysismod.networking.packet.S2C.EnergyAndSuitModeSyncS2CPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import org.jetbrains.annotations.NotNull;

public class Messages {
    private static SimpleChannel Instance;

    private static int packetId = 0;

    private static int id() {
        return packetId++;
    }
    
    private static void Log(String name) {
        // Sometimes a packet registration can, internally, result in a crash.
        // Logging each packet's registration with a convenience method such as this allows us to catch these errors,
        // because the crash happens after the message was logged, letting us know which packet crashed the game
		CrysisMod.LOGGER.debug("Registering Packet " + name + " For CrysisMod");
	}

    public static void register() {
        SimpleChannel net = NetworkRegistry.ChannelBuilder
                .named(new ResourceLocation(CrysisMod.MODID, "messages"))
                .networkProtocolVersion(() -> "1.0")
                .clientAcceptedVersions(s -> true)
                .serverAcceptedVersions(s -> true)
                .simpleChannel();

        Instance = net;
        /****************************************** SERVER ******************************************/
       
        Log("TriggerPlayerAnimationC2SPacket"); net.messageBuilder(TriggerPlayerAnimationC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(TriggerPlayerAnimationC2SPacket::new)
                .encoder(TriggerPlayerAnimationC2SPacket::toBytes)
                .consumerMainThread(TriggerPlayerAnimationC2SPacket::handle)
                .add();
        Log("SuitModeSwitchC2SPacket"); net.messageBuilder(SuitModeSwitchC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SuitModeSwitchC2SPacket::new)
                .encoder(SuitModeSwitchC2SPacket::toBytes)
                .consumerMainThread(SuitModeSwitchC2SPacket::handle)
                .add();
        Log("ThrowEntityC2SPacket"); net.messageBuilder(ThrowEntityC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ThrowEntityC2SPacket::new)
                .encoder(ThrowEntityC2SPacket::toBytes)
                .consumerMainThread(ThrowEntityC2SPacket::handle)
                .add();
        Log("PickUpEntityC2SPacket"); net.messageBuilder(PickUpEntityC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(PickUpEntityC2SPacket::new)
                .encoder(PickUpEntityC2SPacket::toBytes)
                .consumerMainThread(PickUpEntityC2SPacket::handle)
                .add();
        Log("SyncCarriedEntityC2SPacket"); net.messageBuilder(SyncCarriedEntityC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SyncCarriedEntityC2SPacket::new)
                .encoder(SyncCarriedEntityC2SPacket::toBytes)
                .consumerMainThread(SyncCarriedEntityC2SPacket::handle)
                .add();
        Log("AirStompC2SPacket"); net.messageBuilder(AirStompC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(AirStompC2SPacket::new)
                .encoder(AirStompC2SPacket::toBytes)
                .consumerMainThread(AirStompC2SPacket::handle)
                .add();
        Log("OpenParachuteC2SPacket"); net.messageBuilder(OpenParachuteC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(OpenParachuteC2SPacket::new)
                .encoder(OpenParachuteC2SPacket::toBytes)
                .consumerMainThread(OpenParachuteC2SPacket::handle)
                .add();
        Log("CloseParachuteC2SPacket"); net.messageBuilder(CloseParachuteC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(CloseParachuteC2SPacket::new)
                .encoder(CloseParachuteC2SPacket::toBytes)
                .consumerMainThread(CloseParachuteC2SPacket::handle)
                .add();
        Log("OpenNanosuitUpgradeMenuC2SPacket"); net.messageBuilder(OpenNanosuitUpgradeMenuC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(OpenNanosuitUpgradeMenuC2SPacket::new)
                .encoder(OpenNanosuitUpgradeMenuC2SPacket::toBytes)
                .consumerMainThread(OpenNanosuitUpgradeMenuC2SPacket::handle)
                .add();
        Log("NanosuitUpgradeMenuSyncC2SPacket"); net.messageBuilder(NanosuitUpgradeMenuSyncC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(NanosuitUpgradeMenuSyncC2SPacket::new)
                .encoder(NanosuitUpgradeMenuSyncC2SPacket::toBytes)
                .consumerMainThread(NanosuitUpgradeMenuSyncC2SPacket::handle)
                .add();
        Log("UpgradeSyncC2SPAcket"); net.messageBuilder(UpgradeSyncC2SPAcket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(UpgradeSyncC2SPAcket::new)
                .encoder(UpgradeSyncC2SPAcket::toBytes)
                .consumerMainThread(UpgradeSyncC2SPAcket::handle)
                .add();

        /****************************************** CLIENT ******************************************/
      
        Log("ParachuteSyncS2CPacket"); net.messageBuilder(ParachuteSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(ParachuteSyncS2CPacket::new)
                .encoder(ParachuteSyncS2CPacket::toBytes)
                .consumerMainThread(ParachuteSyncS2CPacket::handle)
                .add();
        Log("CarriedSyncS2CPacket"); net.messageBuilder(CarriedSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(CarriedSyncS2CPacket::new)
                .encoder(CarriedSyncS2CPacket::toBytes)
                .consumerMainThread(CarriedSyncS2CPacket::handle)
                .add();
        Log("EnergySyncS2CPacket"); net.messageBuilder(EnergySyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(EnergySyncS2CPacket::new)
                .encoder(EnergySyncS2CPacket::toBytes)
                .consumerMainThread(EnergySyncS2CPacket::handle)
                .add();
        Log("SuitModeSwitchS2CPacket"); net.messageBuilder(SuitModeSwitchS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(SuitModeSwitchS2CPacket::new)
                .encoder(SuitModeSwitchS2CPacket::toBytes)
                .consumerMainThread(SuitModeSwitchS2CPacket::handle)
                .add();
        Log("EnergyAndSuitModeSyncPacket"); net.messageBuilder(EnergyAndSuitModeSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(EnergyAndSuitModeSyncS2CPacket::new)
                .encoder(EnergyAndSuitModeSyncS2CPacket::toBytes)
                .consumerMainThread(EnergyAndSuitModeSyncS2CPacket::handle)
                .add();
        Log("EnergyAndSuitModeWithFlagsSyncPacket"); net.messageBuilder(EnergyAndSuitModeWithFlagsSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(EnergyAndSuitModeWithFlagsSyncS2CPacket::new)
                .encoder(EnergyAndSuitModeWithFlagsSyncS2CPacket::toBytes)
                .consumerMainThread(EnergyAndSuitModeWithFlagsSyncS2CPacket::handle)
                .add();
        Log("EnergyAndRechargeSyncS2CPacket"); net.messageBuilder(EnergyAndRechargeSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(EnergyAndRechargeSyncS2CPacket::new)
                .encoder(EnergyAndRechargeSyncS2CPacket::toBytes)
                .consumerMainThread(EnergyAndRechargeSyncS2CPacket::handle)
                .add();
        Log("NanosuitEquipS2CPacket"); net.messageBuilder(NanosuitEquipS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(NanosuitEquipS2CPacket::new)
                .encoder(NanosuitEquipS2CPacket::toBytes)
                .consumerMainThread(NanosuitEquipS2CPacket::handle)
                .add();
        Log("TriggerPlayerAnimationS2CPacket"); net.messageBuilder(TriggerPlayerAnimationS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(TriggerPlayerAnimationS2CPacket::new)
                .encoder(TriggerPlayerAnimationS2CPacket::toBytes)
                .consumerMainThread(TriggerPlayerAnimationS2CPacket::handle)
                .add();

        Log("Finished registering packets");
    }

    public static <MSG> void sendToServer(MSG message) {
        Instance.sendToServer(message);
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        Instance.send(PacketDistributor.PLAYER.with(() -> player), message);
    }
    public static <MSG> void sendToAllNearbyPlayers(MSG message, @NotNull ServerPlayer player, double radius) {
        Instance.send(PacketDistributor.NEAR.with(() -> new PacketDistributor.TargetPoint(player, player.getX(), player.getY(), player.getZ(), radius, player.serverLevel().dimension())), message);
    }

    public static <MSG> void sendToClients(MSG message) {
        Instance.send(PacketDistributor.ALL.noArg(), message);
    }
}
