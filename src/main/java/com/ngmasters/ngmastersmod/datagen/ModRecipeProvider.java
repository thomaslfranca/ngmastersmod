package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;

import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            Item rawOre = ModItems.getElementItems(symbol).rawOre;
            Item ingot = ModItems.getElementItems(symbol).ingot;

            // Smelting
            offerSmelting(exporter, java.util.List.of(rawOre), RecipeCategory.MISC, ingot, 
                0.7f, 200, "metal_smelting");
            
            // Blasting
            offerBlasting(exporter, java.util.List.of(rawOre), RecipeCategory.MISC, ingot, 
                0.7f, 100, "metal_blasting");

            // Tool Recipes
            ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, ModItems.getElementItems(symbol).sword)
                .pattern("I")
                .pattern("I")
                .pattern("S")
                .input('I', ingot)
                .input('S', Items.STICK)
                .criterion(hasItem(ingot), conditionsFromItem(ingot))
                .offerTo(exporter);

            ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.getElementItems(symbol).pickaxe)
                .pattern("III")
                .pattern(" S ")
                .pattern(" S ")
                .input('I', ingot)
                .input('S', Items.STICK)
                .criterion(hasItem(ingot), conditionsFromItem(ingot))
                .offerTo(exporter);

            ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.getElementItems(symbol).axe)
                .pattern("II")
                .pattern("IS")
                .pattern(" S")
                .input('I', ingot)
                .input('S', Items.STICK)
                .criterion(hasItem(ingot), conditionsFromItem(ingot))
                .offerTo(exporter);

            ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.getElementItems(symbol).shovel)
                .pattern("I")
                .pattern("S")
                .pattern("S")
                .input('I', ingot)
                .input('S', Items.STICK)
                .criterion(hasItem(ingot), conditionsFromItem(ingot))
                .offerTo(exporter);

            ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, ModItems.getElementItems(symbol).hoe)
                .pattern("II")
                .pattern(" S")
                .pattern(" S")
                .input('I', ingot)
                .input('S', Items.STICK)
                .criterion(hasItem(ingot), conditionsFromItem(ingot))
                .offerTo(exporter);
        });
    }
}
