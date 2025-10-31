package com.blaster.crysismod.client.Data;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.capabilities.suit_mode.SuitModeProvider;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.vehicle.Parachute;
import com.blaster.crysismod.event.custom.EntityLoadEvent;
import com.blaster.crysismod.event.custom.EntitySaveEvent;
import com.blaster.crysismod.nanosuit_functions.SuitMode;
import com.blaster.crysismod.networking.Messages;
import com.blaster.crysismod.networking.packet.C2S.SyncCarriedEntityC2SPacket;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID)
public class PlayerData {

    public static final int UNLOADED = -100;
    public static final int NULL = -1;

    public static EntityDataAccessor<Integer> SUIT_MODE = SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);

    public static EntityDataAccessor<Boolean> PRONE = SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);

    public static EntityDataAccessor<Boolean> AIR_STOMPING = SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);

    public static EntityDataAccessor<Integer> CLOAK_DUMMY_ID = SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    public static EntityDataAccessor<Integer> PARACHUTE_ID = SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    public static EntityDataAccessor<Integer> CARRIED_ID = SynchedEntityData.defineId(Player.class, EntityDataSerializers.INT);
    public static EntityDataAccessor<Optional<UUID>> CARRIED_UUID = SynchedEntityData.defineId(Player.class, EntityDataSerializers.OPTIONAL_UUID);

    @SubscribeEvent
    public static void DefineSyncedData(EntityEvent.EntityConstructing event) {
        if (event.getEntity() instanceof Player player) {
            player.getEntityData().define(SUIT_MODE, 0);
            player.getEntityData().define(PRONE, false);
            player.getEntityData().define(AIR_STOMPING, false);
            player.getEntityData().define(CLOAK_DUMMY_ID, NULL);
            player.getEntityData().define(PARACHUTE_ID, NULL);
            player.getEntityData().define(CARRIED_ID, UNLOADED);
            player.getEntityData().define(CARRIED_UUID, Optional.empty());
        }
    }
    @SubscribeEvent
    public static void SaveHackedData(EntitySaveEvent event) {
        if (event.getEntity() instanceof Player player) {
            CompoundTag nbt = event.getNbt();
            nbt.putInt("Crysismod:SUIT_MODE", player.getEntityData().get(SUIT_MODE));
            nbt.putBoolean("Crysismod:PRONE", player.getEntityData().get(PRONE));
            nbt.putBoolean("Crysismod:AIR_STOMPING", player.getEntityData().get(AIR_STOMPING));

            CloakDummy dummy = getCloakDummy(player);
            if (dummy != null) {
                CompoundTag dummyTag = new CompoundTag();
                dummy.save(dummyTag);
                nbt.put("Crysismod:CLOAK_DUMMY_ID", dummyTag);
            }

            Optional<UUID> optionalUUID = player.getEntityData().get(CARRIED_UUID);
            optionalUUID.ifPresent(uuid -> nbt.putUUID("Crysismod:CARRIED_ID", uuid));
        }
    }
    @SubscribeEvent
    public static void LoadHackedData(EntityLoadEvent event) {
        if (event.getEntity() instanceof Player player) {
            CompoundTag nbt = event.getNbt();
            int mode = nbt.getInt("Crysismod:SUIT_MODE");
            player.getEntityData().set(SUIT_MODE, mode);
            player.getCapability(SuitModeProvider.SUIT_MODE).ifPresent(suitModeCapability -> suitModeCapability.setMode(SuitMode.translateModeFromInt(mode)));

            player.getEntityData().set(PRONE, nbt.getBoolean("Crysismod:PRONE"));
            player.getEntityData().set(AIR_STOMPING, nbt.getBoolean("Crysismod:AIR_STOMPING"));

            if (nbt.contains("Crysismod:CLOAK_DUMMY_ID")) {
                CompoundTag dummyTag = nbt.getCompound("Crysismod:CLOAK_DUMMY_ID");
                Optional<Entity> entity = EntityType.create(dummyTag, player.level());

                entity.ifPresent(dummy -> {
                    ((CloakDummy) dummy).setOwner(player);
                    player.level().addFreshEntity(dummy);
                    setCloakDummy(player, (CloakDummy) dummy);
                });
            }

            if (nbt.hasUUID("Crysismod:CARRIED_ID"))
                player.getEntityData().set(CARRIED_UUID, Optional.of(nbt.getUUID("Crysismod:CARRIED_ID")));
        }
    }

    public static void setProne(Player player, boolean prone){
        player.getEntityData().set(PRONE, prone);
    }

    public static boolean isProne(Player player){
        return player.getEntityData().get(PRONE);
    }

    public static void setMode(Player player, SuitMode mode){
        player.getEntityData().set(SUIT_MODE, SuitMode.translateModeToInt(mode));
    }

    public static SuitMode getMode(Player player){
        return SuitMode.translateModeFromInt(player.getEntityData().get(SUIT_MODE));
    }

    public static void setAirStomping(Player player, boolean airStomping) {
        player.getEntityData().set(AIR_STOMPING, airStomping);
    }

    public static boolean isAirStomping(Player player) {
        return player.getEntityData().get(AIR_STOMPING);
    }

    public static void setCloakDummy(LivingEntity entity, CloakDummy cloakDummy){
        entity.getEntityData().set(CLOAK_DUMMY_ID, cloakDummy.getId());
    }

    public static CloakDummy getCloakDummy(LivingEntity entity){
        int id = entity.getEntityData().get(CLOAK_DUMMY_ID);
        if (id == NULL) return null;
        Entity supposedCloakDummy = entity.level().getEntity(id);
        if (supposedCloakDummy instanceof CloakDummy dummy)
            return dummy;
        else return null;
    }
    public static void setParachute(LivingEntity entity, Parachute parachute){
        entity.getEntityData().set(PARACHUTE_ID, parachute.getId());
    }

    public static Parachute getParachute(LivingEntity entity){
        int id = entity.getEntityData().get(PARACHUTE_ID);
        if (id == NULL) return null;
        Entity supposedParachute = entity.level().getEntity(id);
        if (supposedParachute instanceof Parachute parachute && !parachute.isRemoved())
            return parachute;
        else return null;
    }
