package com.blaster.crysismod.world.feature.custom.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;

import java.util.List;

public class ModTreeConfiguration implements FeatureConfiguration {

    public static final Codec<ModTreeConfiguration> CODEC = RecordCodecBuilder.create((modTreeConfigurationInstance)
            -> modTreeConfigurationInstance.group(ResourceLocation.CODEC.listOf().fieldOf("tree_structures").forGetter((modTreeConfiguration)
            -> modTreeConfiguration.treeStructureFiles), StructureProcessorType.LIST_CODEC.fieldOf("tree_processors").forGetter((modTreeConfiguration)
            -> modTreeConfiguration.treeProcessors), Codec.intRange(0, 7).fieldOf("max_empty_corners_allowed").forGetter((modTreeConfiguration)
            -> modTreeConfiguration.maxEmptyCornersAllowed)).apply(modTreeConfigurationInstance, ModTreeConfiguration::new));

    public final List<ResourceLocation> treeStructureFiles;
    public final Holder<StructureProcessorList> treeProcessors;
    public final int maxEmptyCornersAllowed;

    public ModTreeConfiguration(List<ResourceLocation> locations, Holder<StructureProcessorList> holder, int i) {
        if (locations.isEmpty()) {
            throw new IllegalArgumentException("Tree structure lists need at least one entry");
        } else {
            this.treeStructureFiles = locations;
            this.treeProcessors = holder;
            this.maxEmptyCornersAllowed = i;
        }
    }
}
