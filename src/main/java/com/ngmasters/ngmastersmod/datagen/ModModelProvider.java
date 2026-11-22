package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.getOreBlock(symbol));
            if (PeriodicTable.hasDeepslateOre(symbol)) {
                blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.getDeepslateOreBlock(symbol));
            }
            blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.getRawOreBlock(symbol));
            blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.getMetalBlock(symbol));
        });
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            itemModelGenerator.register(ModItems.getElementItems(symbol).rawOre, Models.GENERATED);
            itemModelGenerator.register(ModItems.getElementItems(symbol).ingot, Models.GENERATED);
            itemModelGenerator.register(ModItems.getElementItems(symbol).nugget, Models.GENERATED);
            itemModelGenerator.register(ModItems.getElementItems(symbol).dust, Models.GENERATED);
            
            itemModelGenerator.register(ModItems.getElementItems(symbol).sword, Models.HANDHELD);
            itemModelGenerator.register(ModItems.getElementItems(symbol).pickaxe, Models.HANDHELD);
            itemModelGenerator.register(ModItems.getElementItems(symbol).axe, Models.HANDHELD);
            itemModelGenerator.register(ModItems.getElementItems(symbol).shovel, Models.HANDHELD);
            itemModelGenerator.register(ModItems.getElementItems(symbol).hoe, Models.HANDHELD);
        });
    }
}
