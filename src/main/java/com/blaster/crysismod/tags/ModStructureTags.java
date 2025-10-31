package com.blaster.crysismod.tags;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.levelgen.structure.Structure;

public class ModStructureTags {

    public static final TagKey<Structure> MILITARY_BASE = bind("military_base");

    private ModStructureTags() {
    }

    private static TagKey<Structure> bind(String string) {
        return TagKey.create(Registries.STRUCTURE, new ResourceLocation(string));
    }

    public static TagKey<Structure> create(final ResourceLocation name) {
        return TagKey.create(Registries.STRUCTURE, name);
    }

}
