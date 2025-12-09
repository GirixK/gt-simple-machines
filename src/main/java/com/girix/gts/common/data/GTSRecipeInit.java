package com.girix.gts.common.data;

import net.minecraft.data.recipes.FinishedRecipe;

import com.girix.gts.data.recipe.MachineStonecutterRecipes;

import java.util.function.Consumer;

public class GTSRecipeInit {

    public static void init(Consumer<FinishedRecipe> provider) {
        MachineStonecutterRecipes.init(provider);
    }
}
