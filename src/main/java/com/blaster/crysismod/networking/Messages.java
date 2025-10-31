package com.blaster.crysismod.networking;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.networking.packet.C2S.*;
import com.blaster.crysismod.networking.packet.S2C.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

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
       
        Log("SetPlayerRotationC2SPacket"); net.messageBuilder(SetPlayerRotationC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SetPlayerRotationC2SPacket::new)
                .encoder(SetPlayerRotationC2SPacket::toBytes)
                .consumerMainThread(SetPlayerRotationC2SPacket::handle)
                .add();
        Log("TriggerPlayerAnimationC2SPacket"); net.messageBuilder(TriggerPlayerAnimationC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(TriggerPlayerAnimationC2SPacket::new)
                .encoder(TriggerPlayerAnimationC2SPacket::toBytes)
                .consumerMainThread(TriggerPlayerAnimationC2SPacket::handle)
                .add();
        Log("ItemSwitchC2SPacket"); net.messageBuilder(ItemSwitchModeC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ItemSwitchModeC2SPacket::new)
                .encoder(ItemSwitchModeC2SPacket::toBytes)
                .consumerMainThread(ItemSwitchModeC2SPacket::handle)
                .add();
        Log("PrintIntelC2SPacket"); net.messageBuilder(PrintIntelC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(PrintIntelC2SPacket::new)
                .encoder(PrintIntelC2SPacket::toBytes)
                .consumerMainThread(PrintIntelC2SPacket::handle)
                .add();
        Log("ShootC2SPacket"); net.messageBuilder(ShootC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ShootC2SPacket::new)
                .encoder(ShootC2SPacket::toBytes)
                .consumerMainThread(ShootC2SPacket::handle)
                .add();
        Log("MoacShootC2SPacket"); net.messageBuilder(MoacShootC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
        		.decoder(MoacShootC2SPacket::new)
        		.encoder(MoacShootC2SPacket::toBytes)
        		.consumerMainThread(MoacShootC2SPacket::handle)
        		.add();
        Log("SetMainHandMinigunSpinningC2SPacket"); net.messageBuilder(SetMainHandMinigunSpinningC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SetMainHandMinigunSpinningC2SPacket::new)
                .encoder(SetMainHandMinigunSpinningC2SPacket::toBytes)
                .consumerMainThread(SetMainHandMinigunSpinningC2SPacket::handle)
                .add();
        Log("ReloadC2SPacket"); net.messageBuilder(ReloadC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ReloadC2SPacket::new)
                .encoder(ReloadC2SPacket::toBytes)
                .consumerMainThread(ReloadC2SPacket::handle)
                .add();
        Log("ReloadC2SPacket"); net.messageBuilder(ReloadC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
		        .decoder(ReloadC2SPacket::new)
		        .encoder(ReloadC2SPacket::toBytes)
		        .consumerMainThread(ReloadC2SPacket::handle)
		        .add();
        Log("SuitModeSwitchC2SPacket"); net.messageBuilder(SuitModeSwitchC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SuitModeSwitchC2SPacket::new)
                .encoder(SuitModeSwitchC2SPacket::toBytes)
                .consumerMainThread(SuitModeSwitchC2SPacket::handle)
                .add();
        Log("ProneC2SPacket"); net.messageBuilder(ProneC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ProneC2SPacket::new)
                .encoder(ProneC2SPacket::toBytes)
                .consumerMainThread(ProneC2SPacket::handle)
                .add();
        Log("ThrowGrenadeC2SPacket"); net.messageBuilder(ThrowGrenadeC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ThrowGrenadeC2SPacket::new)
                .encoder(ThrowGrenadeC2SPacket::toBytes)
                .consumerMainThread(ThrowGrenadeC2SPacket::handle)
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
        Log("SetCarrierC2SPacket"); net.messageBuilder(SetCarrierC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SetCarrierC2SPacket::new)
                .encoder(SetCarrierC2SPacket::toBytes)
                .consumerMainThread(SetCarrierC2SPacket::handle)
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
        Log("EnergyAddC2SPacket"); net.messageBuilder(EnergyAddC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(EnergyAddC2SPacket::new)
                .encoder(EnergyAddC2SPacket::toBytes)
                .consumerMainThread(EnergyAddC2SPacket::handle)
                .add();
        Log("EnergySubtractC2SPacket"); net.messageBuilder(EnergySubtractC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(EnergySubtractC2SPacket::new)
                .encoder(EnergySubtractC2SPacket::toBytes)
                .consumerMainThread(EnergySubtractC2SPacket::handle)
                .add();
        Log("SetDownloadingC2SPacket"); net.messageBuilder(SetDownloadingC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(SetDownloadingC2SPacket::new)
                .encoder(SetDownloadingC2SPacket::toBytes)
                .consumerMainThread(SetDownloadingC2SPacket::handle)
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
        Log("ArsenalMenuSyncC2SPacket"); net.messageBuilder(ArsenalMenuSyncC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ArsenalMenuSyncC2SPacket::new)
                .encoder(ArsenalMenuSyncC2SPacket::toBytes)
                .consumerMainThread(ArsenalMenuSyncC2SPacket::handle)
                .add();
        Log("UpgradeSyncC2SPAcket"); net.messageBuilder(UpgradeSyncC2SPAcket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(UpgradeSyncC2SPAcket::new)
                .encoder(UpgradeSyncC2SPAcket::toBytes)
                .consumerMainThread(UpgradeSyncC2SPAcket::handle)
                .add();
        Log("ICustomRendererIdSyncC2SPacket"); net.messageBuilder(ICustomRendererIdSyncC2SPacket.class, id(), NetworkDirection.PLAY_TO_SERVER)
                .decoder(ICustomRendererIdSyncC2SPacket::new)
                .encoder(ICustomRendererIdSyncC2SPacket::toBytes)
                .consumerMainThread(ICustomRendererIdSyncC2SPacket::handle)
                .add();

        /****************************************** CLIENT ******************************************/
      
        Log("MetalPanelUpdateShapeS2CPacket"); net.messageBuilder(MetalPanelUpdateShapeS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(MetalPanelUpdateShapeS2CPacket::new)
                .encoder(MetalPanelUpdateShapeS2CPacket::toBytes)
                .consumerMainThread(MetalPanelUpdateShapeS2CPacket::handle)
                .add();
        Log("ItemStackSyncS2CPacket"); net.messageBuilder(ItemStackSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(ItemStackSyncS2CPacket::new)
                .encoder(ItemStackSyncS2CPacket::toBytes)
                .consumerMainThread(ItemStackSyncS2CPacket::handle)
                .add();
        Log("CarrierSyncS2CPacket"); net.messageBuilder(CarrierSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(CarrierSyncS2CPacket::new)
                .encoder(CarrierSyncS2CPacket::toBytes)
                .consumerMainThread(CarrierSyncS2CPacket::handle)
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
        Log("NanosuitEquipS2CPacket"); net.messageBuilder(NanosuitEquipS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(NanosuitEquipS2CPacket::new)
                .encoder(NanosuitEquipS2CPacket::toBytes)
                .consumerMainThread(NanosuitEquipS2CPacket::handle)
                .add();
        Log("StopShootingS2CPacket"); net.messageBuilder(StopShootingS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(StopShootingS2CPacket::new)
                .encoder(StopShootingS2CPacket::toBytes)
                .consumerMainThread(StopShootingS2CPacket::handle)
                .add();
        Log("TriggerPlayerAnimationS2CPacket"); net.messageBuilder(TriggerPlayerAnimationS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(TriggerPlayerAnimationS2CPacket::new)
                .encoder(TriggerPlayerAnimationS2CPacket::toBytes)
                .consumerMainThread(TriggerPlayerAnimationS2CPacket::handle)
                .add();
        Log("TrySetComputerS2CPacket"); net.messageBuilder(TrySetComputerS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
                .decoder(TrySetComputerS2CPacket::new)
                .encoder(TrySetComputerS2CPacket::toBytes)
                .consumerMainThread(TrySetComputerS2CPacket::handle)
                .add();
        Log("ComputerSyncHandelingSoldierS2CPacket"); net.messageBuilder(ComputerSyncHandelingSoldierS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
		        .decoder(ComputerSyncHandelingSoldierS2CPacket::new)
		        .encoder(ComputerSyncHandelingSoldierS2CPacket::toBytes)
		        .consumerMainThread(ComputerSyncHandelingSoldierS2CPacket::handle)
		        .add();
        Log("ProjectileOwnerSyncS2CPacket"); net.messageBuilder(ProjectileOwnerSyncS2CPacket.class, id(), NetworkDirection.PLAY_TO_CLIENT)
		        .decoder(ProjectileOwnerSyncS2CPacket::new)
		        .encoder(ProjectileOwnerSyncS2CPacket::toBytes)
		        .consumerMainThread(ProjectileOwnerSyncS2CPacket::handle)
		        .add();
        Log("Finished registering packets");
    }

    public static <MSG> void sendToServer(MSG message) {
        Instance.sendToServer(message);
    }

    public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
        Instance.send(PacketDistributor.PLAYER.with(() -> player), message);
    }

    public static <MSG> void sendToClients(MSG message) {
        Instance.send(PacketDistributor.ALL.noArg(), message);
    }
}
