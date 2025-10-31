package com.blaster.crysismod.inventory.arsenal;

import com.blaster.crysismod.item.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class ArsenalRecipies {

    //===================================================================
    // Nested Classes
    //===================================================================

    public static class Recipe {
        public ItemStack stack;
        public ItemStack[] ingredients;

        public Recipe(ItemStack stack, ItemStack... ingredients) {
            this.stack = stack;
            this.ingredients = ingredients;
        }
    }

    public enum Tab {
        GUNS,
        MUNITIONS,
        ORDINANCE
    }

    static class Group {
        public List<ArsenalRecipies.Recipe> recipes;
        private int currentlyViewedRecipe = 0;

        public Group(List<ArsenalRecipies.Recipe> recipes) {
            this.recipes = recipes;
        }

        public ArsenalRecipies.Recipe getCurrentlyViewedRecipe() {
            return recipes.get(currentlyViewedRecipe);
        }

        public void nextRecipie() {
            currentlyViewedRecipe++;
            if (currentlyViewedRecipe >= recipes.size()) {
                currentlyViewedRecipe = 0;
            }
        }

        public void previousRecipie() {
            currentlyViewedRecipe--;
            if (currentlyViewedRecipe < 0)
                currentlyViewedRecipe = recipes.size() - 1;
        }

        public int getCurrentlyViewedRecipeIndex() {
            return currentlyViewedRecipe;
        }
    }

    public final static ArsenalRecipies.Group GUN_RECIPIES = new ArsenalRecipies.Group(List.of(
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.PISTOL.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 7),
                new ItemStack(Items.IRON_INGOT, 2),
                new ItemStack(Items.REDSTONE, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.FY71.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 15),
                new ItemStack(Items.IRON_INGOT, 5),
                new ItemStack(Items.REDSTONE, 2)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.SCAR.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 15),
                new ItemStack(Items.IRON_INGOT, 6),
                new ItemStack(Items.REDSTONE, 3)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.SHOTGUN.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 3),
                new ItemStack(Items.IRON_INGOT, 20)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.SMG.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 22),
                new ItemStack(Items.IRON_INGOT, 5)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.PRECISION_RIFLE.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 5),
                new ItemStack(Items.IRON_INGOT, 25),
                new ItemStack(Items.REDSTONE, 1),
                new ItemStack(Items.GLASS, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.GAUSS_RIFLE.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 15),
                new ItemStack(Items.IRON_INGOT, 25),
                new ItemStack(Items.COPPER_INGOT, 5),
                new ItemStack(Items.REDSTONE, 1),
                new ItemStack(Items.GLASS, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.MINIGUN.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 7),
                new ItemStack(Items.IRON_INGOT, 15),
                new ItemStack(Items.IRON_NUGGET, 1),
                new ItemStack(Items.REDSTONE, 15)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.MOAC.get()),
                new ItemStack(ModItems.MINIGUN.get(), 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.MISSILE_LAUNCHER.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 15),
                new ItemStack(Items.IRON_INGOT, 15),
                new ItemStack(Items.REDSTONE, 3),
                new ItemStack(Items.GLASS, 1)
            )
    ));
    public final static ArsenalRecipies.Group MUNITIONS_RECIPIES = new ArsenalRecipies.Group(List.of(
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.BULLET.get(), 18),
                new ItemStack(ModItems.TIN_INGOT.get(), 1),
                new ItemStack(Items.COPPER_INGOT, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.GAUSS_BULLET.get(), 9),
                new ItemStack(ModItems.TIN_INGOT.get(), 1),
                new ItemStack(ModItems.DEPLETED_URANIUM.get(), 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.MISSILE.get()),
                new ItemStack(ModItems.TIN_INGOT.get(), 5),
                new ItemStack(Items.GUNPOWDER, 2)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.TACTICAL_NUCLEAR_GRENADE.get(), 1),
                new ItemStack(ModItems.TIN_INGOT.get(), 5),
                new ItemStack(ModItems.ENRICHED_URANIUM.get(), 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.FRAG_GRENADE.get()),
                new ItemStack(Items.IRON_NUGGET, 7),
                new ItemStack(Items.GUNPOWDER, 1),
                new ItemStack(Items.IRON_INGOT, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.FLASHBANG_GRENADE.get()),
                new ItemStack(Items.IRON_NUGGET, 7),
                new ItemStack(Items.GLOWSTONE_DUST, 1),
                new ItemStack(Items.IRON_INGOT, 1)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.SMOKE_GRENADE.get()),
                new ItemStack(Items.IRON_NUGGET, 7),
                new ItemStack(Items.SUGAR, 1),
                new ItemStack(Items.IRON_INGOT, 1)
            )
    ));
    public final static ArsenalRecipies.Group ORDINANCE_RECIPIES = new ArsenalRecipies.Group(List.of(
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.LAND_MINE.get()),
                new ItemStack(Items.IRON_INGOT, 3),
                new ItemStack(Items.GUNPOWDER, 3)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.C4.get()),
                new ItemStack(Items.CLAY_BALL, 6),
                new ItemStack(Items.GUNPOWDER, 3)
            ),
            new ArsenalRecipies.Recipe(
                new ItemStack(ModItems.DETONATOR.get()),
                new ItemStack(Items.IRON_INGOT, 6),
                new ItemStack(Items.REDSTONE, 1)
            )
    ));

    static ArsenalRecipies.Group getGroup(Tab tab) {
        return switch (tab) {
            case GUNS -> GUN_RECIPIES;
            case MUNITIONS -> MUNITIONS_RECIPIES;
            case ORDINANCE -> ORDINANCE_RECIPIES;
        };
    }



}