//    public static int getCarriedEntityId(Player carrier){
//        return carrier.getEntityData().get(CARRIED_ID);
//    }
//    @SuppressWarnings("deprecation")
//	public static void setCarriedEntity(Player carrier, Entity entity){
//        if (entity == null) {
//            EntityData.setEntityCarrier(getCarriedEntity(carrier), null);
//            carrier.getEntityData().set(CARRIED_ID, NULL);
//            carrier.getEntityData().set(CARRIED_UUID, Optional.empty());
//        } else {
//            EntityData.setEntityCarrier(entity, carrier);
//            carrier.getEntityData().set(CARRIED_ID, entity.getId());
//            carrier.getEntityData().set(CARRIED_UUID, Optional.of(entity.getUUID()));
//        }
//    }
//    public static Entity getCarriedEntity(Entity carrier){
//        int id = carrier.getEntityData().get(CARRIED_ID);
//        Level level = carrier.level();
//		if (id == UNLOADED) {
//            if (level.isClientSide){
//                Messages.sendToServer(new SyncCarriedEntityC2SPacket());
//            } else {
//                Optional<UUID> optionalUUID = carrier.getEntityData().get(CARRIED_UUID);
//                if(optionalUUID.isPresent()) {
//                    Entity entity = ((ServerLevel) level).getEntity(optionalUUID.get());
//                    if (entity != null)
//                        carrier.getEntityData().set(CARRIED_ID, entity.getId());
//                    else
//                        carrier.getEntityData().set(CARRIED_ID, NULL);
//                }
//            }
//        }
//        if (id == NULL) return null;
//        Entity supposedEntity = level.getEntity(id);
//        if (supposedEntity != null && !supposedEntity.isRemoved())
//            return supposedEntity;
//        else return null;
//    }
//
//    public static Optional<UUID> getCarriedEntityUUID(Entity carrier) {
//        return carrier.getEntityData().get(CARRIED_UUID);
//    }
}
