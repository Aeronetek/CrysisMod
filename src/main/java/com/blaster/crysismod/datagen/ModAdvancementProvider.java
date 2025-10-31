package com.blaster.crysismod.datagen;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.function.Consumer;

public class ModAdvancementProvider implements ForgeAdvancementProvider.AdvancementGenerator {
    @Override
    public void generate(HolderLookup.Provider registries, Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
//        Advancement rootAdvancement = Advancement.Builder.advancement()
//                .display(new DisplayInfo(new ItemStack(ModItems.NANO_CATALYST.get()),
//                        Component.literal("Crysis Mod"), Component.literal("Be The Weapon!"),
//                        new ResourceLocation(CrysisMod.MODID, "textures/item/nanosuit_1_helmet.png"), FrameType.TASK,
//                        true, true, false))
//                .addCriterion("has_item", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.NANO_CATALYST.get()))
//                .save(saver, new ResourceLocation(CrysisMod.MODID, "crysismod"), existingFileHelper);

//        Advancement getYourFirstNanosuit = Advancement.Builder.advancement()
//                .display(new DisplayInfo(new ItemStack(ModItems.NANO_CATALYST.get()),
//                        Component.literal("Nanosuit"), Component.literal("Collect your first Nanosuit"),
//                        null, FrameType.TASK,
//                        true, true, false))
//                .parent(rootAdvancement)
//                .addCriterion("has_nanosuit", InventoryChangeTrigger.TriggerInstance.hasItems(
//                        ModItems.NANOSUIT_1_HELMET.get(),
//                        ModItems.NANOSUIT_1_CHESTPLATE.get(),
//                        ModItems.NANOSUIT_1_LEGGINGS.get(),
//                        ModItems.NANOSUIT_1_BOOTS.get(),
//
//                        ModItems.NANOSUIT_2_HELMET.get(),
//                        ModItems.NANOSUIT_2_CHESTPLATE.get(),
//                        ModItems.NANOSUIT_2_LEGGINGS.get(),
//                        ModItems.NANOSUIT_2_BOOTS.get(),
//
//                        ModItems.NANOSUIT_2B_HELMET.get(),
//                        ModItems.NANOSUIT_2B_CHESTPLATE.get(),
//                        ModItems.NANOSUIT_2B_LEGGINGS.get(),
//                        ModItems.NANOSUIT_2B_BOOTS.get(),
//
//                        ModItems.NANOSUIT_KPA_HELMET.get(),
//                        ModItems.NANOSUIT_KPA_CHESTPLATE.get(),
//                        ModItems.NANOSUIT_KPA_LEGGINGS.get(),
//                        ModItems.NANOSUIT_KPA_BOOTS.get(),
//
//                        ModItems.NANOSUIT_REMASTERED_HELMET.get(),
//                        ModItems.NANOSUIT_REMASTERED_CHESTPLATE.get(),
//                        ModItems.NANOSUIT_REMASTERED_LEGGINGS.get(),
//                        ModItems.NANOSUIT_REMASTERED_BOOTS.get()
//                ))
//                .save(saver, new ResourceLocation(CrysisMod.MODID, "collect_your_first_nanosuit"), existingFileHelper);



    }
}