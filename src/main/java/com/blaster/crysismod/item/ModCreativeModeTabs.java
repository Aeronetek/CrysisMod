package com.blaster.crysismod.item;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

@Mod.EventBusSubscriber(modid = CrysisMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CrysisMod.MODID);

    public static RegistryObject<CreativeModeTab> CRYSIS_MOD = CREATIVE_MODE_TABS.register("crysismod", ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.NANO_CATALYST.get())).title(Component.translatable("itemGroup.crysismod")).build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
    @SubscribeEvent
    public static void addCreativeStuff(BuildCreativeModeTabContentsEvent event) {

        if (event.getTab() == CRYSIS_MOD.get()) {
            event.accept(ModItems.NANO_CATALYST);
            event.accept(ModItems.NANO_FIBERS);

            event.accept(ModItems.NANOSUIT_1_HELMET);
            event.accept(ModItems.NANOSUIT_1_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_1_LEGGINGS);
            event.accept(ModItems.NANOSUIT_1_BOOTS);

            event.accept(ModItems.NANOSUIT_KPA_HELMET);
            event.accept(ModItems.NANOSUIT_KPA_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_KPA_LEGGINGS);
            event.accept(ModItems.NANOSUIT_KPA_BOOTS);

            event.accept(ModItems.NANOSUIT_2_HELMET);
            event.accept(ModItems.NANOSUIT_2_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_2_LEGGINGS);
            event.accept(ModItems.NANOSUIT_2_BOOTS);

            event.accept(ModItems.NANOSUIT_2B_HELMET);
            event.accept(ModItems.NANOSUIT_2B_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_2B_LEGGINGS);
            event.accept(ModItems.NANOSUIT_2B_BOOTS);

            event.accept(ModItems.NANOSUIT_REMASTERED_HELMET);
            event.accept(ModItems.NANOSUIT_REMASTERED_CHESTPLATE);
            event.accept(ModItems.NANOSUIT_REMASTERED_LEGGINGS);
            event.accept(ModItems.NANOSUIT_REMASTERED_BOOTS);

            event.accept(ModBlocks.MYSTERIOUS_FOSSIL);
            event.accept(ModBlocks.MYSTERIOUS_FOSSIL_BLOCK);

        }
    }
}