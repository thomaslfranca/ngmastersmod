package com.ngmasters.ngmastersmod.datagen;

import com.ngmasters.ngmastersmod.block.ModBlocks;
import com.ngmasters.ngmastersmod.element.PeriodicTable;
import com.ngmasters.ngmastersmod.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;

public class ModBlockLootTableGenerator extends FabricBlockLootTableProvider {
    public ModBlockLootTableGenerator(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        PeriodicTable.getAllMetals().forEach((symbol, element) -> {
            addDrop(ModBlocks.getOreBlock(symbol), oreDrops(ModBlocks.getOreBlock(symbol), ModItems.getElementItems(symbol).rawOre));
            addDrop(ModBlocks.getDeepslateOreBlock(symbol), oreDrops(ModBlocks.getDeepslateOreBlock(symbol), ModItems.getElementItems(symbol).rawOre));
            addDrop(ModBlocks.getMetalBlock(symbol));
            addDrop(ModBlocks.getRawOreBlock(symbol));
        });
    }
}
