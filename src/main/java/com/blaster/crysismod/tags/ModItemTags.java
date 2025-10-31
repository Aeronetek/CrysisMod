package com.blaster.crysismod.tags;


import com.blaster.crysismod.CrysisMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> PREDATOR_ARROWS = bind("predator_arrows");

    private ModItemTags() {
    }

    private static TagKey<Item> bind(String string) {
        return TagKey.create(Registries.ITEM, new ResourceLocation(CrysisMod.MODID, string));
    }

    public static TagKey<Item> create(final ResourceLocation name) {
        return TagKey.create(Registries.ITEM, name);
    }

}
