package com.blaster.crysismod.entity;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.dummy.AirStompEntity;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.living.JungleFrogEntity;
import com.blaster.crysismod.entity.vehicle.Parachute;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {
        public static DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CrysisMod.MODID);
        
     // ****************************************** DUMMIES **************************************************
        
        public static final RegistryObject<EntityType<CloakDummy>> CLOAK_DUMMY = ENTITY_TYPES.register("cloak_dummy",
                () -> EntityType.Builder.of((EntityType.EntityFactory<CloakDummy>)CloakDummy::new, MobCategory.MISC)
                        .sized(0.7F, 1.2F).build("cloak_dummy"));
        public static final RegistryObject<EntityType<AirStompEntity>> AIR_STOMP_ENTITY = ENTITY_TYPES.register("air_stomp_entity",
                () -> EntityType.Builder.of((EntityType.EntityFactory<AirStompEntity>)AirStompEntity::new, MobCategory.MISC)
                        .sized(1F, 0.2F).build("air_stomp_entity"));
        
        // *********************************** LIVING ENTITIES **************************************************
        
        public static final RegistryObject<EntityType<JungleFrogEntity>> JUNGLE_FROG = ENTITY_TYPES.register("jungle_frog",
                () -> EntityType.Builder.of(JungleFrogEntity::new, MobCategory.AMBIENT)
                        .sized(0.5F, 0.5f).build("jungle_frog"));

        // *********************************** VEHICLES **************************************************

         public static final RegistryObject<EntityType<Parachute>> PARACHUTE = ENTITY_TYPES.register("parachute",
                () -> EntityType.Builder.of((EntityType.EntityFactory<Parachute>)Parachute::new, MobCategory.MISC)
                        .sized(0.6F, 2.0F).build("parachute"));

        public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

}
