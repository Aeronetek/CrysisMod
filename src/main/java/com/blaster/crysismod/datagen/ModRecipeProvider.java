package com.blaster.crysismod.datagen;

import com.blaster.crysismod.CrysisMod;
import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider  extends RecipeProvider implements IConditionBuilder {
	Consumer<FinishedRecipe> writer;
	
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

        this.nanoFibers();

    	this.oreSmeltingAndBlasting(MYSTERIOUS_SMELTABLES, RecipeCategory.MISC, ModItems.NANO_CATALYST.get(), 0.5f, "mysterious fossil");
    	                
        this.nanosuitRecipe(Items.IRON_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_HELMET.get(), 6);
        this.nanosuitRecipe(Items.IRON_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_CHESTPLATE.get(), 6);
        this.nanosuitRecipe(Items.IRON_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_LEGGINGS.get(), 6);
        this.nanosuitRecipe(Items.IRON_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_1_BOOTS.get(), 6);

        this.nanosuitRecipe(Items.LEATHER_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_HELMET.get(), 2);
        this.nanosuitRecipe(Items.LEATHER_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_CHESTPLATE.get(), 2);
        this.nanosuitRecipe(Items.LEATHER_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_LEGGINGS.get(), 2);
        this.nanosuitRecipe(Items.LEATHER_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_2B_BOOTS.get(), 2);

        this.nanosuitRecipe(Items.GOLDEN_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_HELMET.get(), 4);
        this.nanosuitRecipe(Items.GOLDEN_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_CHESTPLATE.get(), 4);
        this.nanosuitRecipe(Items.GOLDEN_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_LEGGINGS.get(), 4);
        this.nanosuitRecipe(Items.GOLDEN_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_KPA_BOOTS.get(), 4);

        this.nanosuitRecipe(Items.DIAMOND_HELMET, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_HELMET.get(), 6);
        this.nanosuitRecipe(Items.DIAMOND_CHESTPLATE, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_CHESTPLATE.get(), 6);
        this.nanosuitRecipe(Items.DIAMOND_LEGGINGS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_LEGGINGS.get(), 6);
        this.nanosuitRecipe(Items.DIAMOND_BOOTS, ModItems.NANO_FIBERS.get(), ModItems.NANOSUIT_REMASTERED_BOOTS.get(), 6);

        this.nanosuit2Recipes();
    }

    protected void oreSmeltingAndBlasting(List<ItemLike> ingredients, RecipeCategory category,
			  ItemLike result, float experience, String group) {
        ModRecipeProvider.OreSmelting(writer, ingredients, category, result, experience, 200, group);
        ModRecipeProvider.OreBlasting(writer, ingredients, category, result, experience, 100, group);
    }

	protected static void OreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory,
                                      ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        ModRecipeProvider.OreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void OreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory,
                                      ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        ModRecipeProvider.OreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void OreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer,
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
    
}