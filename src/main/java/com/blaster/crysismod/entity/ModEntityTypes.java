package com.blaster.crysismod.entity;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.entity.dummy.AirStompEntity;
import com.blaster.crysismod.entity.dummy.AwesomeExplosionDummy;
import com.blaster.crysismod.entity.dummy.CloakDummy;
import com.blaster.crysismod.entity.explosive.ExplosiveBarrel;
import com.blaster.crysismod.entity.living.JungleFrogEntity;
import com.blaster.crysismod.entity.living.NanoSoldier;
import com.blaster.crysismod.entity.living.Soldier;
import com.blaster.crysismod.entity.projectile.*;
import com.blaster.crysismod.entity.vehicle.Parachute;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityTypes {
        public static DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CrysisMod.MODID);

     // ****************************************** PROJECTILES **********************************************
        
        public static final RegistryObject<EntityType<CarbonImpactArrow>> CARBON_IMPACT_ARROW = ENTITY_TYPES.register("carbon_impact_arrow",
                         () -> EntityType.Builder.of((EntityType.EntityFactory<CarbonImpactArrow>) CarbonImpactArrow::new, MobCategory.MISC)
                                 .sized(0.5F, 0.5F).build("carbon_impact_arrow"));
        public static final RegistryObject<EntityType<AirBurstFragmentArrow>> AIR_BURST_FRAGMENT_ARROW = ENTITY_TYPES.register("air_burst_fragment_arrow",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<AirBurstFragmentArrow>) AirBurstFragmentArrow::new, MobCategory.MISC)
                               .sized(0.5F, 0.5F).build("air_burst_fragment_arrow"));
        public static final RegistryObject<EntityType<SuperThermiteArrow>> SUPER_THERMITE_ARROW = ENTITY_TYPES.register("super_thermite_arrow",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<SuperThermiteArrow>) SuperThermiteArrow::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("super_thermite_arrow"));
        public static final RegistryObject<EntityType<ElectroArrow>> ELECTRO_ARROW = ENTITY_TYPES.register("electro_arrow",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<ElectroArrow>) ElectroArrow::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("electro_arrow"));
        public static final RegistryObject<EntityType<ReconArrow>> RECON_ARROW = ENTITY_TYPES.register("recon_arrow",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<ReconArrow>) ReconArrow::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("recon_arrow"));
        
        // ****************************************** PROJECTILES **********************************************
        
        public static final RegistryObject<EntityType<AbstractModProjectile>> BULLET = ENTITY_TYPES.register("bullet",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<AbstractModProjectile>) Bullet::new, MobCategory.MISC).clientTrackingRange(1)
                                .sized(0.01F, 0.01F).build("bullet"));
        public static final RegistryObject<EntityType<GaussBullet>> GAUSS_BULLET = ENTITY_TYPES.register("gauss_bullet",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<GaussBullet>) GaussBullet::new, MobCategory.MISC)
                                .sized(0.01F, 0.01F).build("bullet"));
        public static final RegistryObject<EntityType<Missile>> MISSILE = ENTITY_TYPES.register("missile",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<Missile>) Missile::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("missile"));
        public static final RegistryObject<EntityType<TacticalNuclearGrenade>> TACTICAL_NUCLEAR_GRENADE = ENTITY_TYPES.register("tactical_nuclear_grenade",
        		() -> EntityType.Builder.of((EntityType.EntityFactory<TacticalNuclearGrenade>) TacticalNuclearGrenade::new, MobCategory.MISC)
        		.sized(0.5F, 0.5F).build("tactical_nuclear_grenade"));
     // ****************************************** PROJECTILES **********************************************
        public static final RegistryObject<EntityType<FragGrenade>> FRAG_GRENADE = ENTITY_TYPES.register("frag_grenade",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<FragGrenade>) FragGrenade::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("frag_grenade"));
        public static final RegistryObject<EntityType<Flashbang>> FLASHBANG = ENTITY_TYPES.register("flash_grenade",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<Flashbang>) Flashbang::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("flash_grenade"));
        public static final RegistryObject<EntityType<SmokeGrenade>> SMOKE_GRENADE = ENTITY_TYPES.register("smoke_grenade",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<SmokeGrenade>) SmokeGrenade::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("smoke_grenade"));
     // ****************************************** EXPLOSIVES ***********************************************
        public static final RegistryObject<EntityType<C4>> C4 = ENTITY_TYPES.register("c4",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<C4>) C4::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("c4"));
        public static final RegistryObject<EntityType<LandMine>> LAND_MINE = ENTITY_TYPES.register("land_mine",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<LandMine>) LandMine::new, MobCategory.MISC)
                                .sized(0.5F, 0.5F).build("land_mine"));
        public static final RegistryObject<EntityType<ExplosiveBarrel>> EXPLOSIVE_BARREL = ENTITY_TYPES.register("explosive_barrel",
                        () -> EntityType.Builder.of(ExplosiveBarrel::new, MobCategory.MISC)
                                .sized(0.5F, 1.2F).build("explosive_barrel"));
        public static final RegistryObject<EntityType<ExplosionDebris>> EXPLOSION_DEBRIS = ENTITY_TYPES.register("explosion_debris",
        		() -> EntityType.Builder.of((EntityType.EntityFactory<ExplosionDebris>)ExplosionDebris::new, MobCategory.MISC)
        		.sized(0.7F, 1.2F).build("explosion_debris"));
        
     // ****************************************** DUMMIES **************************************************
        
        public static final RegistryObject<EntityType<CloakDummy>> CLOAK_DUMMY = ENTITY_TYPES.register("cloak_dummy",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<CloakDummy>)CloakDummy::new, MobCategory.MISC)
                                .sized(0.7F, 1.2F).build("cloak_dummy"));
        public static final RegistryObject<EntityType<AirStompEntity>> AIR_STOMP_ENTITY = ENTITY_TYPES.register("air_stomp_entity",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<AirStompEntity>)AirStompEntity::new, MobCategory.MISC)
                                .sized(1F, 0.2F).build("air_stomp_entity"));
        public static final RegistryObject<EntityType<AwesomeExplosionDummy>> AWESOME_EXPLOSION_DUMMY = ENTITY_TYPES.register("awesome_explosion_dummy",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<AwesomeExplosionDummy>)AwesomeExplosionDummy::new, MobCategory.MISC)
                                .sized(0.0f,0.0f).build("awesome_explosion_dummy"));
        
        // *********************************** LIVING ENTITIES **************************************************
        
        public static final RegistryObject<EntityType<JungleFrogEntity>> JUNGLE_FROG = ENTITY_TYPES.register("jungle_frog",
                        () -> EntityType.Builder.of(JungleFrogEntity::new, MobCategory.AMBIENT)
                                .sized(0.5F, 0.5f).build("jungle_frog"));
        public static final RegistryObject<EntityType<Soldier>> SOLDIER = ENTITY_TYPES.register("soldier",
                        () -> EntityType.Builder.of(Soldier::new, MobCategory.MONSTER)
                                .sized(0.6F, 2.0F).build("soldier"));
         public static final RegistryObject<EntityType<NanoSoldier>> NANO_SOLDIER = ENTITY_TYPES.register("nano_soldier",
                        () -> EntityType.Builder.of(NanoSoldier::new, MobCategory.MONSTER)
                                .sized(0.6F, 2.0F).build("nano_soldier"));
         public static final RegistryObject<EntityType<Parachute>> PARACHUTE = ENTITY_TYPES.register("parachute",
                        () -> EntityType.Builder.of((EntityType.EntityFactory<Parachute>)Parachute::new, MobCategory.MISC)
                                .sized(0.6F, 2.0F).build("parachute"));

        public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }

}
