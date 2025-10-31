package com.blaster.crysismod.datagen;
import java.util.LinkedHashMap;

import com.google.gson.JsonObject;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.client.model.generators.*;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.minecraftforge.common.extensions.IForgeTransformation;
import org.jetbrains.annotations.NotNull;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.item.ModItems;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider  extends ItemModelProvider {
    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }


    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CrysisMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.NANO_CATALYST.get());
        basicItem(ModItems.NANO_FIBERS.get());

        basicItem(ModItems.RAW_URANIUM.get());
        basicItem(ModItems.ENRICHED_URANIUM.get());
        basicItem(ModItems.DEPLETED_URANIUM.get());

        basicItem(ModItems.RAW_TIN.get());
        basicItem(ModItems.TIN_INGOT.get());
        basicItem(ModItems.TIN_NUGGET.get());

        basicItem(ModItems.NANOSUIT_1_HELMET.get());
        basicItem(ModItems.NANOSUIT_1_CHESTPLATE.get());
        basicItem(ModItems.NANOSUIT_1_LEGGINGS.get());
        basicItem(ModItems.NANOSUIT_1_BOOTS.get());

        basicItem(ModItems.NANOSUIT_REMASTERED_HELMET.get());
        basicItem(ModItems.NANOSUIT_REMASTERED_CHESTPLATE.get());
        basicItem(ModItems.NANOSUIT_REMASTERED_LEGGINGS.get());
        basicItem(ModItems.NANOSUIT_REMASTERED_BOOTS.get());

        basicItem(ModItems.NANOSUIT_KPA_HELMET.get());
        basicItem(ModItems.NANOSUIT_KPA_CHESTPLATE.get());
        basicItem(ModItems.NANOSUIT_KPA_LEGGINGS.get());
        basicItem(ModItems.NANOSUIT_KPA_BOOTS.get());
        
        basicItem(ModItems.NANOSUIT_2B_HELMET.get());
        basicItem(ModItems.NANOSUIT_2B_CHESTPLATE.get());
        basicItem(ModItems.NANOSUIT_2B_LEGGINGS.get());
        basicItem(ModItems.NANOSUIT_2B_BOOTS.get());

        basicItem(ModItems.NANOSUIT_2_HELMET.get());
        basicItem(ModItems.NANOSUIT_2_CHESTPLATE.get());
        basicItem(ModItems.NANOSUIT_2_LEGGINGS.get());
        basicItem(ModItems.NANOSUIT_2_BOOTS.get());
        
        basicItem(ModItems.BULLET.get());
        basicItem(ModItems.GAUSS_BULLET.get());
        basicItem(ModItems.TACTICAL_NUCLEAR_GRENADE.get());

        basicItem(ModItems.CARBON_IMPACT_ARROW.get());
        basicItem(ModItems.AIR_BURST_FRAGMENT_ARROW.get());
        basicItem(ModItems.SUPER_THERMITE_ARROW.get());
        basicItem(ModItems.ELECTRO_ARROW.get());
        basicItem(ModItems.RECON_ARROW.get());

        basicItem(ModItems.FRAG_GRENADE.get());
        basicItem(ModItems.FLASHBANG_GRENADE.get());
        basicItem(ModItems.SMOKE_GRENADE.get());
        basicItem(ModItems.LAND_MINE.get());
        basicItem(ModItems.EXPLOSIVE_BARREL.get());

        spawnEggItem(ModItems.SOLDIER_SPAWN_EGG);
        spawnEggItem(ModItems.NANO_SOLDIER_SPAWN_EGG);

//        hand3DElse2D(ModItems.PREDATOR_BOW);
        
    }

    private void hand3DElse2D(RegistryObject<Item> item) {
        ResourceLocation location = ForgeRegistries.ITEMS.getKey(item.get());
        if (location != null) {
            ResourceLocation threeD = location.withSuffix("_3d");
            ResourceLocation twoD = location.withSuffix("_2d");

            getBuilder(twoD.toString())
                    .parent(new ModelFile.UncheckedModelFile("item/generated"))
                    .texture("layer0", new ResourceLocation(location.getNamespace(), "item/" + twoD.getPath()));

            ItemModelBuilder builder = withExistingParent(item.getId().getPath(), mcLoc("item/handheld"));
            builder.customLoader((itemModelBuilder, fileHelper) -> {
                return SeparateTransformsModelBuilder.begin(itemModelBuilder, fileHelper)
                        .base(new ItemModelBuilder(threeD, existingFileHelper).parent(getExistingFile(threeD)))
                        .perspective(ItemDisplayContext.FIXED, new ItemModelBuilder(twoD, existingFileHelper).parent(getExistingFile(twoD)))
                        .perspective(ItemDisplayContext.GROUND, new ItemModelBuilder(twoD, existingFileHelper).parent(getExistingFile(twoD)))
                        .perspective(ItemDisplayContext.GUI, new ItemModelBuilder(twoD, existingFileHelper).parent(getExistingFile(twoD)));
            });
        }
    }

	public void spawnEggItem(@NotNull RegistryObject<Item> item) {
    	withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
	}

	public void trimmedArmorItem(RegistryObject<Item> itemRegistryObject) {

        if(itemRegistryObject.get() instanceof ArmorItem armorItem) {
            trimMaterials.forEach((trimMaterial, value) -> {
                float trimValue = value;

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String armorItemPath = armorItem.toString();
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = ResourceLocation.tryParse(armorItemPath);
                ResourceLocation trimResLoc = ResourceLocation.tryParse(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = ResourceLocation.tryParse(currentTrimName);

                // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                // avoid an IllegalArgumentException
                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png", "textures");

                // Trimmed armorItem files
                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc.getNamespace() + ":item/" + armorItemResLoc.getPath())
                        .texture("layer1", trimResLoc);

                // Non-trimmed armorItem file (normal variant)
                this.withExistingParent(itemRegistryObject.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc.getNamespace()  + ":item/" + trimNameResLoc.getPath()))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                new ResourceLocation(
                                CrysisMod.MODID,
                                "item/" + itemRegistryObject.getId().getPath()
                                )
                         );
            });
        }
    }

    public ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.tryParse("item/handheld")).texture("layer0",
                new ResourceLocation(CrysisMod.MODID,"item/" + item.getId().getPath()));
    }

    public void buttonItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  new ResourceLocation(CrysisMod.MODID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void fenceItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  new ResourceLocation(CrysisMod.MODID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void wallItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  new ResourceLocation(CrysisMod.MODID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public ItemModelBuilder simpleBlockItem(RegistryObject<? extends Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.tryParse("item/generated")).texture("layer0",
                new ResourceLocation(CrysisMod.MODID,"item/" + item.getId().getPath()));
    }
}