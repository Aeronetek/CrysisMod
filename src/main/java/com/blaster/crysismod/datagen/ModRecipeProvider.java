package com.blaster.crysismod.datagen;

import java.util.List;
import java.util.function.Consumer;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.item.ModItems;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

public class ModRecipeProvider  extends RecipeProvider implements IConditionBuilder {
	Consumer<FinishedRecipe> writer;
	
    public static final List<ItemLike> URANIUM_SMELTABLES = List.of(
            ModBlocks.URANIUM_ORE.get(),
            ModBlocks.DEEPSLATE_URANIUM_ORE.get()
    );
    public static final List<ItemLike> TIN_SMELTABLES = List.of(
            ModBlocks.TIN_ORE.get(),
            ModBlocks.DEEPSLATE_TIN_ORE.get(),
			ModItems.RAW_TIN.get()
	);
    public static final List<ItemLike> MYSTERIOUS_SMELTABLES = List.of(
    		ModBlocks.MYSTERIOUS_FOSSIL.get(),
    		ModBlocks.MYSTERIOUS_FOSSIL_BLOCK.get()
    );

    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> writer) {
    	this.writer = writer;
    	
    	metalPanels();
    	
    	oreSmeltingAndBlasting(TIN_SMELTABLES, RecipeCategory.MISC, ModItems.TIN_INGOT.get(), 0.25f, "tin");
    	oreSmeltingAndBlasting(URANIUM_SMELTABLES, RecipeCategory.MISC, ModItems.RAW_URANIUM.get(), 0.25f, "uranium");
    	oreSmeltingAndBlasting(MYSTERIOUS_SMELTABLES, RecipeCategory.MISC, ModItems.NANO_CATALYST.get(), 0.5f, "mysterious fossil");
    	        
        compacting3x3Recipe(ModBlocks.DEPLETED_URANIUM_BLOCK.get(), ModItems.DEPLETED_URANIUM.get());
        compacting3x3Recipe(ModBlocks.ENRICHED_URANIUM_BLOCK.get(), ModItems.ENRICHED_URANIUM.get());
        compacting3x3Recipe(ModBlocks.RAW_URANIUM_BLOCK.get(), ModItems.RAW_URANIUM.get());

        recipe2x2(Blocks.BRICKS, ModBlocks.REINFORCED_BRICKS.get(), 2);
        recipe3x3(Blocks.JUNGLE_PLANKS, ModBlocks.THICK_JUNGLE_PLANKS.get(), 2);
        recipe3x3(Blocks.OAK_PLANKS, ModBlocks.WOODEN_FENCING.get(), 2);
        
        recipe2x3(Items.STICK, ModBlocks.SUPPORT_BEAM.get(), 2);
        
        drywall();
        
        nanoFibers();
        
        metalThings();

		tinThings();
        
        predatorItems();
        
        munitions();
        
        nanosuitRecipe(Items.IRON_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_HELMET.get(), 6);
        nanosuitRecipe(Items.IRON_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_CHESTPLATE.get(), 6);
        nanosuitRecipe(Items.IRON_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_LEGGINGS.get(), 6);
        nanosuitRecipe(Items.IRON_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_BOOTS.get(), 6);

        nanosuitRecipe(Items.LEATHER_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_HELMET.get(), 2);
        nanosuitRecipe(Items.LEATHER_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_CHESTPLATE.get(), 2);
        nanosuitRecipe(Items.LEATHER_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_LEGGINGS.get(), 2);
        nanosuitRecipe(Items.LEATHER_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_BOOTS.get(), 2);

        nanosuitRecipe(Items.GOLDEN_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_HELMET.get(), 4);
        nanosuitRecipe(Items.GOLDEN_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_CHESTPLATE.get(), 4);
        nanosuitRecipe(Items.GOLDEN_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_LEGGINGS.get(), 4);
        nanosuitRecipe(Items.GOLDEN_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_BOOTS.get(), 4);

        nanosuitRecipe(Items.DIAMOND_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_HELMET.get(), 6);
        nanosuitRecipe(Items.DIAMOND_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_CHESTPLATE.get(), 6);
        nanosuitRecipe(Items.DIAMOND_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_LEGGINGS.get(), 6);
        nanosuitRecipe(Items.DIAMOND_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_BOOTS.get(), 6);

        nanosuit2Recipes();
    }

	public void tinThings() {
		tinPanels();
		compacting3x3Recipe(ModItems.TIN_INGOT.get(), ModItems.TIN_NUGGET.get());
	}

	private void tinPanels() {
		ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.TIN_PANEL.get())
				.pattern("+=")
				.pattern("+=")
				.pattern("+=")
				.define('+', ModItems.TIN_NUGGET.get())
				.define('=', ModItems.TIN_INGOT.get())
				.unlockedBy(getHasName(ModItems.TIN_INGOT.get()), has(ModItems.TIN_INGOT.get()))
				.unlockedBy(getHasName(ModItems.TIN_NUGGET.get()), has(ModItems.TIN_NUGGET.get()))
				.save(writer, new ResourceLocation(CrysisMod.MODID, "tin_panels/tin_panel"));
	}

	public void metalThings() {
		barbedWire();
		metalBlock();
		metalFencing();
		metalStairs();
		
		metalShelf();
		colorBlockWithDye(ModBlocks.DYES(), ModBlocks.METAL_SHELF_ITEMS(), "metal_shelves");
		
		metalDoor();
		colorBlockWithDye(ModBlocks.DYES(), ModBlocks.METAL_DOOR_ITEMS(), "metal_doors");
	}

	public void metalPanels() {
		ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.METAL_PANEL.get())
				.pattern("+=")
				.pattern("+=")
				.pattern("+=")
				.define('+', Items.IRON_NUGGET)
				.define('=', Items.IRON_INGOT)
				.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
				.save(writer, new ResourceLocation(CrysisMod.MODID, "metal_panels/metal_panel"));
		List<Item> panels = ModBlocks.METAL_PANEL_ITEMS();
		List<Item> reinforcedPanels = ModBlocks.REINFORCED_METAL_PANEL_ITEMS();
		for (int i = 0; i < panels.size(); i++) {
			Item panel = panels.get(i);
			Item reinforcedPanel = reinforcedPanels.get(i);
			ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, reinforcedPanel)
					.pattern("#=")
					.pattern("#=")
					.pattern("#=")
					.define('#', panel)
					.define('=', Items.IRON_INGOT)
					.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
					.save(writer, new ResourceLocation(CrysisMod.MODID, "reinforced_metal_panels/" + getItemName(reinforcedPanel) + "_from_" + getItemName(panel)));
		}
		colorBlockWithDye(ModBlocks.DYES(), ModBlocks.METAL_PANEL_ITEMS(), "metal_panels");
		colorBlockWithDye(ModBlocks.DYES(), ModBlocks.REINFORCED_METAL_PANEL_ITEMS(), "reinforced_metal_panels");
	}

	public void barbedWire() {
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BARBED_WIRE.get(), 4)
	    	.pattern("+++")
	        .pattern("+ +")
	        .pattern("+++")
	        .define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
	    	.save(writer);
	}

	public void greenMetalDoor() {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModBlocks.GREEN_METAL_DOOR.get())
		.requires(ModBlocks.METAL_DOOR.get())
		.requires(Items.GREEN_DYE)
		.unlockedBy(getHasName(ModBlocks.METAL_DOOR.get()), has(ModBlocks.METAL_DOOR.get()))
		.save(writer);	
	}

	public void greenMetalShelf() {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModBlocks.GREEN_METAL_SHELF.get())
		.requires(ModBlocks.METAL_SHELF.get())
		.requires(Items.GREEN_DYE)
		.unlockedBy(getHasName(ModBlocks.METAL_SHELF.get()), has(ModBlocks.METAL_SHELF.get()))
		.save(writer);
	}

	public void metalDoor() {
		List<Item> panels = ModBlocks.METAL_PANEL_ITEMS(); 
		List<Item> doors = ModBlocks.METAL_DOOR_ITEMS(); 
		for (int i = 0; i < panels.size(); i++) {
			Item door = doors.get(i);
			Item item = panels.get(i);
	    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, door, 3)
		    	.pattern("##")
		        .pattern("##")
		        .pattern("##")
		        .define('#', item)
		    	.unlockedBy(getHasName(item), has(item))
		    	.save(writer, new ResourceLocation(CrysisMod.MODID, "metal_doors/" + getItemName(door) + "_from_" + getItemName(item)));
			}
		}

	public void metalShelf() {
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.METAL_SHELF.get(), 1)
	    	.pattern("###")
	        .pattern("+ +")
	        .pattern("+ +")
	        .define('#', Items.IRON_INGOT)
	        .define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
	    	.save(writer);		
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_GRAY_METAL_SHELF.get(), 1)
	    	.pattern("#+#")
	    	.pattern("+ +")
	    	.pattern("+ +")
	    	.define('#', Items.IRON_INGOT)
	    	.define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
	    	.save(writer);		
	}

	public void metalBlock() {
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.METAL_BLOCK.get(), 4)
	    	.pattern("###")
	        .pattern("+ +")
	        .pattern("###")
	        .define('#', Items.IRON_INGOT)
	        .define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
	    	.save(writer);			
	}

	public void metalFencing() {
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.METAL_FENCING.get(), 8)
	        .pattern("+++")
	        .pattern("+++")
	        .define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
	    	.save(writer);			
	}

	public void metalStairs() {
    	ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.METAL_STAIRS.get(), 4)
	    	.pattern("#  ")
	        .pattern("+# ")
	        .pattern("+ #")
	        .define('#', Items.IRON_INGOT)
	        .define('+', Items.IRON_NUGGET)
	    	.unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
	    	.save(writer);		
	}

	public void colorBlockWithDye(List<Item> dyes, List<Item> dyeableItems, String group) {

	      for(int i = 0; i < dyes.size(); ++i) {
	         Item item = dyes.get(i);
	         Item dyableItem = dyeableItems.get(i);
	         ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, dyableItem).requires(item).requires(Ingredient.of(dyeableItems.stream().filter((dyableItemInList) -> {
	            return !dyableItemInList.equals(dyableItem);
	         }).map(ItemStack::new))).group(group).unlockedBy("has_needed_dye", has(item)).save(writer, new ResourceLocation(CrysisMod.MODID, group + "/dye_" + getItemName(dyableItem)));
	      }	
	}

	public void recipe2x3(ItemLike from, ItemLike to, int count) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, to, count)
        .pattern("SS")
        .pattern("SS")
        .pattern("SS")
        .define('S', from)
        .unlockedBy(getHasName(from), has(from))
        .save(writer);
    }

    public void compacting3x3Recipe(ItemLike compact, ItemLike peices) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, compact)
	        .pattern("SSS")
	        .pattern("SSS")
	        .pattern("SSS")
	        .define('S', peices)
	        .unlockedBy(getHasName(peices), has(peices))
	        .save(writer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, peices, 9)
	        .requires(compact)
	        .unlockedBy(getHasName(compact), has(compact))
	        .save(writer);
		
	}

    public void compacting2x2Recipe(ItemLike compact, ItemLike peices) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, compact)
	        .pattern("SS")
	        .pattern("SS")
	        .define('S', peices)
	        .unlockedBy(getHasName(peices), has(peices))
	        .save(writer);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, peices, 9)
	        .requires(compact)
	        .unlockedBy(getHasName(compact), has(compact))
	        .save(writer);
		
	}

    public void recipe3x3(ItemLike from, ItemLike to, int count) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, to, count)
	        .pattern("SSS")
	        .pattern("SSS")
	        .pattern("SSS")
	        .define('S', from)
	        .unlockedBy(getHasName(from), has(from))
	        .save(writer);
	}

    public void recipe2x2(ItemLike from, ItemLike to, int count) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, to, count)
	        .pattern("SS")
	        .pattern("SS")
	        .define('S', from)
	        .unlockedBy(getHasName(from), has(from))
	        .save(writer);
	}

    protected void oreSmeltingAndBlasting(List<ItemLike> ingredients, RecipeCategory category,
			  ItemLike result, float experience, String group) {
        oreSmelting(writer, ingredients, category, result, experience, 200, group);
        oreBlasting(writer, ingredients, category, result, experience, 100, group);
    }

	protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory,
    								  ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory,
    								  ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer,
						    		 List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, 
						    		 float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult,
                    pExperience, pCookingTime, pCookingSerializer)
                    .group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(pFinishedRecipeConsumer,  CrysisMod.MODID + ":" + getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }
    
    public void nanosuitRecipe(ItemLike startItem, ItemLike catalyst, ItemLike result, int catalystCount) {
    	ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result)
    		.requires(startItem)
    		.requires(catalyst, catalystCount)
    		.unlockedBy(getHasName(catalyst), has(catalyst))
    		.save(writer);
    }

    public void nanosuit2Recipes(){
        nanosuit2Recipe(ModItems.NANOSUIT_2_HELMET.get(),     ModItems.NANOSUIT_1_HELMET.get(),     ModItems.NANOSUIT_KPA_HELMET.get(),     ModItems.NANOSUIT_2B_HELMET.get(),     ModItems.NANOSUIT_REMASTERED_HELMET.get());
        nanosuit2Recipe(ModItems.NANOSUIT_2_CHESTPLATE.get(), ModItems.NANOSUIT_1_CHESTPLATE.get(), ModItems.NANOSUIT_KPA_CHESTPLATE.get(), ModItems.NANOSUIT_2B_CHESTPLATE.get(), ModItems.NANOSUIT_REMASTERED_CHESTPLATE.get());
        nanosuit2Recipe(ModItems.NANOSUIT_2_LEGGINGS.get(),   ModItems.NANOSUIT_1_LEGGINGS.get(),   ModItems.NANOSUIT_KPA_LEGGINGS.get(),   ModItems.NANOSUIT_2B_LEGGINGS.get(),   ModItems.NANOSUIT_REMASTERED_LEGGINGS.get());
        nanosuit2Recipe(ModItems.NANOSUIT_2_BOOTS.get(),      ModItems.NANOSUIT_1_BOOTS.get(),      ModItems.NANOSUIT_KPA_BOOTS.get(),      ModItems.NANOSUIT_2B_BOOTS.get(),      ModItems.NANOSUIT_REMASTERED_BOOTS.get());
    }

    public void nanosuit2Recipe(ItemLike result, ItemLike... ingredients) {
        ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result);
        
        for (ItemLike item : ingredients) {
        	builder.unlockedBy(getHasName(item), has(item));
        	builder.requires(item);
        }
        
        builder.save(writer);
    }
    
    public void predatorItems() {
    	predatorBow();
    	carbonImpactArrow();
    	airBurstFragmentArrow();
    	superThermiteArrow();
    	electroArrow();
    	reconArrow();
    }
    
    public void predatorBow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.PREDATOR_BOW.get(), 1)
	        .pattern("%/|")
	        .pattern("/ |")
	        .pattern("%/|")
	        .define('|', Items.STRING)
	        .define('/', Items.IRON_INGOT)
	        .define('%', ModItems.NANO_CATALYST.get())
	        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
	        .save(writer);
    }
    public void carbonImpactArrow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CARBON_IMPACT_ARROW.get(), 4)
            .pattern("+")
            .pattern("+")
            .pattern("$")
            .define('+', Items.IRON_NUGGET)
            .define('$', Items.LEATHER)
            .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
            .save(writer);
    }
    public void airBurstFragmentArrow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.AIR_BURST_FRAGMENT_ARROW.get(), 4)
            .pattern("^")
            .pattern("+")
            .pattern("$")
            .define('^', Items.GUNPOWDER)
            .define('+', Items.IRON_NUGGET)
            .define('$', Items.LEATHER)
            .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
            .save(writer);
    }
    public void superThermiteArrow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SUPER_THERMITE_ARROW.get(), 4)
            .pattern("^^^")
            .pattern("^+^")
            .pattern(" $ ")
            .define('^', Items.GUNPOWDER)
            .define('+', Items.IRON_NUGGET)
            .define('$', Items.LEATHER)
            .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
            .save(writer);
    }
    public void electroArrow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ELECTRO_ARROW.get(), 4)
            .pattern("^")
            .pattern("+")
            .pattern("$")
            .define('^', Items.COPPER_INGOT)
            .define('+', Items.IRON_NUGGET)
            .define('$', Items.LEATHER)
            .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
            .save(writer);
    }
    public void reconArrow() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RECON_ARROW.get(), 4)
            .pattern("^")
            .pattern("+")
            .pattern("$")
            .define('^', Items.GLOWSTONE_DUST)
            .define('+', Items.IRON_NUGGET)
            .define('$', Items.LEATHER)
            .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
            .save(writer);
	}

    public void munitions() {
    	bullet();
    	gaussBullet();
    	tacticalNuclearGrenade();
    	c4();
    	detonator();
    	fragGrenade();
    	flashbang();
		smokeGrenade();
    	landMine();
    	missile();
    }

	public void bullet() {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.BULLET.get(), 18)
        	.unlockedBy(getHasName(ModItems.TIN_INGOT.get()), has(ModItems.TIN_INGOT.get()))
			.requires(ModItems.TIN_INGOT.get())
			.requires(Items.COPPER_INGOT)
				.save(writer);
	}
	public void gaussBullet() {
		ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.GAUSS_BULLET.get(), 9)
        	.unlockedBy(getHasName(ModItems.DEPLETED_URANIUM.get()), has(ModItems.DEPLETED_URANIUM.get()))
			.requires(ModItems.DEPLETED_URANIUM.get())
			.requires(ModItems.TIN_INGOT.get())
				.save(writer);
	}
	public void tacticalNuclearGrenade() {
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TACTICAL_NUCLEAR_GRENADE.get(), 1)
				.pattern(" ##")
				.pattern("#+#")
				.pattern(" # ")
				.define('+', ModItems.ENRICHED_URANIUM.get())
				.define('#', ModItems.TIN_INGOT.get())
				.unlockedBy(getHasName(ModItems.ENRICHED_URANIUM.get()), has(ModItems.ENRICHED_URANIUM.get()))
				.save(writer);
	}

	public void c4() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.C4.get(), 1)
            .pattern("###")
            .pattern("+++")
            .pattern("###")
            .define('+', Items.GUNPOWDER)
            .define('#', Items.CLAY_BALL)
            .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
            .save(writer);
	}

	public void detonator() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.DETONATOR.get(), 1)
        .pattern(" # ")
        .pattern("#@#")
        .pattern("###")
        .define('@', Items.REDSTONE)
        .define('#', Items.IRON_INGOT)
        .unlockedBy(getHasName(Items.REDSTONE), has(Items.GUNPOWDER))
        .save(writer);
	}

	public void fragGrenade() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FRAG_GRENADE.get(), 4)
	        .pattern("#=#")
	        .pattern("#+#")
	        .pattern("###")
	        .define('=', Items.IRON_INGOT)
	        .define('+', Items.GUNPOWDER)
	        .define('#', Items.IRON_NUGGET)
	        .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
	        .save(writer);
	}
	public void flashbang() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FLASHBANG_GRENADE.get(), 4)
            .pattern("#=#")
            .pattern("#+#")
            .pattern("###")
            .define('=', Items.IRON_INGOT)
            .define('+', Items.GLOWSTONE_DUST)
            .define('#', Items.IRON_NUGGET)
            .unlockedBy(getHasName(Items.GLOWSTONE_DUST), has(Items.GLOWSTONE_DUST))
            .save(writer);
	}

	public void smokeGrenade() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SMOKE_GRENADE.get(), 4)
            .pattern("#=#")
            .pattern("#+#")
            .pattern("###")
            .define('=', Items.IRON_INGOT)
            .define('+', Items.SUGAR)
            .define('#', Items.IRON_NUGGET)
            .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
            .save(writer);
	}


	public void landMine() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LAND_MINE.get(), 4)
	        .pattern("+++")
	        .pattern("###")
	        .define('+', Items.IRON_INGOT)
	        .define('#', Items.GUNPOWDER)
	        .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
	        .save(writer);		
	}

	public void missile() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MISSILE.get(), 4)
        .pattern("## ")
        .pattern("++#")
        .pattern("## ")
        .define('+', Items.GUNPOWDER)
        .define('#', ModItems.TIN_INGOT.get())
        .unlockedBy(getHasName(Items.GUNPOWDER), has(Items.GUNPOWDER))
        .save(writer);
	
	}
	
	public void nanoFibers() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.NANO_FIBERS.get(), 2)
        .pattern(" x#")
        .pattern("x#x")
        .pattern("#x ")
        .define('#', ModItems.NANO_CATALYST.get())
        .define('x', Items.LEATHER)
        .unlockedBy(getHasName(ModItems.NANO_CATALYST.get()), has(ModItems.NANO_CATALYST.get()))
        .save(writer);
    }
    
    public void drywall() {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.DRYWALL.get(), 2)
	        .pattern("#o#")
	        .pattern("#o#")
	        .pattern("#o#")
	        .define('#', Items.PAPER)
	        .define('o', Items.CLAY_BALL)
	        .unlockedBy(getHasName(Items.PAPER), has(Items.PAPER))
	        .save(writer);
    }
}