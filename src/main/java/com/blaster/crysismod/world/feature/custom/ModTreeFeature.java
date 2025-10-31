package com.blaster.crysismod.world.feature.custom;

import com.blaster.crysismod.world.feature.custom.config.ModTreeConfiguration;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public class ModTreeFeature extends Feature<ModTreeConfiguration> {

    public ModTreeFeature(Codec<ModTreeConfiguration> configurationCodec) {
        super(configurationCodec);
    }

    public boolean place(FeaturePlaceContext<ModTreeConfiguration> placeContext) {
        RandomSource randomsource = placeContext.random();
        WorldGenLevel worldgenlevel = placeContext.level();
        BlockPos blockpos = placeContext.origin();
        Rotation rotation = Rotation.getRandom(randomsource);
        ModTreeConfiguration modTreeConfiguration = placeContext.config();
        int randomInt = randomsource.nextInt(modTreeConfiguration.treeStructureFiles.size());
        StructureTemplateManager structuretemplatemanager = worldgenlevel.getLevel().getServer().getStructureManager();
        StructureTemplate structuretemplate = structuretemplatemanager.getOrCreate(modTreeConfiguration.treeStructureFiles.get(randomInt));
        ChunkPos chunkpos = new ChunkPos(blockpos);
        BoundingBox boundingbox = new BoundingBox(chunkpos.getMinBlockX() - 16, worldgenlevel.getMinBuildHeight(), chunkpos.getMinBlockZ() - 16, chunkpos.getMaxBlockX() + 16, worldgenlevel.getMaxBuildHeight(), chunkpos.getMaxBlockZ() + 16);
        StructurePlaceSettings structureplacesettings = (new StructurePlaceSettings()).setRotation(rotation).setBoundingBox(boundingbox).setRandom(randomsource);
        Vec3i vec3i = structuretemplate.getSize(rotation);
        BlockPos blockpos1 = blockpos.offset(-vec3i.getX() / 2, 0, -vec3i.getZ() / 2);
        int y = blockpos.getY();
        for(int i = 0; i < vec3i.getX(); ++i) {
            for(int j = 0; j < vec3i.getZ(); ++j) {
                y =  worldgenlevel.getHeight(Heightmap.Types.WORLD_SURFACE_WG, blockpos1.getX() + i, blockpos1.getZ() + j);
            }
        }
        int i1 = Math.max(y, worldgenlevel.getMinBuildHeight() + 10);
        BlockPos blockpos2 = structuretemplate.getZeroPositionWithTransform(blockpos1.atY(i1), Mirror.NONE, rotation);
        structureplacesettings.clearProcessors();
        modTreeConfiguration.treeProcessors.value().list().forEach(structureplacesettings::addProcessor);
        structuretemplate.placeInWorld(worldgenlevel, blockpos2, blockpos2, structureplacesettings, randomsource, 4);
        return true;
    }
}
