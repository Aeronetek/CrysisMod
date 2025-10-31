package com.blaster.crysismod.recipies;

import com.blaster.crysismod.block.ModBlocks;
import com.blaster.crysismod.item.ModItems;

import java.awt.*;
import java.util.ArrayList;

public class ModRecipes {

    public static ArrayList<CentrifugeRecipe> CENTRIFUGE_RECIPES = new ArrayList<>();

    static {
        CENTRIFUGE_RECIPES.add(new CentrifugeRecipe(ModItems.RAW_URANIUM.get(), ModItems.DEPLETED_URANIUM.get(), ModItems.ENRICHED_URANIUM.get(), 500 /* 5 seconds */, Color.ORANGE));
        CENTRIFUGE_RECIPES.add(new CentrifugeRecipe(ModBlocks.RAW_URANIUM_BLOCK.get().asItem(), ModBlocks.DEPLETED_URANIUM_BLOCK.get().asItem(), ModBlocks.ENRICHED_URANIUM_BLOCK.get().asItem(), 4500/* (5 * 9 == 45) seconds */, Color.ORANGE));
    }
}
